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

package org.checkstyle.autofix.recipe.modifier;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.function.BiFunction;

import org.checkstyle.autofix.marker.checks.RedundantModifierMarker;
import org.openrewrite.Cursor;
import org.openrewrite.ExecutionContext;
import org.openrewrite.Recipe;
import org.openrewrite.TreeVisitor;
import org.openrewrite.java.JavaIsoVisitor;
import org.openrewrite.java.tree.Comment;
import org.openrewrite.java.tree.J;
import org.openrewrite.java.tree.Space;
import org.openrewrite.java.tree.TypeTree;
import org.openrewrite.java.tree.TypeUtils;

/**
 * Fixes Checkstyle RedundantModifier violations by removing modifiers that have no effect.
 */
public class RedundantModifier extends Recipe {

    public RedundantModifier() {
    }

    @Override
    public String getDisplayName() {
        return "RedundantModifier recipe";
    }

    @Override
    public String getDescription() {
        return "Removes redundant modifiers.";
    }

    @Override
    public TreeVisitor<?, ExecutionContext> getVisitor() {
        return new RedundantModifierVisitor();
    }

    private static final class RedundantModifierVisitor extends JavaIsoVisitor<ExecutionContext> {

        /** The quote the check puts around the modifier in its message. */
        private static final String QUOTE = "'";

        private RedundantModifierVisitor() {
        }

        @Override
        public J.ClassDeclaration visitClassDeclaration(J.ClassDeclaration classDeclaration,
                                                        ExecutionContext executionContext) {
            J.ClassDeclaration result =
                    super.visitClassDeclaration(classDeclaration, executionContext);
            final List<J.Modifier> modifiers = new ArrayList<>(result.getModifiers());
            final Optional<Space> removed = removeReported(classDeclaration, modifiers);

            if (removed.isPresent()) {
                final J.ClassDeclaration.Kind kind = result.getPadding().getKind();
                result = result.getPadding().withKind(prepend(removed.get(), kind,
                        kind.getAnnotations(), J.ClassDeclaration.Kind::withAnnotations));
            }
            if (modifiers.size() < result.getModifiers().size()) {
                result = result.withModifiers(modifiers);
            }
            return result;
        }

        @Override
        public J.MethodDeclaration visitMethodDeclaration(J.MethodDeclaration method,
                                                          ExecutionContext executionContext) {
            J.MethodDeclaration result = super.visitMethodDeclaration(method, executionContext);

            if (!method.isConstructor() || !method.hasModifier(J.Modifier.Type.Public)
                    || !isPublicConstructorNeeded()) {
                final List<J.Modifier> modifiers = new ArrayList<>(result.getModifiers());
                final Optional<Space> removed = removeReported(method, modifiers);

                if (removed.isPresent()) {
                    result = prependToSignature(removed.get(), result);
                }
                if (modifiers.size() < result.getModifiers().size()) {
                    result = result.withModifiers(modifiers);
                }
            }
            return result;
        }

        @Override
        public J.VariableDeclarations visitVariableDeclarations(
                J.VariableDeclarations declarations, ExecutionContext executionContext) {
            J.VariableDeclarations result =
                    super.visitVariableDeclarations(declarations, executionContext);
            final List<J.Modifier> modifiers = new ArrayList<>(result.getModifiers());
            final Optional<Space> removed = removeReported(declarations, modifiers);

            if (removed.isPresent()) {
                result = result.withTypeExpression(
                        prependToType(removed.get(), result.getTypeExpression()));
            }
            if (modifiers.size() < result.getModifiers().size()) {
                result = result.withModifiers(modifiers);
            }
            return result;
        }

        private static J.MethodDeclaration prependToSignature(Space removed,
                                                              J.MethodDeclaration method) {
            final J.TypeParameters typeParameters = method.getAnnotations().getTypeParameters();
            final TypeTree returnType = method.getReturnTypeExpression();
            final J.MethodDeclaration result;
            if (typeParameters != null) {
                result = method.getAnnotations().withTypeParameters(
                        prepend(removed, typeParameters, typeParameters.getAnnotations(),
                                J.TypeParameters::withAnnotations));
            }
            else if (returnType != null) {
                result = method.withReturnTypeExpression(prependToType(removed, returnType));
            }
            else {
                final J.MethodDeclaration.IdentifierWithAnnotations name =
                        method.getAnnotations().getName();
                final List<J.Annotation> annotations = name.getAnnotations();
                if (annotations.isEmpty()) {
                    result = method.withName(method.getName().withPrefix(
                            merge(removed, method.getName().getPrefix())));
                }
                else {
                    result = method.getAnnotations().withName(
                            name.withAnnotations(prependToFirst(removed, annotations)));
                }
            }
            return result;
        }

        private static TypeTree prependToType(Space removed, TypeTree type) {
            final TypeTree result;
            if (type instanceof final J.AnnotatedType annotatedType) {
                // The space can be stored in the type or in its first annotation.
                result = prepend(merge(removed, annotatedType.getPrefix()),
                        annotatedType.withPrefix(Space.EMPTY), annotatedType.getAnnotations(),
                        J.AnnotatedType::withAnnotations);
            }
            else {
                result = type.withPrefix(merge(removed, type.getPrefix()));
            }
            return result;
        }

        /**
         * Checks if the class can be used where a constructor without {@code public} is not
         * accessible. The check reports such classes if their enclosing type is not public.
         *
         * @return true if the constructor should stay public
         */
        private boolean isPublicConstructorNeeded() {
            final Cursor classCursor = getCursor()
                    .dropParentUntil(J.ClassDeclaration.class::isInstance);
            final J.ClassDeclaration classDeclaration = classCursor.getValue();
            final Object enclosing = classCursor.getParentTreeCursor()
                    .getParentTreeCursor().getValue();
            return classDeclaration.hasModifier(J.Modifier.Type.Public)
                    || enclosing instanceof final J.ClassDeclaration outer && isInterface(outer)
                    || TypeUtils.isAssignableTo("java.io.Externalizable",
                            classDeclaration.getType());
        }

        private static boolean isInterface(J.ClassDeclaration classDeclaration) {
            return classDeclaration.getKind() == J.ClassDeclaration.Kind.Type.Interface
                    || classDeclaration.getKind() == J.ClassDeclaration.Kind.Type.Annotation;
        }

        /**
         * Removes the reported modifiers from the list.
         *
         * @param declaration declaration with violation markers
         * @param modifiers modifiers of the declaration, changed in place
         * @return space before the removed modifiers if nothing in the list follows them
         */
        private static Optional<Space> removeReported(J declaration,
                                                      List<J.Modifier> modifiers) {
            Optional<Space> result = Optional.empty();
            for (int index = modifiers.size() - 1; index >= 0; index--) {
                final J.Modifier modifier = modifiers.get(index);
                if (isReported(declaration, modifier)) {
                    final Space removed = modifier.getPrefix();
                    modifiers.remove(index);
                    if (index == modifiers.size()) {
                        result = Optional.of(result.map(space -> merge(removed, space))
                                .orElse(removed));
                    }
                    else {
                        final J.Modifier next = modifiers.get(index);
                        modifiers.set(index, prepend(removed, next, next.getAnnotations(),
                                J.Modifier::withAnnotations));
                    }
                }
            }
            return result;
        }

        private static boolean isReported(J declaration, J.Modifier modifier) {
            final String quoted = QUOTE + keywordOf(modifier) + QUOTE;
            return modifier.getAnnotations().isEmpty()
                    && declaration.getMarkers().findAll(RedundantModifierMarker.class).stream()
                    .map(marker -> marker.violation().getMessage())
                    .anyMatch(message -> message.contains(quoted));
        }

        /**
         * Returns the word the modifier is written with. {@code J.Modifier.getKeyword} holds it
         * only for a language extension, so for every modifier of Java it is the name of the type.
         *
         * @param modifier the modifier
         * @return the word of the modifier
         */
        private static String keywordOf(J.Modifier modifier) {
            final String result;
            if (modifier.getType() == J.Modifier.Type.LanguageExtension) {
                result = modifier.getKeyword();
            }
            else if (modifier.getType() == J.Modifier.Type.NonSealed) {
                result = "non-sealed";
            }
            else {
                result = modifier.getType().name().toLowerCase(Locale.ROOT);
            }
            return result;
        }

        /**
         * Replaces whitespace before the element, or before its first annotation, with the
         * space of the removed modifier.
         *
         * @param <T> type of the element
         * @param removed space before the removed modifier
         * @param element element that follows the removed modifier
         * @param annotations annotations of the element
         * @param setter sets annotations of the element
         * @return element with the new space
         */
        private static <T extends J> T prepend(Space removed, T element,
                                               List<J.Annotation> annotations,
                                               BiFunction<T, List<J.Annotation>, T> setter) {
            final T result;
            if (annotations.isEmpty()) {
                result = element.withPrefix(merge(removed, element.getPrefix()));
            }
            else {
                result = setter.apply(element, prependToFirst(removed, annotations));
            }
            return result;
        }

        private static List<J.Annotation> prependToFirst(Space removed,
                                                         List<J.Annotation> annotations) {
            final List<J.Annotation> result = new ArrayList<>(annotations);
            final J.Annotation first = annotations.get(0);
            result.set(0, first.withPrefix(merge(removed, first.getPrefix())));
            return result;
        }

        private static Space merge(Space removed, Space next) {
            final List<Comment> comments = new ArrayList<>(removed.getComments());
            comments.addAll(next.getComments());
            return Space.build(removed.getWhitespace(), comments);
        }

    }

}
