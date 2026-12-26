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

import java.util.List;

import org.checkstyle.autofix.marker.checks.StringLiteralEqualityMarker;
import org.openrewrite.ExecutionContext;
import org.openrewrite.Recipe;
import org.openrewrite.Tree;
import org.openrewrite.TreeVisitor;
import org.openrewrite.java.JavaVisitor;
import org.openrewrite.java.tree.Expression;
import org.openrewrite.java.tree.Flag;
import org.openrewrite.java.tree.J;
import org.openrewrite.java.tree.JContainer;
import org.openrewrite.java.tree.JLeftPadded;
import org.openrewrite.java.tree.JRightPadded;
import org.openrewrite.java.tree.JavaType;
import org.openrewrite.java.tree.Space;
import org.openrewrite.java.tree.TypeUtils;
import org.openrewrite.marker.Markers;

/**
 * Fixes Checkstyle StringLiteralEquality violations by replacing {@code ==}
 * and {@code !=} comparisons involving string literals with {@code equals()}.
 */
public class StringLiteralEquality extends Recipe {

    public StringLiteralEquality() {
    }

    @Override
    public String getDisplayName() {
        return "StringLiteralEquality recipe";
    }

    @Override
    public String getDescription() {
        return "Replaces == and != with equals() when Checkstyle reports "
                + "StringLiteralEquality violations.";
    }

    @Override
    public TreeVisitor<?, ExecutionContext> getVisitor() {
        return new StringLiteralEqualityVisitor();
    }

    private final class StringLiteralEqualityVisitor extends JavaVisitor<ExecutionContext> {

        private static final String EQUALS_METHOD = "equals";
        private static final String STRING_TYPE = "java.lang.String";
        private static final String OBJECT_TYPE = "java.lang.Object";
        private static final String OBJECT_PARAM = "anObject";

        private StringLiteralEqualityVisitor() {
        }

        @Override
        public J visitBinary(J.Binary binary, ExecutionContext executionContext) {
            final J.Binary visited = (J.Binary) super.visitBinary(binary, executionContext);
            J result = visited;
            if (isAtViolationLocation(visited) && isEqualityOperator(visited)) {
                result = replaceWithEquals(visited);
            }
            return result;
        }

        private boolean isAtViolationLocation(J.Binary binary) {
            return binary.getMarkers()
                    .findFirst(StringLiteralEqualityMarker.class).isPresent();
        }

        private boolean isEqualityOperator(J.Binary binary) {
            final J.Binary.Type operator = binary.getOperator();
            return operator == J.Binary.Type.Equal || operator == J.Binary.Type.NotEqual;
        }

        private J replaceWithEquals(J.Binary binary) {
            final Expression left = binary.getLeft().withPrefix(Space.EMPTY);
            final Space beforeOperator = binary.getPadding().getOperator().getBefore();
            final Space afterOperator = binary.getRight().getPrefix();
            final Expression right = binary.getRight().withPrefix(Space.EMPTY);

            final J.MethodInvocation invocation = buildEqualsCall(
                    left, right, keepIfHasComments(beforeOperator),
                    keepIfHasComments(afterOperator));

            J result = binary;
            if (invocation != null) {
                if (binary.getOperator() == J.Binary.Type.NotEqual) {
                    result = negate(invocation, binary.getPrefix());
                }
                else {
                    result = invocation.withPrefix(binary.getPrefix());
                }
            }
            return result;
        }

        private J.MethodInvocation buildEqualsCall(Expression left, Expression right,
                                                   Space selectAfter, Space argPrefix) {
            final Expression unwrappedLeft = unwrapParentheses(left);
            final Expression unwrappedRight = unwrapParentheses(right);
            final Expression receiver;
            final Expression argument;
            if (isStringLiteral(unwrappedLeft)) {
                receiver = left;
                argument = right;
            }
            else if (isStringLiteral(unwrappedRight)) {
                receiver = right;
                argument = left;
            }
            else if (isStringConcatenation(unwrappedLeft)) {
                receiver = ensureParenthesized(left);
                argument = right;
            }
            else if (isStringConcatenation(unwrappedRight)) {
                receiver = ensureParenthesized(right);
                argument = left;
            }
            else {
                receiver = null;
                argument = null;
            }

            J.MethodInvocation result = null;
            if (receiver != null) {
                final JavaType.Method methodType = createEqualsMethodType();
                final J.Identifier methodName = new J.Identifier(
                        Tree.randomId(), Space.EMPTY, Markers.EMPTY,
                        List.of(), EQUALS_METHOD, methodType, null);
                final JRightPadded<Expression> paddedReceiver =
                        new JRightPadded<>(receiver, selectAfter, Markers.EMPTY);
                final JRightPadded<Expression> paddedArgument =
                        new JRightPadded<>(argument.withPrefix(argPrefix),
                                Space.EMPTY, Markers.EMPTY);
                result = new J.MethodInvocation(
                        Tree.randomId(), Space.EMPTY, Markers.EMPTY,
                        paddedReceiver, null, methodName,
                        JContainer.build(List.of(paddedArgument)), methodType);
            }
            return result;
        }

        private Expression unwrapParentheses(Expression expression) {
            Expression result = expression;
            while (result instanceof final J.Parentheses<?> parens) {
                result = (Expression) parens.getTree();
            }
            return result;
        }

        private Expression ensureParenthesized(Expression expression) {
            final Expression result;
            if (expression instanceof J.Parentheses<?>) {
                result = expression;
            }
            else {
                result = new J.Parentheses<>(
                        Tree.randomId(), Space.EMPTY, Markers.EMPTY,
                        JRightPadded.build(expression));
            }
            return result;
        }

        private boolean isStringLiteral(Expression expression) {
            return expression instanceof final J.Literal literal
                    && TypeUtils.isString(literal.getType());
        }

        private boolean isStringConcatenation(Expression expression) {
            return expression instanceof final J.Binary binary
                    && binary.getOperator() == J.Binary.Type.Addition
                    && hasStringLiteralOperand(binary);
        }

        private boolean hasStringLiteralOperand(Expression expression) {
            final boolean result;
            if (isStringLiteral(expression)) {
                result = true;
            }
            else if (expression instanceof final J.Binary binary) {
                result = hasStringLiteralOperand(binary.getLeft())
                        || hasStringLiteralOperand(binary.getRight());
            }
            else {
                result = false;
            }
            return result;
        }

        private Space keepIfHasComments(Space space) {
            final Space result;
            if (space.getComments().isEmpty()) {
                result = Space.EMPTY;
            }
            else {
                result = space;
            }
            return result;
        }

        private J.Unary negate(J.MethodInvocation invocation, Space prefix) {
            final JLeftPadded<J.Unary.Type> notOperator =
                    new JLeftPadded<>(Space.EMPTY, J.Unary.Type.Not, Markers.EMPTY);
            return new J.Unary(
                    Tree.randomId(), prefix, Markers.EMPTY,
                    notOperator, invocation, JavaType.Primitive.Boolean);
        }

        private JavaType.Method createEqualsMethodType() {
            return new JavaType.Method(
                    null,
                    Flag.Public.getBitMask(),
                    TypeUtils.asFullyQualified(JavaType.buildType(STRING_TYPE)),
                    EQUALS_METHOD,
                    JavaType.Primitive.Boolean,
                    List.of(OBJECT_PARAM),
                    List.of(JavaType.buildType(OBJECT_TYPE)),
                    null, null, null, null);
        }

    }

}
