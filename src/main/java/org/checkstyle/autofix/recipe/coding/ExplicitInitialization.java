///////////////////////////////////////////////////////////////////////////////////////////////
// checkstyle-openrewrite-recipes: Automatically fix Checkstyle violations with OpenRewrite.
// Copyright (C) 2027 The Checkstyle OpenRewrite Recipes Authors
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
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.checkstyle.autofix.marker.checks.ExplicitInitializationMarker;
import org.openrewrite.ExecutionContext;
import org.openrewrite.Recipe;
import org.openrewrite.TreeVisitor;
import org.openrewrite.java.JavaIsoVisitor;
import org.openrewrite.java.tree.Comment;
import org.openrewrite.java.tree.Expression;
import org.openrewrite.java.tree.J;
import org.openrewrite.java.tree.JLeftPadded;
import org.openrewrite.java.tree.JRightPadded;
import org.openrewrite.java.tree.JavaType;
import org.openrewrite.java.tree.Space;
import org.openrewrite.java.tree.TextComment;
import org.openrewrite.java.tree.TypeUtils;

public class ExplicitInitialization extends Recipe {

    private static final Set<String> TYPES_WITHOUT_SUPERCLASS =
            Set.of("java.lang.Object", "java.lang.Enum");

    public ExplicitInitialization() {
    }

    @Override
    public String getDescription() {
        return "Removes explicit initialization of fields to their default values.";
    }

    @Override
    public String getDisplayName() {
        return "ExplicitInitialization recipe";
    }

    @Override
    public TreeVisitor<?, ExecutionContext> getVisitor() {
        return new ExplicitInitializationVisitor();
    }

    private final class ExplicitInitializationVisitor extends JavaIsoVisitor<ExecutionContext> {

        private ExplicitInitializationVisitor() {
        }

        @Override
        public J.VariableDeclarations visitVariableDeclarations(
                J.VariableDeclarations declarations, ExecutionContext executionContext) {
            J.VariableDeclarations result =
                    super.visitVariableDeclarations(declarations, executionContext);
            final List<JRightPadded<J.VariableDeclarations.NamedVariable>> variables =
                    result.getPadding().getVariables();

            if (variables.stream().map(JRightPadded::getElement).anyMatch(this::isFixable)) {
                result = result.getPadding().withVariables(
                        variables.stream().map(this::removeInitializer).toList());
            }
            return result;
        }

        private JRightPadded<J.VariableDeclarations.NamedVariable> removeInitializer(
                JRightPadded<J.VariableDeclarations.NamedVariable> paddedVariable) {
            JRightPadded<J.VariableDeclarations.NamedVariable> result = paddedVariable;
            final J.VariableDeclarations.NamedVariable variable = paddedVariable.getElement();

            if (isFixable(variable)) {
                result = paddedVariable
                        .withElement(variable.withInitializer(null))
                        .withAfter(addComments(variable.getPadding().getInitializer(),
                                paddedVariable.getAfter()));
            }
            return result;
        }

        private boolean isFixable(J.VariableDeclarations.NamedVariable variable) {
            return variable.getInitializer() != null
                    && isViolationMarked(variable)
                    && !hasSuperclass(variable);
        }

        private boolean isViolationMarked(J.VariableDeclarations.NamedVariable variable) {
            return variable.getMarkers().findFirst(ExplicitInitializationMarker.class).isPresent();
        }

        // A superclass constructor may set the field before its initializer runs,
        // so the initializer is not redundant there.
        private boolean hasSuperclass(J.VariableDeclarations.NamedVariable variable) {
            return Optional.ofNullable(variable.getVariableType())
                    .map(type -> TypeUtils.asFullyQualified(type.getOwner()))
                    .map(JavaType.FullyQualified::getSupertype)
                    .map(JavaType.FullyQualified::getFullyQualifiedName)
                    .filter(TYPES_WITHOUT_SUPERCLASS::contains)
                    .isEmpty();
        }

        private Space addComments(JLeftPadded<Expression> initializer, Space after) {
            final List<Comment> comments =
                    new ArrayList<>(initializer.getBefore().getComments());
            comments.addAll(initializer.getElement().getPrefix().getComments());

            Space result = after;
            if (!comments.isEmpty()) {
                comments.addAll(after.getComments());
                comments.replaceAll(this::toBlockComment);
                final int last = comments.size() - 1;
                comments.set(last, comments.get(last).withSuffix(""));
                result = Space.SINGLE_SPACE.withComments(comments);
            }
            return result;
        }

        private Comment toBlockComment(Comment comment) {
            Comment result = comment;
            if (!comment.isMultiline()) {
                final TextComment textComment = (TextComment) comment;
                result = textComment.withMultiline(true).withText(textComment.getText() + " ");
            }
            return result;
        }

    }

}
