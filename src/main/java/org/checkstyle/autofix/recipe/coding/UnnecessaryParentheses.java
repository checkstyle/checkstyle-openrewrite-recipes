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

import org.checkstyle.autofix.marker.checks.UnnecessaryParenthesesMarker;
import org.openrewrite.ExecutionContext;
import org.openrewrite.Recipe;
import org.openrewrite.TreeVisitor;
import org.openrewrite.java.JavaVisitor;
import org.openrewrite.java.tree.J;
import org.openrewrite.java.tree.Space;

public class UnnecessaryParentheses extends Recipe {

    public UnnecessaryParentheses() {
    }

    @Override
    public String getDisplayName() {
        return "UnnecessaryParentheses Recipe";
    }

    @Override
    public String getDescription() {
        return "Removes unnecessary parentheses at Checkstyle violation locations.";
    }

    @Override
    public TreeVisitor<?, ExecutionContext> getVisitor() {
        return new UnnecessaryParenthesesVisitor();
    }

    private final class UnnecessaryParenthesesVisitor extends JavaVisitor<ExecutionContext> {

        private UnnecessaryParenthesesVisitor() {
        }

        @Override
        public <T extends J> J visitParentheses(
                J.Parentheses<T> parens, ExecutionContext executionContext) {
            final J.Parentheses<?> parensNode =
                    (J.Parentheses<?>) super.visitParentheses(parens, executionContext);
            J result = parensNode;
            if (isAtViolationLocation(parensNode)) {
                result = parensNode.getTree().withPrefix(parensNode.getPrefix());
            }
            return result;
        }

        @Override
        public J visitReturn(J.Return returnStatement, ExecutionContext executionContext) {
            final J.Return result = (J.Return) super.visitReturn(returnStatement, executionContext);
            return result.withExpression(separateFromKeyword(result.getExpression()));
        }

        @Override
        public J visitThrow(J.Throw throwStatement, ExecutionContext executionContext) {
            final J.Throw result = (J.Throw) super.visitThrow(throwStatement, executionContext);
            return result.withException(separateFromKeyword(result.getException()));
        }

        @Override
        public J visitAssert(J.Assert assertStatement, ExecutionContext executionContext) {
            final J.Assert result = (J.Assert) super.visitAssert(assertStatement, executionContext);
            return result.withCondition(separateFromKeyword(result.getCondition()));
        }

        @Override
        public J visitYield(J.Yield yieldStatement, ExecutionContext executionContext) {
            final J.Yield result = (J.Yield) super.visitYield(yieldStatement, executionContext);
            return result.withValue(separateFromKeyword(result.getValue()));
        }

        @Override
        public J visitCase(J.Case caseStatement, ExecutionContext executionContext) {
            J.Case result = (J.Case) super.visitCase(caseStatement, executionContext);
            final List<J> labels = new ArrayList<>(result.getCaseLabels());
            // label 'default' is a keyword itself, so only changed labels are separated
            if (labels.getFirst() != caseStatement.getCaseLabels().getFirst()) {
                labels.set(0, separateFromKeyword(labels.getFirst()));
                result = result.withCaseLabels(labels);
            }
            return result;
        }

        /**
         * Adds a space before the tree if it is joined to the keyword it follows. This happens
         * when parentheses are removed, for example {@code return(value)} to {@code returnvalue}.
         *
         * @param <T> the type of the tree
         * @param tree the tree that follows the keyword, or null if there is none
         * @return the tree, separated from the keyword
         */
        private <T extends J> T separateFromKeyword(T tree) {
            T result = tree;
            if (tree != null
                    && Character.isJavaIdentifierPart(tree.print(getCursor()).charAt(0))) {
                result = tree.withPrefix(Space.SINGLE_SPACE);
            }
            return result;
        }

        private boolean isAtViolationLocation(J.Parentheses<?> parens) {
            return parens.getMarkers()
                    .findFirst(UnnecessaryParenthesesMarker.class).isPresent();
        }

    }

}
