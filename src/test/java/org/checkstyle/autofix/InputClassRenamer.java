///////////////////////////////////////////////////////////////////////////////////////////////
// checkstyle-openrewrite-recipes: Automatically fix Checkstyle violations with OpenRewrite.
// Copyright (C) 2026 The Checkstyle OpenRewrite Recipes Authors
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.
///////////////////////////////////////////////////////////////////////////////////////////////

package org.checkstyle.autofix;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.openrewrite.Cursor;
import org.openrewrite.ExecutionContext;
import org.openrewrite.ScanningRecipe;
import org.openrewrite.TreeVisitor;
import org.openrewrite.java.JavaIsoVisitor;
import org.openrewrite.java.tree.J;
import org.openrewrite.java.tree.JavaType;
import org.openrewrite.java.tree.TypeUtils;

/**
 * Recipe to rename classes starting with 'Input' to 'Output'.
 * For example, a class named InputExample will be renamed to OutputExample.
 */
public class InputClassRenamer extends ScanningRecipe<InputClassRenamer.RenamePlan> {

    private static final String FROM_PREFIX = "Input";
    private static final String TO_PREFIX = "Output";

    public InputClassRenamer() {
    }

    @Override
    public String getDisplayName() {
        return "Rename Input-prefixed classes";
    }

    @Override
    public String getDescription() {
        return "Renames classes from InputXxx to OutputXxx.";
    }

    @Override
    public RenamePlan getInitialValue(ExecutionContext executionContext) {
        return new RenamePlan();
    }

    @Override
    public TreeVisitor<?, ExecutionContext> getScanner(RenamePlan plan) {
        return new ClassDeclarationScanner(plan);
    }

    @Override
    public TreeVisitor<?, ExecutionContext> getVisitor(RenamePlan plan) {
        return new ClassRenameVisitor(plan);
    }

    private static String renameSimpleName(String originalName) {
        final String result;
        if (originalName.startsWith(FROM_PREFIX)) {
            result = TO_PREFIX + originalName.substring(FROM_PREFIX.length());
        }
        else {
            result = null;
        }
        return result;
    }

    public static final class RenamePlan {

        private final Map<String, String> fqnRenames = new LinkedHashMap<>();
        private final Map<String, String> simpleNameRenames = new LinkedHashMap<>();

        private RenamePlan() {
        }

        private void record(String oldFqn, String newFqn, String newSimpleName) {
            fqnRenames.put(oldFqn, newFqn);
            if (newSimpleName != null) {
                simpleNameRenames.put(oldFqn, newSimpleName);
            }
        }

        private boolean isEmpty() {
            return fqnRenames.isEmpty();
        }

    }

    private static final class ClassDeclarationScanner extends JavaIsoVisitor<ExecutionContext> {

        private final RenamePlan plan;

        private ClassDeclarationScanner(RenamePlan plan) {
            this.plan = plan;
        }

        @Override
        public J.ClassDeclaration visitClassDeclaration(J.ClassDeclaration classDecl,
                                                        ExecutionContext executionContext) {
            final J.ClassDeclaration result = super.visitClassDeclaration(
                    classDecl, executionContext);
            final JavaType.FullyQualified type = TypeUtils.asFullyQualified(result.getType());
            if (type != null && isTopLevelOrMemberClass()) {
                final String oldFqn = type.getFullyQualifiedName();
                final String newFqn = buildRenamedFqn(type);
                if (!oldFqn.equals(newFqn)) {
                    final String newSimpleName = renameSimpleName(result.getSimpleName());
                    plan.record(oldFqn, newFqn, newSimpleName);
                }
            }
            return result;
        }

        private boolean isTopLevelOrMemberClass() {
            final Cursor parentCursor = getCursor().getParentTreeCursor();
            final Object parent = parentCursor.getValue();
            final boolean result;
            if (parent instanceof J.CompilationUnit) {
                result = true;
            }
            else if (parent instanceof J.Block) {
                result = parentCursor.getParentTreeCursor()
                        .getValue() instanceof J.ClassDeclaration;
            }
            else {
                result = false;
            }
            return result;
        }

        private String buildRenamedFqn(JavaType.FullyQualified type) {
            final List<J.ClassDeclaration> enclosing = collectEnclosingClasses();
            final String oldFqn = type.getFullyQualifiedName();
            final String packageName = type.getPackageName();
            final StringBuilder builder = new StringBuilder();
            if (!packageName.isEmpty()) {
                builder.append(packageName).append('.');
            }
            for (int index = enclosing.size() - 1; index >= 0; index--) {
                final String segment = enclosing.get(index).getSimpleName();
                final String renamed = renameSimpleName(segment);
                if (renamed != null) {
                    builder.append(renamed);
                }
                else {
                    builder.append(segment);
                }
                if (index > 0) {
                    builder.append('.');
                }
            }
            final String candidate = builder.toString();
            final String result;
            if (oldFqn.contains("$")) {
                final String packagePrefix;
                if (packageName.isEmpty()) {
                    packagePrefix = "";
                }
                else {
                    packagePrefix = packageName + ".";
                }
                final String nestedName = candidate
                        .replace(packagePrefix, "")
                        .replace('.', '$');
                if (packageName.isEmpty()) {
                    result = nestedName;
                }
                else {
                    result = packageName + "." + nestedName;
                }
            }
            else {
                result = candidate;
            }
            return result;
        }

        private List<J.ClassDeclaration> collectEnclosingClasses() {
            final List<J.ClassDeclaration> classes = new ArrayList<>();
            Cursor current = getCursor();
            while (current != null && !current.isRoot()) {
                if (current.getValue() instanceof final J.ClassDeclaration decl) {
                    classes.add(decl);
                }
                current = current.getParent();
            }
            return classes;
        }

    }

    private static final class ClassRenameVisitor extends JavaIsoVisitor<ExecutionContext> {

        private final RenamePlan plan;
        private final TypeGraphRenamer typeRenamer;

        private ClassRenameVisitor(RenamePlan plan) {
            this.plan = plan;
            this.typeRenamer = new TypeGraphRenamer(plan.fqnRenames);
        }

        @Override
        public J.ClassDeclaration visitClassDeclaration(J.ClassDeclaration classDecl,
                                                        ExecutionContext executionContext) {
            final String newSimpleName = lookupNewSimpleName(classDecl.getType());
            J.ClassDeclaration result = super.visitClassDeclaration(classDecl, executionContext);
            if (newSimpleName != null) {
                result = result.withName(result.getName().withSimpleName(newSimpleName));
            }
            return result;
        }

        @Override
        public J.MethodDeclaration visitMethodDeclaration(J.MethodDeclaration method,
                                                          ExecutionContext executionContext) {
            final String newSimpleName = lookupConstructorNewName(method);
            J.MethodDeclaration result = super.visitMethodDeclaration(method, executionContext);
            if (newSimpleName != null) {
                result = result.withName(result.getName().withSimpleName(newSimpleName));
            }
            return result;
        }

        @Override
        public J.FieldAccess visitFieldAccess(J.FieldAccess fieldAccess,
                                              ExecutionContext executionContext) {
            final String newSimpleName = lookupNewSimpleName(fieldAccess.getType());
            J.FieldAccess result = super.visitFieldAccess(fieldAccess, executionContext);
            if (newSimpleName != null
                    && renameSimpleName(result.getName().getSimpleName()) != null) {
                result = result.withName(result.getName().withSimpleName(newSimpleName));
            }
            return result;
        }

        @Override
        public J.Identifier visitIdentifier(J.Identifier identifier,
                                            ExecutionContext executionContext) {
            final String newSimpleName = resolveIdentifierNewName(identifier);
            J.Identifier result = super.visitIdentifier(identifier, executionContext);
            if (newSimpleName != null) {
                result = result.withSimpleName(newSimpleName);
            }
            return result;
        }

        @Override
        public JavaType visitType(JavaType javaType,
                                  ExecutionContext executionContext) {
            final JavaType result;
            if (plan.isEmpty()) {
                result = javaType;
            }
            else {
                result = typeRenamer.rename(javaType);
            }
            return result;
        }

        private String lookupConstructorNewName(J.MethodDeclaration method) {
            final String result;
            if (method.getReturnTypeExpression() == null && method.getMethodType() != null) {
                result = lookupNewSimpleName(method.getMethodType().getDeclaringType());
            }
            else {
                result = null;
            }
            return result;
        }

        private String resolveIdentifierNewName(J.Identifier identifier) {
            String result = null;
            if (identifier.getFieldType() == null
                    && renameSimpleName(identifier.getSimpleName()) != null
                    && isTypeReferenceIdentifier(identifier)) {
                result = lookupNewSimpleName(identifier.getType());
            }
            return result;
        }

        private boolean isTypeReferenceIdentifier(J.Identifier identifier) {
            final Object parent = getCursor().getParentTreeCursor().getValue();
            final boolean isDeclOrFieldAccessName =
                    parent instanceof final J.ClassDeclaration decl
                            && decl.getName() == identifier
                    || parent instanceof final J.MethodDeclaration method
                            && method.getName() == identifier
                    || parent instanceof final J.MethodInvocation invocation
                            && invocation.getName() == identifier
                    || parent instanceof final J.FieldAccess fieldAccess
                            && fieldAccess.getName() == identifier;
            return !isDeclOrFieldAccessName;
        }

        private String lookupNewSimpleName(JavaType type) {
            final JavaType.FullyQualified fq = TypeUtils.asFullyQualified(type);
            final String result;
            if (fq != null) {
                result = plan.simpleNameRenames.get(fq.getFullyQualifiedName());
            }
            else {
                result = null;
            }
            return result;
        }

    }

    private static final class TypeGraphRenamer {

        private final Map<String, String> fqnRenames;
        private final Map<JavaType, JavaType> cache = new IdentityHashMap<>();
        private final SecondaryTypeRenamer secondaryRenamer;

        private TypeGraphRenamer(Map<String, String> fqnRenames) {
            this.fqnRenames = fqnRenames;
            this.secondaryRenamer = new SecondaryTypeRenamer(this, cache);
        }

        private JavaType rename(JavaType type) {
            final JavaType result;
            if (type == null || type instanceof JavaType.Primitive
                    || type instanceof JavaType.Unknown) {
                result = type;
            }
            else if (cache.containsKey(type)) {
                result = cache.get(type);
            }
            else {
                result = renameUncached(type);
            }
            return result;
        }

        private JavaType renameUncached(JavaType type) {
            final JavaType result;
            if (type instanceof final JavaType.Class classType) {
                result = renameClass(classType);
            }
            else if (type instanceof final JavaType.Method methodType) {
                result = renameMethod(methodType);
            }
            else if (type instanceof final JavaType.Variable variableType) {
                result = renameVariable(variableType);
            }
            else {
                result = secondaryRenamer.rename(type);
            }
            return result;
        }

        private JavaType.Class renameClass(JavaType.Class classType) {
            final String oldFqn = classType.getFullyQualifiedName();
            final JavaType.Class result;
            if (isJdkPackage(oldFqn)) {
                cache.put(classType, classType);
                result = classType;
            }
            else {
                final String newFqn = fqnRenames.getOrDefault(oldFqn, oldFqn);
                final JavaType.Class copy;
                if (classType instanceof JavaType.ShallowClass) {
                    copy = new JavaType.ShallowClass(
                            classType.getManagedReference(),
                            classType.getFlagsBitMap(),
                            newFqn,
                            classType.getKind(),
                            null, null, null, null, null, null, null);
                }
                else {
                    copy = new JavaType.Class(
                            classType.getManagedReference(),
                            classType.getFlagsBitMap(),
                            newFqn,
                            classType.getKind(),
                            (List<JavaType>) null, null, null, null, null, null, null);
                }
                cache.put(classType, copy);
                cache.put(copy, copy);
                copy.unsafeSet(
                        renameList(classType.getTypeParameters()),
                        renameFullyQualified(classType.getSupertype()),
                        renameFullyQualified(classType.getOwningClass()),
                        renameFqList(classType.getAnnotations()),
                        renameFqList(classType.getInterfaces()),
                        renameVariableList(classType.getMembers()),
                        renameMethodList(classType.getMethods()));
                result = copy;
            }
            return result;
        }

        private JavaType.Method renameMethod(JavaType.Method methodType) {
            final JavaType.Method copy = new JavaType.Method(
                    methodType.getManagedReference(),
                    methodType.getFlagsBitMap(),
                    null,
                    methodType.getName(),
                    null,
                    methodType.getParameterNames(),
                    null,
                    null,
                    null,
                    methodType.getDefaultValue(),
                    methodType.getDeclaredFormalTypeNames());
            cache.put(methodType, copy);
            cache.put(copy, copy);
            copy.unsafeSet(
                    renameFullyQualified(methodType.getDeclaringType()),
                    rename(methodType.getReturnType()),
                    renameList(methodType.getParameterTypes()),
                    renameList(methodType.getThrownExceptions()),
                    renameFqList(methodType.getAnnotations()));
            return copy;
        }

        private JavaType.Variable renameVariable(JavaType.Variable variableType) {
            final JavaType.Variable copy = new JavaType.Variable(
                    variableType.getManagedReference(),
                    variableType.getFlagsBitMap(),
                    variableType.getName(),
                    null,
                    null,
                    null);
            cache.put(variableType, copy);
            cache.put(copy, copy);
            copy.unsafeSet(
                    rename(variableType.getOwner()),
                    rename(variableType.getType()),
                    renameFqList(variableType.getAnnotations()));
            return copy;
        }

        private JavaType.FullyQualified renameFullyQualified(JavaType.FullyQualified type) {
            final JavaType renamed = rename(type);
            final JavaType.FullyQualified result;
            if (renamed instanceof final JavaType.FullyQualified fq) {
                result = fq;
            }
            else {
                result = null;
            }
            return result;
        }

        private List<JavaType> renameList(List<JavaType> types) {
            final List<JavaType> result;
            if (types == null || types.isEmpty()) {
                result = List.of();
            }
            else {
                result = new ArrayList<>(types.size());
                for (JavaType item : types) {
                    result.add(rename(item));
                }
            }
            return result;
        }

        private List<JavaType.FullyQualified> renameFqList(List<JavaType.FullyQualified> types) {
            final List<JavaType.FullyQualified> result;
            if (types == null || types.isEmpty()) {
                result = List.of();
            }
            else {
                result = new ArrayList<>(types.size());
                for (JavaType.FullyQualified item : types) {
                    result.add(renameFullyQualified(item));
                }
            }
            return result;
        }

        private List<JavaType.Variable> renameVariableList(List<JavaType.Variable> variables) {
            final List<JavaType.Variable> result;
            if (variables == null || variables.isEmpty()) {
                result = List.of();
            }
            else {
                result = new ArrayList<>(variables.size());
                for (JavaType.Variable item : variables) {
                    result.add((JavaType.Variable) rename(item));
                }
            }
            return result;
        }

        private List<JavaType.Method> renameMethodList(List<JavaType.Method> methods) {
            final List<JavaType.Method> result;
            if (methods == null || methods.isEmpty()) {
                result = List.of();
            }
            else {
                result = new ArrayList<>(methods.size());
                for (JavaType.Method item : methods) {
                    result.add((JavaType.Method) rename(item));
                }
            }
            return result;
        }

        private static boolean isJdkPackage(String fqn) {
            return fqn.startsWith("java.")
                    || fqn.startsWith("javax.")
                    || fqn.startsWith("jdk.")
                    || fqn.startsWith("sun.");
        }

    }

    private static final class SecondaryTypeRenamer {

        private final TypeGraphRenamer owner;
        private final Map<JavaType, JavaType> cache;

        private SecondaryTypeRenamer(TypeGraphRenamer owner, Map<JavaType, JavaType> cache) {
            this.owner = owner;
            this.cache = cache;
        }

        private JavaType rename(JavaType type) {
            final JavaType result;
            if (type instanceof final JavaType.Parameterized paramType) {
                result = renameParameterized(paramType);
            }
            else if (type instanceof final JavaType.Array arrayType) {
                result = renameArray(arrayType);
            }
            else if (type instanceof final JavaType.GenericTypeVariable genericType) {
                result = renameGeneric(genericType);
            }
            else if (type instanceof final JavaType.Intersection intersectionType) {
                result = renameIntersection(intersectionType);
            }
            else if (type instanceof final JavaType.MultiCatch multiCatchType) {
                result = renameMultiCatch(multiCatchType);
            }
            else if (type instanceof final JavaType.Annotation annotationType) {
                result = renameAnnotation(annotationType);
            }
            else {
                result = type;
            }
            return result;
        }

        private JavaType.Parameterized renameParameterized(JavaType.Parameterized paramType) {
            final JavaType.Parameterized copy = new JavaType.Parameterized(
                    paramType.getManagedReference(), null, null);
            cache.put(paramType, copy);
            cache.put(copy, copy);
            copy.unsafeSet(
                    owner.renameFullyQualified(paramType.getType()),
                    owner.renameList(paramType.getTypeParameters()));
            return copy;
        }

        private JavaType.Array renameArray(JavaType.Array arrayType) {
            final JavaType.Array copy = new JavaType.Array(
                    arrayType.getManagedReference(), null, null);
            cache.put(arrayType, copy);
            cache.put(copy, copy);
            final List<JavaType.FullyQualified> annotations =
                    owner.renameFqList(arrayType.getAnnotations());
            copy.unsafeSet(
                    owner.rename(arrayType.getElemType()),
                    annotations.toArray(JavaType.FullyQualified[]::new));
            return copy;
        }

        private JavaType.GenericTypeVariable renameGeneric(
                JavaType.GenericTypeVariable genericType) {
            final JavaType.GenericTypeVariable copy = new JavaType.GenericTypeVariable(
                    genericType.getManagedReference(),
                    genericType.getName(),
                    genericType.getVariance(),
                    null);
            cache.put(genericType, copy);
            cache.put(copy, copy);
            copy.unsafeSet(
                    genericType.getName(),
                    genericType.getVariance(),
                    owner.renameList(genericType.getBounds()));
            return copy;
        }

        private JavaType.Intersection renameIntersection(JavaType.Intersection intersectionType) {
            final JavaType.Intersection copy = new JavaType.Intersection(null);
            cache.put(intersectionType, copy);
            cache.put(copy, copy);
            copy.unsafeSet(owner.renameList(intersectionType.getBounds()));
            return copy;
        }

        private JavaType.MultiCatch renameMultiCatch(JavaType.MultiCatch multiCatchType) {
            final JavaType.MultiCatch copy = new JavaType.MultiCatch(null);
            cache.put(multiCatchType, copy);
            cache.put(copy, copy);
            copy.unsafeSet(owner.renameList(multiCatchType.getThrowableTypes()));
            return copy;
        }

        private JavaType.Annotation renameAnnotation(JavaType.Annotation annotationType) {
            final JavaType.Annotation copy = new JavaType.Annotation(
                    null, annotationType.getValues());
            cache.put(annotationType, copy);
            cache.put(copy, copy);
            copy.unsafeSet(
                    owner.renameFullyQualified(annotationType.getType()),
                    AnnotationValuesCopier.copy(annotationType));
            return copy;
        }

    }

    private static final class AnnotationValuesCopier {

        private AnnotationValuesCopier() {
        }

        private static JavaType.Annotation.ElementValue[] copy(
                JavaType.Annotation annotationType) {
            return annotationType.getValues()
                    .toArray(JavaType.Annotation.ElementValue[]::new);
        }

    }

}
