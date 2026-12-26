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
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

import org.checkstyle.autofix.marker.checks.NoArrayTrailingCommaMarker;
import org.openrewrite.ExecutionContext;
import org.openrewrite.Recipe;
import org.openrewrite.TreeVisitor;
import org.openrewrite.java.JavaIsoVisitor;
import org.openrewrite.java.marker.TrailingComma;
import org.openrewrite.java.tree.Comment;
import org.openrewrite.java.tree.Expression;
import org.openrewrite.java.tree.J;
import org.openrewrite.java.tree.JContainer;
import org.openrewrite.java.tree.JRightPadded;
import org.openrewrite.java.tree.Space;

/**
 * Fixes Checkstyle NoArrayTrailingComma violations by removing the trailing comma
 * after the last element of array initializers.
 */
public class NoArrayTrailingComma extends Recipe {

    public NoArrayTrailingComma() {
    }

    @Override
    public String getDisplayName() {
        return "NoArrayTrailingComma recipe";
    }

    @Override
    public String getDescription() {
        return "Remove trailing comma from array initializers "
                + "to satisfy the NoArrayTrailingComma check.";
    }

    @Override
    public TreeVisitor<?, ExecutionContext> getVisitor() {
        return new NoArrayTrailingCommaVisitor();
    }

    private static final class NoArrayTrailingCommaVisitor
            extends JavaIsoVisitor<ExecutionContext> {

        private NoArrayTrailingCommaVisitor() {
        }

        @Override
        public J.NewArray visitNewArray(J.NewArray newArray, ExecutionContext executionContext) {
            J.NewArray result = super.visitNewArray(newArray, executionContext);
            final JContainer<Expression> initializer = result.getPadding().getInitializer();

            if (initializer != null) {
                final JRightPadded<Expression> lastElement =
                        initializer.getPadding().getElements().getLast();
                final TrailingComma trailingComma = lastElement.getMarkers()
                        .findFirst(TrailingComma.class).orElse(null);

                if (trailingComma != null && containsViolation(lastElement.getElement())) {
                    result = result.getPadding().withInitializer(
                            removeTrailingComma(initializer, trailingComma));
                }
            }
            return result;
        }

        private static JContainer<Expression> removeTrailingComma(
                JContainer<Expression> initializer, TrailingComma trailingComma) {
            final List<JRightPadded<Expression>> elements =
                    new ArrayList<>(initializer.getPadding().getElements());
            final JRightPadded<Expression> lastElement = elements.removeLast();
            elements.add(JRightPadded.build(lastElement.getElement())
                    .withAfter(joinSpaces(lastElement.getAfter(), trailingComma.getSuffix())));
            return initializer.getPadding().withElements(elements);
        }

        /**
         * Checks the whole element, because the comma is not a separate node in OpenRewrite.
         * The violation is therefore on the last node before the comma. For example, in
         * {@code {{1, 2}, {5, 6},}} it is on {@code 6}.
         *
         * @param element the last element of an array initializer
         * @return true if the element or any node inside it has the violation
         */
        private boolean containsViolation(Expression element) {
            final AtomicBoolean found = new AtomicBoolean();
            new ViolationFinder().visit(element, found, getCursor());
            return found.get();
        }

        /**
         * Joins the spaces before and after the comma, so that comments on both sides are kept.
         *
         * @param beforeComma the space before the comma
         * @param afterComma the space after the comma
         * @return the space that replaces the comma
         */
        private static Space joinSpaces(Space beforeComma, Space afterComma) {
            final List<Comment> comments = new ArrayList<>(beforeComma.getComments());
            final Space result;
            if (comments.isEmpty()) {
                result = afterComma;
            }
            else {
                final Comment lastComment = comments.removeLast();
                comments.add(lastComment.withSuffix(
                        lastComment.getSuffix() + afterComma.getWhitespace()));
                comments.addAll(afterComma.getComments());
                result = beforeComma.withComments(comments);
            }
            return result;
        }

    }

    private static final class ViolationFinder extends JavaIsoVisitor<AtomicBoolean> {

        private ViolationFinder() {
        }

        @Override
        public J preVisit(J tree, AtomicBoolean found) {
            if (tree.getMarkers().findFirst(NoArrayTrailingCommaMarker.class).isPresent()) {
                found.set(true);
            }
            return tree;
        }

    }

}
