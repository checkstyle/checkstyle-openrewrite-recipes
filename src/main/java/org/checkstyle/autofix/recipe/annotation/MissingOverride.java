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

package org.checkstyle.autofix.recipe.annotation;

import java.util.ArrayList;
import java.util.List;

import org.checkstyle.autofix.marker.checks.MissingOverrideMarker;
import org.openrewrite.ExecutionContext;
import org.openrewrite.Recipe;
import org.openrewrite.Tree;
import org.openrewrite.TreeVisitor;
import org.openrewrite.java.JavaIsoVisitor;
import org.openrewrite.java.tree.Comment;
import org.openrewrite.java.tree.J;
import org.openrewrite.java.tree.JavaType;
import org.openrewrite.java.tree.Space;
import org.openrewrite.java.tree.TypeTree;
import org.openrewrite.marker.Markers;

/**
 * Fixes Checkstyle MissingOverride violations by adding @Override annotation to methods that
 * override a method from a superclass or interface.
 */
public class MissingOverride extends Recipe {

    public MissingOverride() {
    }

    @Override
    public String getDisplayName() {
        return "Missing Override annotation";
    }

    @Override
    public String getDescription() {
        return "Add @Override annotation to methods that override a method "
                + "from a superclass or interface.";
    }

    @Override
    public TreeVisitor<?, ExecutionContext> getVisitor() {
        return new MissingOverride.MissingOverrideVisitor();
    }

    private final class MissingOverrideVisitor extends JavaIsoVisitor<ExecutionContext> {

        private static final String OVERRIDE = "Override";

        private MissingOverrideVisitor() {
        }

        @Override
        public J.MethodDeclaration visitMethodDeclaration(J.MethodDeclaration method,
            ExecutionContext executionContext) {
            J.MethodDeclaration newMethod = method;

            final boolean hasOverride = newMethod.getLeadingAnnotations().stream()
                    .anyMatch(annotation -> OVERRIDE.equals(annotation.getSimpleName()));

            if (!hasOverride && isViolationMarked(newMethod)) {

                final J.Identifier overrideIdentifier = new J.Identifier(
                    Tree.randomId(),
                    Space.EMPTY,
                    Markers.EMPTY,
                    null,
                    OVERRIDE,
                    JavaType.buildType("@java.lang.Override"),
                    null
                );

                J.Annotation overrideAnnotation = new J.Annotation(
                    Tree.randomId(),
                    Space.EMPTY,
                    Markers.EMPTY,
                    overrideIdentifier,
                    null
                );

                final String newIndent = "\n" + newMethod.getPrefix().getIndent();
                final List<J.Annotation> annotations =
                    new ArrayList<>(newMethod.getLeadingAnnotations());
                final List<J.Modifier> modifiers = new ArrayList<>(newMethod.getModifiers());
                final J.TypeParameters typeParameters =
                    newMethod.getAnnotations().getTypeParameters();
                final Space headerPrefix;

                if (!modifiers.isEmpty()) {
                    headerPrefix = modifiers.get(0).getPrefix();
                    modifiers.set(0, modifiers.get(0).withPrefix(Space.format(newIndent)));
                    newMethod = newMethod.withModifiers(modifiers);
                }
                else if (typeParameters != null) {
                    headerPrefix = typeParameters.getPrefix();
                    newMethod = newMethod.getAnnotations().withTypeParameters(
                            typeParameters.withPrefix(Space.format(newIndent)));
                }
                else {
                    final TypeTree typeTree = newMethod.getReturnTypeExpression();
                    headerPrefix = typeTree.getPrefix();
                    newMethod = newMethod.withReturnTypeExpression(
                            typeTree.withPrefix(Space.format(newIndent)));
                }

                if (!annotations.isEmpty()) {
                    overrideAnnotation = overrideAnnotation
                            .withPrefix(getOverridePrefix(headerPrefix, newIndent));
                }
                annotations.add(overrideAnnotation);

                newMethod = newMethod.withLeadingAnnotations(annotations);
            }
            return super.visitMethodDeclaration(newMethod, executionContext);
        }

        /**
         * Builds the prefix of the new annotation. Comments which preceded the method
         * header are moved here, so that they stay right after the existing annotations.
         *
         * @param headerPrefix original prefix of the method header
         * @param newIndent line break followed by the method indentation
         * @return prefix for the Override annotation
         */
        private Space getOverridePrefix(Space headerPrefix, String newIndent) {
            final Space result;
            if (headerPrefix.getComments().isEmpty()) {
                result = Space.format(newIndent);
            }
            else {
                final List<Comment> comments = new ArrayList<>(headerPrefix.getComments());
                final int lastIndex = comments.size() - 1;
                comments.set(lastIndex, comments.get(lastIndex).withSuffix(newIndent));
                result = headerPrefix.withComments(comments);
            }
            return result;
        }

        private boolean isViolationMarked(J.MethodDeclaration methodDeclaration) {
            return methodDeclaration.getMarkers()
                    .findFirst(MissingOverrideMarker.class).isPresent();
        }

    }

}
