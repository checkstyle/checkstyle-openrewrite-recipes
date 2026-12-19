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

package org.checkstyle.autofix.recipe.imports;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import org.checkstyle.autofix.marker.checks.AvoidStaticImportMarker;
import org.openrewrite.ExecutionContext;
import org.openrewrite.Recipe;
import org.openrewrite.Tree;
import org.openrewrite.TreeVisitor;
import org.openrewrite.java.JavaIsoVisitor;
import org.openrewrite.java.JavaVisitor;
import org.openrewrite.java.JavadocVisitor;
import org.openrewrite.java.tree.Expression;
import org.openrewrite.java.tree.Flag;
import org.openrewrite.java.tree.J;
import org.openrewrite.java.tree.JLeftPadded;
import org.openrewrite.java.tree.JavaType;
import org.openrewrite.java.tree.Javadoc;
import org.openrewrite.java.tree.Space;
import org.openrewrite.java.tree.TypeTree;
import org.openrewrite.java.tree.TypeUtils;
import org.openrewrite.marker.Markers;

/**
 * Fixes Checkstyle AvoidStaticImport violations by removing flagged static imports
 * and qualifying their references with the declaring type name.
 */
public class AvoidStaticImport extends Recipe {

    private static final String DOT = ".";

    public AvoidStaticImport() {
    }

    @Override
    public String getDisplayName() {
        return "Avoid Static Import recipe";
    }

    @Override
    public String getDescription() {
        return "Replaces static imports with qualified member references "
                + "to satisfy AvoidStaticImport.";
    }

    @Override
    public TreeVisitor<?, ExecutionContext> getVisitor() {
        return new AvoidStaticImportVisitor();
    }

    private static boolean isFieldAccessMemberName(Object parent, J.Identifier identifier) {
        return parent instanceof final J.FieldAccess fieldAccess
                && fieldAccess.getName() == identifier;
    }

    private static String extractSimpleName(String fullyQualifiedName) {
        return fullyQualifiedName.substring(fullyQualifiedName.lastIndexOf('.') + 1);
    }

    private static final class AvoidStaticImportVisitor extends JavaVisitor<ExecutionContext> {

        private AvoidStaticImportVisitor() {
        }

        @Override
        public J visitCompilationUnit(J.CompilationUnit compilationUnit,
                                      ExecutionContext executionContext) {
            final Set<String> specificMembersToQualify = new HashSet<>();
            final Set<String> wildcardOwnersToQualify = new HashSet<>();
            final Set<String> keptExplicitMembers = new HashSet<>();
            final Set<UUID> staticImportIdsToRemove = new HashSet<>();

            final List<J.Import> originalImports = compilationUnit.getImports();
            for (J.Import importStmt : originalImports) {
                final String ownerFqn = importStmt.getQualid().getTarget()
                        .printTrimmed(getCursor());
                final String memberName = importStmt.getQualid().getSimpleName();
                if (isAtViolationLocation(importStmt)) {
                    staticImportIdsToRemove.add(importStmt.getId());
                    if ("*".equals(memberName)) {
                        wildcardOwnersToQualify.add(ownerFqn);
                    }
                    else {
                        specificMembersToQualify.add(ownerFqn + DOT + memberName);
                    }
                }
                else {
                    keptExplicitMembers.add(ownerFqn + DOT + memberName);
                }
            }

            final List<J.Import> remainingImports = new ArrayList<>(
                    originalImports.stream()
                            .filter(importStmt -> {
                                return !staticImportIdsToRemove.contains(importStmt.getId());
                            })
                            .toList()
            );
            if (!remainingImports.isEmpty()) {
                final String firstWhitespace = originalImports.get(0)
                        .getPrefix().getWhitespace();
                final J.Import newFirst = remainingImports.get(0);
                remainingImports.set(0, newFirst.withPrefix(
                        newFirst.getPrefix().withWhitespace(firstWhitespace)));
            }

            final J.CompilationUnit updated = compilationUnit.withImports(remainingImports);
            final Map<String, String> boundTypesBySimpleName = collectBoundTypesBySimpleName(
                    updated, remainingImports);
            return new ReferenceQualifyingVisitor(
                    specificMembersToQualify,
                    wildcardOwnersToQualify,
                    keptExplicitMembers,
                    boundTypesBySimpleName
            ).visitNonNull(updated, executionContext);
        }

        private Map<String, String> collectBoundTypesBySimpleName(
                J.CompilationUnit compilationUnit,
                List<J.Import> remainingImports) {
            final Map<String, String> boundTypes = new HashMap<>();
            for (J.Import importStmt : remainingImports) {
                boundTypes.put(importStmt.getQualid().getSimpleName(),
                        importStmt.getQualid().printTrimmed(getCursor()));
            }
            final BoundTypeCollector collector = new BoundTypeCollector();
            for (J.ClassDeclaration classDecl : compilationUnit.getClasses()) {
                collector.visit(classDecl, boundTypes);
            }
            return boundTypes;
        }

        private static boolean isAtViolationLocation(J.Import importStmt) {
            return importStmt.getMarkers()
                    .findFirst(AvoidStaticImportMarker.class).isPresent();
        }

    }

    private static final class BoundTypeCollector extends JavaIsoVisitor<Map<String, String>> {

        private BoundTypeCollector() {
        }

        @Override
        public J preVisit(J tree, Map<String, String> boundTypes) {
            if (tree instanceof final J.Identifier identifier) {
                final Object parent = getCursor().getParentTreeCursor().getValue();
                if (!isFieldAccessMemberName(parent, identifier)) {
                    final JavaType.FullyQualified fq = TypeUtils.asFullyQualified(
                            identifier.getType());
                    if (fq != null) {
                        final String fqn = fq.getFullyQualifiedName().replace('$', '.');
                        if (extractSimpleName(fqn).equals(identifier.getSimpleName())) {
                            boundTypes.putIfAbsent(identifier.getSimpleName(), fqn);
                        }
                    }
                }
            }
            return tree;
        }

    }

    private static final class ReferenceQualifyingVisitor extends JavaVisitor<ExecutionContext> {

        private final Set<String> specificMembersToQualify;
        private final Set<String> wildcardOwnersToQualify;
        private final Set<String> keptExplicitMembers;
        private final Map<String, String> boundTypesBySimpleName;

        private ReferenceQualifyingVisitor(Set<String> specificMembersToQualify,
                                           Set<String> wildcardOwnersToQualify,
                                           Set<String> keptExplicitMembers,
                                           Map<String, String> boundTypesBySimpleName) {
            this.specificMembersToQualify = specificMembersToQualify;
            this.wildcardOwnersToQualify = wildcardOwnersToQualify;
            this.keptExplicitMembers = keptExplicitMembers;
            this.boundTypesBySimpleName = boundTypesBySimpleName;
        }

        @Override
        protected JavadocVisitor<ExecutionContext> getJavadocVisitor() {
            return new JavadocVisitor<>(this) {
                @Override
                public Javadoc visitDocComment(Javadoc.DocComment javadoc,
                                               ExecutionContext executionContext) {
                    return javadoc;
                }
            };
        }

        @Override
        public J visitImport(J.Import importStmt, ExecutionContext executionContext) {
            return importStmt;
        }

        @Override
        public J visitMethodInvocation(J.MethodInvocation method,
                                       ExecutionContext executionContext) {
            J.MethodInvocation result = (J.MethodInvocation) super.visitMethodInvocation(
                    method, executionContext);
            final JavaType.FullyQualified declaringType = Optional.ofNullable(
                            result.getMethodType())
                    .filter(type -> type.hasFlags(Flag.Static))
                    .map(JavaType.Method::getDeclaringType)
                    .orElse(null);
            if (result.getSelect() == null && declaringType != null) {
                final String ownerFqn = declaringType.getFullyQualifiedName()
                        .replace('$', '.');
                if (shouldQualify(ownerFqn, result.getSimpleName())) {
                    result = result.withSelect(resolveQualifier(ownerFqn, declaringType));
                }
            }
            return result;
        }

        @Override
        public J visitIdentifier(J.Identifier identifier, ExecutionContext executionContext) {
            J result = identifier;
            if (!isQualifiedOrCallName(identifier)) {
                final JavaType.FullyQualified ownerType = resolveStaticOwner(identifier);
                if (ownerType != null) {
                    final String ownerFqn = ownerType.getFullyQualifiedName()
                            .replace('$', '.');
                    if (shouldQualify(ownerFqn, identifier.getSimpleName())) {
                        final Expression target = resolveQualifier(ownerFqn, ownerType);
                        final J.Identifier member = identifier.withPrefix(Space.EMPTY);
                        result = new J.FieldAccess(
                                Tree.randomId(),
                                identifier.getPrefix(),
                                Markers.EMPTY,
                                target,
                                JLeftPadded.build(member),
                                null
                        );
                    }
                }
            }
            return result;
        }

        private JavaType.FullyQualified resolveStaticOwner(J.Identifier identifier) {
            JavaType.FullyQualified result = null;
            final JavaType.Variable fieldType = identifier.getFieldType();
            if (fieldType != null) {
                if (fieldType.hasFlags(Flag.Static)
                        && !isEnumSwitchCaseLabel(fieldType, identifier)) {
                    result = TypeUtils.asFullyQualified(fieldType.getOwner());
                }
            }
            else {
                final JavaType.FullyQualified type = TypeUtils.asFullyQualified(
                        identifier.getType());
                if (type != null) {
                    result = type.getOwningClass();
                }
            }
            return result;
        }

        private Expression resolveQualifier(String ownerFqn,
                                            JavaType.FullyQualified ownerType) {
            final String simpleName = extractSimpleName(ownerFqn);
            final String boundFqn = boundTypesBySimpleName.get(simpleName);
            final Expression result;
            if (boundFqn == null || boundFqn.equals(ownerFqn)) {
                boundTypesBySimpleName.put(simpleName, ownerFqn);
                maybeAddImport(ownerFqn, false);
                result = new J.Identifier(
                        Tree.randomId(),
                        Space.EMPTY,
                        Markers.EMPTY,
                        null,
                        simpleName,
                        ownerType,
                        null
                );
            }
            else {
                result = TypeTree.build(ownerFqn);
            }
            return result;
        }

        private boolean isQualifiedOrCallName(J.Identifier identifier) {
            final Object parent = getCursor().getParentTreeCursor().getValue();
            return isFieldAccessMemberName(parent, identifier)
                    || isDeclarationName(parent, identifier);
        }

        private static boolean isDeclarationName(Object parent, J.Identifier identifier) {
            return parent instanceof final J.VariableDeclarations.NamedVariable variable
                    && variable.getName() == identifier
                    || parent instanceof final J.ClassDeclaration classDecl
                    && classDecl.getName() == identifier;
        }

        private boolean isEnumSwitchCaseLabel(JavaType.Variable fieldType,
                                              J.Identifier identifier) {
            final Object parent = getCursor().getParentTreeCursor().getValue();
            final JavaType.FullyQualified varType = TypeUtils.asFullyQualified(
                    fieldType.getType());
            return parent instanceof final J.Case caseStmt
                    && varType != null
                    && varType.getKind() == JavaType.FullyQualified.Kind.Enum
                    && caseStmt.getCaseLabels().contains(identifier);
        }

        private boolean shouldQualify(String ownerFqn, String memberName) {
            final String memberFqn = ownerFqn + DOT + memberName;
            return specificMembersToQualify.contains(memberFqn)
                    || wildcardOwnersToQualify.contains(ownerFqn)
                            && !keptExplicitMembers.contains(memberFqn);
        }

    }

}
