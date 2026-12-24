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

package org.checkstyle.autofix.recipe.coding;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

import org.checkstyle.autofix.marker.checks.RequireThisMarker;
import org.openrewrite.Cursor;
import org.openrewrite.ExecutionContext;
import org.openrewrite.Recipe;
import org.openrewrite.Tree;
import org.openrewrite.TreeVisitor;
import org.openrewrite.java.JavaVisitor;
import org.openrewrite.java.tree.Expression;
import org.openrewrite.java.tree.Flag;
import org.openrewrite.java.tree.J;
import org.openrewrite.java.tree.JLeftPadded;
import org.openrewrite.java.tree.JavaType;
import org.openrewrite.java.tree.Space;
import org.openrewrite.java.tree.TypeUtils;
import org.openrewrite.java.tree.TypedTree;
import org.openrewrite.marker.Markers;

/**
 * Fixes Checkstyle RequireThis violations by qualifying references to instance fields
 * and methods with {@code this}. Only names that already refer to an instance member
 * are changed, so the fix does not alter the behavior of the code.
 */
public class RequireThis extends Recipe {

    public RequireThis() {
    }

    @Override
    public String getDisplayName() {
        return "RequireThis recipe";
    }

    @Override
    public String getDescription() {
        return "Qualifies references to instance fields and methods with `this`.";
    }

    @Override
    public TreeVisitor<?, ExecutionContext> getVisitor() {
        return new RequireThisVisitor();
    }

    private final class RequireThisVisitor extends JavaVisitor<ExecutionContext> {

        private static final String THIS = "this";

        private RequireThisVisitor() {
        }

        @Override
        public J visitIdentifier(J.Identifier identifier, ExecutionContext executionContext) {
            final JavaType.Variable field = identifier.getFieldType();
            final JavaType type = identifier.getType();
            J result = identifier;

            if (isAtViolationLocation(identifier) && isInstanceField(field)
                    && isUnqualifiedReference(identifier) && !isPossibleConstant(field, type)) {
                final Expression qualifier = createQualifier(
                        (JavaType.FullyQualified) field.getOwner(), field.hasFlags(Flag.Private));

                if (qualifier != null) {
                    result = select(qualifier.withPrefix(identifier.getPrefix()),
                            identifier.withPrefix(Space.EMPTY), type);
                }
            }
            return result;
        }

        @Override
        public J visitMethodInvocation(J.MethodInvocation method,
                                       ExecutionContext executionContext) {
            final J.MethodInvocation invocation =
                    (J.MethodInvocation) super.visitMethodInvocation(method, executionContext);

            return Optional.ofNullable(method.getMethodType())
                    .filter(type -> isAtViolationLocation(method.getName()))
                    .filter(type -> method.getSelect() == null)
                    .filter(type -> !type.hasFlags(Flag.Static))
                    .map(type -> {
                        return createQualifier(type.getDeclaringType(),
                                type.hasFlags(Flag.Private));
                    })
                    .map(invocation::withSelect)
                    .orElse(invocation);
        }

        private boolean isAtViolationLocation(J.Identifier identifier) {
            return identifier.getMarkers().findFirst(RequireThisMarker.class).isPresent();
        }

        private boolean isInstanceField(JavaType.Variable variable) {
            return variable != null
                    && variable.getOwner() instanceof JavaType.FullyQualified
                    && !variable.hasFlags(Flag.Static);
        }

        private boolean isUnqualifiedReference(J.Identifier identifier) {
            final J parent = getCursor().getParentTreeCursor().getValue();
            final boolean result;

            if (parent instanceof final J.FieldAccess fieldAccess) {
                result = !fieldAccess.getName().isScope(identifier);
            }
            else if (parent instanceof final J.VariableDeclarations.NamedVariable variable) {
                result = !variable.getName().isScope(identifier);
            }
            else {
                result = true;
            }
            return result;
        }

        /**
         * A constant field stops being a constant expression once it is qualified, so
         * {@code case MAX:} or {@code byte b = MAX;} would not compile with {@code this.MAX}.
         *
         * @param field the referenced field
         * @param type the type of the field
         * @return true if the field may be a constant variable
         */
        private boolean isPossibleConstant(JavaType.Variable field, JavaType type) {
            final JavaType.FullyQualified owner = (JavaType.FullyQualified) field.getOwner();
            return field.hasFlags(Flag.Final)
                    && (type instanceof JavaType.Primitive || TypeUtils.isString(type))
                    && owner.getKind() != JavaType.FullyQualified.Kind.Record
                    && !isInitializedAtRuntime(field);
        }

        private boolean isInitializedAtRuntime(JavaType.Variable field) {
            return getCursor().getPathAsStream(J.Block.class::isInstance)
                    .flatMap(block -> ((J.Block) block).getStatements().stream())
                    .filter(J.VariableDeclarations.class::isInstance)
                    .flatMap(statement -> {
                        return ((J.VariableDeclarations) statement).getVariables().stream();
                    })
                    .filter(variable -> isDeclarationOf(variable, field))
                    .anyMatch(variable -> {
                        return variable.getInitializer() == null
                                || variable.getInitializer() instanceof J.MethodInvocation;
                    });
        }

        private boolean isDeclarationOf(J.VariableDeclarations.NamedVariable variable,
                                        JavaType.Variable field) {
            return variable.getSimpleName().equals(field.getName())
                    && Optional.ofNullable(variable.getVariableType())
                        .filter(type -> TypeUtils.isOfType(type.getOwner(), field.getOwner()))
                        .isPresent();
        }

        /**
         * Creates {@code this} or {@code Outer.this}, depending on which enclosing type
         * the member belongs to.
         *
         * @param owner the type that declares the member
         * @param isPrivate whether the member is private and therefore not inherited
         * @return the qualifier, or null if the enclosing type cannot be named
         */
        private Expression createQualifier(JavaType.FullyQualified owner, boolean isPrivate) {
            final List<TypedTree> enclosingTypes = getEnclosingTypes();
            return enclosingTypes.stream()
                    .filter(enclosing -> hasMember(enclosing.getType(), owner, isPrivate))
                    .findFirst()
                    .map(enclosing -> {
                        return createThis(enclosing, enclosing == enclosingTypes.getFirst());
                    })
                    .orElse(null);
        }

        private Expression createThis(TypedTree enclosing, boolean isInnermost) {
            final JavaType type = enclosing.getType();
            final J.Identifier self = createIdentifier(THIS, type);
            Expression result = null;

            if (isInnermost) {
                result = self;
            }
            else if (enclosing instanceof final J.ClassDeclaration outer) {
                result = select(createIdentifier(outer.getSimpleName(), type), self, type);
            }
            return result;
        }

        private List<TypedTree> getEnclosingTypes() {
            final List<TypedTree> result = new ArrayList<>();
            final Iterator<Cursor> blocks = getCursor()
                    .getPathAsCursors(cursor -> cursor.getValue() instanceof J.Block);
            while (blocks.hasNext()) {
                final J parent = blocks.next().getParentTreeCursor().getValue();
                if (parent instanceof J.ClassDeclaration || parent instanceof J.NewClass) {
                    result.add((TypedTree) parent);
                }
            }
            return result;
        }

        private boolean hasMember(JavaType type, JavaType.FullyQualified owner,
                                  boolean isPrivate) {
            final String ownerName = owner.getFullyQualifiedName();
            final boolean result;

            if (isPrivate) {
                result = TypeUtils.isOfClassType(type, ownerName);
            }
            else {
                result = TypeUtils.isAssignableTo(ownerName, type);
            }
            return result;
        }

        private J.Identifier createIdentifier(String name, JavaType type) {
            return new J.Identifier(Tree.randomId(), Space.EMPTY, Markers.EMPTY,
                    null, name, type, null);
        }

        private J.FieldAccess select(Expression target, J.Identifier name,
                                     JavaType type) {
            return new J.FieldAccess(Tree.randomId(), target.getPrefix(), Markers.EMPTY,
                    target.withPrefix(Space.EMPTY),
                    new JLeftPadded<>(Space.EMPTY, name, Markers.EMPTY), type);
        }

    }

}
