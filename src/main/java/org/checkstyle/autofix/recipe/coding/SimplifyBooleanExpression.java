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

import org.openrewrite.ExecutionContext;
import org.openrewrite.Recipe;
import org.openrewrite.TreeVisitor;
import org.openrewrite.java.JavaVisitor;
import org.openrewrite.java.tree.Expression;
import org.openrewrite.java.tree.J;
import org.openrewrite.java.tree.Space;
import org.openrewrite.marker.Markers;

/**
 * Fixes Checkstyle SimplifyBooleanExpression violations by simplifying over-complicated
 * boolean expressions such as {@code x == true}, {@code x != false}, and {@code !true}.
 */
public class SimplifyBooleanExpression extends Recipe {

    public SimplifyBooleanExpression() {
    }

    @Override
    public String getDisplayName() {
        return "SimplifyBooleanExpression recipe";
    }

    @Override
    public String getDescription() {
        return "Simplifies over-complicated boolean expressions.";
    }

    @Override
    public TreeVisitor<?, ExecutionContext> getVisitor() {
        return new SimplifyBooleanExpressionVisitor();
    }

    private static final class SimplifyBooleanExpressionVisitor
            extends JavaVisitor<ExecutionContext> {

        private SimplifyBooleanExpressionVisitor() {
        }

        @Override
        public J visitBinary(J.Binary binary, ExecutionContext executionContext) {
            final J.Binary result = (J.Binary) super.visitBinary(binary, executionContext);
            final J.Binary.Type operator = result.getOperator();
            if (operator == J.Binary.Type.Equal || operator == J.Binary.Type.NotEqual) {
                final Boolean leftBool = getBooleanLiteral(result.getLeft());
                final Boolean rightBool = getBooleanLiteral(result.getRight());
                if (rightBool != null) {
                    return simplifyComparison(result.getLeft(), rightBool,
                            operator == J.Binary.Type.Equal, result.getPrefix());
                }
                if (leftBool != null) {
                    return simplifyComparison(result.getRight(), leftBool,
                            operator == J.Binary.Type.Equal, result.getPrefix());
                }
            }
            return result;
        }

        @Override
        public J visitUnary(J.Unary unary, ExecutionContext executionContext) {
            final J.Unary result = (J.Unary) super.visitUnary(unary, executionContext);
            if (result.getOperator() == J.Unary.Type.Not) {
                final Boolean inner = getBooleanLiteral(result.getExpression());
                if (inner != null && result.getExpression() instanceof J.Literal literal) {
                    final boolean negated = !inner;
                    return literal.withValue(negated)
                            .withValueSource(Boolean.toString(negated))
                            .withPrefix(result.getPrefix());
                }
            }
            return result;
        }

        private static Boolean getBooleanLiteral(Expression expr) {
            final Boolean value;
            if (expr instanceof J.Literal literal && literal.getValue() instanceof Boolean bool) {
                value = bool;
            }
            else {
                value = null;
            }
            return value;
        }

        private static Expression simplifyComparison(Expression other, boolean literalValue,
                                                     boolean isEqual, Space prefix) {
            final boolean keepPositive = (isEqual && literalValue) || (!isEqual && !literalValue);
            final Expression trimmed = other.withPrefix(Space.EMPTY);
            final Expression result;
            if (keepPositive) {
                result = trimmed.withPrefix(prefix);
            }
            else {
                result = new J.Unary(
                        other.getId(),
                        prefix,
                        Markers.EMPTY,
                        new org.openrewrite.java.tree.JLeftPadded<>(
                                Space.EMPTY, J.Unary.Type.Not, Markers.EMPTY),
                        trimmed,
                        other.getType()
                );
            }
            return result;
        }

    }

}
