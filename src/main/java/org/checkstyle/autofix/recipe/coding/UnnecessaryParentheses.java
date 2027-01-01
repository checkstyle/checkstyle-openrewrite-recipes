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
            return result.withExpression(separateFromKeyword(
                    returnStatement.getExpression(), result.getExpression()));
        }

        @Override
        public J visitThrow(J.Throw throwStatement, ExecutionContext executionContext) {
            final J.Throw result = (J.Throw) super.visitThrow(throwStatement, executionContext);
            return result.withException(separateFromKeyword(
                    throwStatement.getException(), result.getException()));
        }

        @Override
        public J visitAssert(J.Assert assertStatement, ExecutionContext executionContext) {
            final J.Assert result = (J.Assert) super.visitAssert(assertStatement, executionContext);
            return result.withCondition(separateFromKeyword(
                    assertStatement.getCondition(), result.getCondition()));
        }

        @Override
        public J visitYield(J.Yield yieldStatement, ExecutionContext executionContext) {
            final J.Yield result = (J.Yield) super.visitYield(yieldStatement, executionContext);
            return result.withValue(separateFromKeyword(
                    yieldStatement.getValue(), result.getValue()));
        }

        @Override
        public J visitCase(J.Case caseStatement, ExecutionContext executionContext) {
            final J.Case result = (J.Case) super.visitCase(caseStatement, executionContext);
            final List<J> labels = new ArrayList<>(result.getCaseLabels());
            labels.set(0, separateFromKeyword(
                    caseStatement.getCaseLabels().getFirst(), labels.getFirst()));
            return result.withCaseLabels(labels)
                    .withGuard(separateFromKeyword(caseStatement.getGuard(), result.getGuard()));
        }

        /**
         * Adds a space before the tree if it is joined to the keyword it follows. This happens
         * when parentheses are removed, for example {@code return(value)} to {@code returnvalue}.
         * A tree that was not changed by the visit is returned as is.
         *
         * @param <T> the type of the tree
         * @param original the tree before the visit, or null if there is none
         * @param visited the tree after the visit, or null if there is none
         * @return the visited tree, separated from the keyword
         */
        private <T extends J> T separateFromKeyword(T original, T visited) {
            T result = visited;
            if (visited != original
                    && Character.isJavaIdentifierPart(visited.print(getCursor()).charAt(0))) {
                result = visited.withPrefix(Space.SINGLE_SPACE);
            }
            return result;
        }

        private boolean isAtViolationLocation(J.Parentheses<?> parens) {
            return parens.getMarkers()
                    .findFirst(UnnecessaryParenthesesMarker.class).isPresent();
        }

    }

}
