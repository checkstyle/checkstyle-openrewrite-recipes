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

import java.util.List;

import org.checkstyle.autofix.marker.checks.EqualsAvoidNullMarker;
import org.openrewrite.ExecutionContext;
import org.openrewrite.Recipe;
import org.openrewrite.Tree;
import org.openrewrite.TreeVisitor;
import org.openrewrite.java.JavaIsoVisitor;
import org.openrewrite.java.tree.Expression;
import org.openrewrite.java.tree.J;
import org.openrewrite.java.tree.JRightPadded;
import org.openrewrite.java.tree.Space;
import org.openrewrite.marker.Markers;

/**
 * Fixes Checkstyle EqualsAvoidNull violations by moving the string literal
 * to the left side of the comparison.
 */
public class EqualsAvoidNull extends Recipe {

    public EqualsAvoidNull() {
    }

    @Override
    public String getDisplayName() {
        return "EqualsAvoidNull recipe";
    }

    @Override
    public String getDescription() {
        return "Moves string literals to the left side of equals comparisons.";
    }

    @Override
    public TreeVisitor<?, ExecutionContext> getVisitor() {
        return new EqualsAvoidNullVisitor();
    }

    private final class EqualsAvoidNullVisitor extends JavaIsoVisitor<ExecutionContext> {

        private EqualsAvoidNullVisitor() {
        }

        @Override
        public J.MethodInvocation visitMethodInvocation(J.MethodInvocation method,
                                                        ExecutionContext executionContext) {
            J.MethodInvocation result = super.visitMethodInvocation(method, executionContext);

            if (isViolationMarked(result) && isVariable(result.getSelect())) {
                final Expression argument = result.getArguments().get(0);
                final Expression left = argument.withPrefix(
                    argument.getPrefix().withWhitespace(""));
                final Expression right = result.getSelect();
                result = result
                        .withSelect(addParentheses(left))
                        .withArguments(List.of(right));
            }
            return result;
        }

        private boolean isVariable(Expression expression) {
            return expression instanceof J.Identifier || expression instanceof J.FieldAccess;
        }

        private boolean isViolationMarked(J.MethodInvocation method) {
            return method.getMarkers()
                    .findFirst(EqualsAvoidNullMarker.class).isPresent();
        }

        private Expression addParentheses(Expression expression) {
            Expression result = expression;
            if (expression instanceof J.Binary || expression instanceof J.Assignment) {
                result = new J.Parentheses<>(Tree.randomId(), Space.EMPTY, Markers.EMPTY,
                        JRightPadded.build(expression));
            }
            return result;
        }

    }

}
