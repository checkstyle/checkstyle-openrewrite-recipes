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

import org.checkstyle.autofix.marker.checks.UnnecessaryNullCheckWithInstanceOfMarker;
import org.openrewrite.Cursor;
import org.openrewrite.ExecutionContext;
import org.openrewrite.Recipe;
import org.openrewrite.TreeVisitor;
import org.openrewrite.java.JavaVisitor;
import org.openrewrite.java.tree.Comment;
import org.openrewrite.java.tree.Expression;
import org.openrewrite.java.tree.J;
import org.openrewrite.java.tree.Space;

/**
 * Fixes Checkstyle UnnecessaryNullCheckWithInstanceOf violations by removing the null check.
 * The null check stays if the condition could behave differently without it.
 */
public class UnnecessaryNullCheckWithInstanceOf extends Recipe {

    public UnnecessaryNullCheckWithInstanceOf() {
    }

    @Override
    public String getDisplayName() {
        return "UnnecessaryNullCheckWithInstanceOf recipe";
    }

    @Override
    public String getDescription() {
        return "Remove the null check that is unnecessary because of an `instanceof` "
                + "with the same variable.";
    }

    @Override
    public TreeVisitor<?, ExecutionContext> getVisitor() {
        return new UnnecessaryNullCheckWithInstanceOfVisitor();
    }

    private static final class UnnecessaryNullCheckWithInstanceOfVisitor
            extends JavaVisitor<ExecutionContext> {

        private UnnecessaryNullCheckWithInstanceOfVisitor() {
        }

        @Override
        public J visitBinary(J.Binary binary, ExecutionContext executionContext) {
            final J.Binary visited = (J.Binary) super.visitBinary(binary, executionContext);
            final List<Expression> operands = new ArrayList<>();
            collectOperands(getChain(), operands);
            final Space beforeOperator = visited.getPadding().getOperator().getBefore();

            J result = visited;
            if (isRemovable(visited.getLeft(), operands)) {
                final List<Comment> comments = getComments(visited.getLeft());
                comments.addAll(beforeOperator.getComments());
                result = replace(visited, visited.getRight(), comments);
            }
            else if (isRemovable(visited.getRight(), operands)
                    && beforeOperator.getComments().isEmpty()
                    && getComments(visited.getRight()).isEmpty()) {
                result = replace(visited, visited.getLeft(), List.of());
            }
            return result;
        }

        private J replace(J.Binary binary, Expression operand, List<Comment> removedComments) {
            final List<Comment> comments = new ArrayList<>(binary.getPrefix().getComments());
            comments.addAll(removedComments);
            comments.addAll(operand.getPrefix().getComments());
            return operand.withPrefix(binary.getPrefix().withComments(comments));
        }

        private List<Comment> getComments(Expression expression) {
            final List<Comment> comments = new ArrayList<>(expression.getPrefix().getComments());
            if (expression instanceof final J.Parentheses<?> parentheses) {
                comments.addAll(getComments((Expression) parentheses.getTree()));
                comments.addAll(parentheses.getPadding().getTree().getAfter().getComments());
            }
            else if (expression instanceof final J.Binary binary) {
                comments.addAll(binary.getPadding().getOperator().getBefore().getComments());
                comments.addAll(getComments(binary.getRight()));
            }
            return comments;
        }

        /**
         * Returns the whole {@code &&} chain that the current tree belongs to.
         *
         * @return the outermost tree of the chain
         */
        private Expression getChain() {
            Cursor chain = getCursor();
            while (isPartOfChain(chain.getParentTreeCursor().getValue())) {
                chain = chain.getParentTreeCursor();
            }
            return chain.getValue();
        }

        private boolean isPartOfChain(Object tree) {
            return tree instanceof J.Parentheses<?> || isAnd(tree);
        }

        private boolean isAnd(Object tree) {
            return tree instanceof final J.Binary binary
                    && binary.getOperator() == J.Binary.Type.And;
        }

        /**
         * Collects the operands of the chain in the order of their evaluation.
         *
         * @param expression the chain or a part of it
         * @param operands the list for the operands, without parentheses
         */
        private void collectOperands(Expression expression, List<Expression> operands) {
            final Expression operand = expression.unwrap();
            if (isAnd(operand)) {
                final J.Binary binary = (J.Binary) operand;
                collectOperands(binary.getLeft(), operands);
                collectOperands(binary.getRight(), operands);
            }
            else {
                operands.add(operand);
            }
        }

        private boolean isRemovable(Expression expression, List<Expression> operands) {
            boolean result = false;
            if (expression.unwrap() instanceof final J.Binary nullCheck
                    && isAtViolationLocation(nullCheck)) {
                final String variable = getCheckedVariable(nullCheck);
                final int index = operands.indexOf(nullCheck);
                for (int other = 0; other < operands.size(); other++) {
                    if (operands.get(other) instanceof final J.InstanceOf instanceOf
                            && isVariable(instanceOf.getExpression(), variable)) {
                        result = result || operands
                                .subList(Math.min(index, other) + 1, Math.max(index, other))
                                .stream()
                                .allMatch(operand -> isIndependent(operand, variable));
                    }
                }
            }
            return result;
        }

        private boolean isAtViolationLocation(J.Binary binary) {
            return binary.getMarkers()
                    .findFirst(UnnecessaryNullCheckWithInstanceOfMarker.class).isPresent();
        }

        private String getCheckedVariable(J.Binary nullCheck) {
            Expression variable = nullCheck.getLeft();
            if (variable instanceof J.Literal) {
                variable = nullCheck.getRight().unwrap();
            }
            return ((J.Identifier) variable).getSimpleName();
        }

        private boolean isVariable(Expression expression, String variable) {
            return expression.unwrap() instanceof final J.Identifier identifier
                    && identifier.getSimpleName().equals(variable);
        }

        /**
         * Checks that it makes no difference whether the expression is evaluated when
         * the variable is null: it does not use the variable, and it has no calls or
         * other operations that could have side effects or fail.
         *
         * @param expression the expression between the null check and the instanceof
         * @param variable the name of the variable
         * @return true if the expression is independent of the variable
         */
        private boolean isIndependent(Expression expression, String variable) {
            final Expression operand = expression.unwrap();
            final boolean result;
            if (operand instanceof final J.Binary binary) {
                result = isIndependent(binary.getLeft(), variable)
                        && isIndependent(binary.getRight(), variable);
            }
            else if (operand instanceof final J.InstanceOf instanceOf) {
                result = isIndependent(instanceOf.getExpression(), variable);
            }
            else if (operand instanceof final J.Unary unary) {
                result = unary.getOperator() == J.Unary.Type.Not
                        && isIndependent(unary.getExpression(), variable);
            }
            else if (operand instanceof J.Identifier) {
                result = !isVariable(operand, variable);
            }
            else {
                result = operand instanceof J.Literal;
            }
            return result;
        }

    }

}
