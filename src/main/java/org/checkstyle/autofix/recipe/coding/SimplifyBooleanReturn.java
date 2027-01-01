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
import java.util.regex.Pattern;

import org.checkstyle.autofix.marker.checks.SimplifyBooleanReturnMarker;
import org.openrewrite.ExecutionContext;
import org.openrewrite.Recipe;
import org.openrewrite.Tree;
import org.openrewrite.TreeVisitor;
import org.openrewrite.java.JavaVisitor;
import org.openrewrite.java.tree.Expression;
import org.openrewrite.java.tree.J;
import org.openrewrite.java.tree.JLeftPadded;
import org.openrewrite.java.tree.JRightPadded;
import org.openrewrite.java.tree.JavaType;
import org.openrewrite.java.tree.Space;
import org.openrewrite.marker.Markers;

/**
 * Fixes Checkstyle SimplifyBooleanReturn violations by returning the condition itself
 * instead of boolean literals. The statement is left unchanged when the fix could change
 * behavior or lose a comment.
 */
public class SimplifyBooleanReturn extends Recipe {

    /** Expressions that bind weaker than the {@code !} operator. */
    private static final List<Class<? extends Expression>> WEAKER_THAN_NOT = List.of(
            J.Binary.class, J.InstanceOf.class, J.Ternary.class,
            J.Assignment.class, J.AssignmentOperation.class);

    private static final Pattern COMMENT_START = Pattern.compile("//|/\\*");

    public SimplifyBooleanReturn() {
    }

    @Override
    public String getDisplayName() {
        return "SimplifyBooleanReturn recipe";
    }

    @Override
    public String getDescription() {
        return "Replaces if-else statements that only return boolean literals "
                + "with a return of the condition.";
    }

    @Override
    public TreeVisitor<?, ExecutionContext> getVisitor() {
        return new SimplifyBooleanReturnVisitor();
    }

    private final class SimplifyBooleanReturnVisitor extends JavaVisitor<ExecutionContext> {

        private SimplifyBooleanReturnVisitor() {
        }

        @Override
        public J visitIf(J.If iff, ExecutionContext executionContext) {
            J result = super.visitIf(iff, executionContext);
            if (isAtViolationLocation(iff) && iff.getElsePart() != null) {
                result = simplify((J.If) result);
            }
            return result;
        }

        private J simplify(J.If iff) {
            final J thenExit = getExit(iff.getThenPart());
            final Object thenValue = getLiteralValue(thenExit);
            final Object elseValue = getLiteralValue(getExit(iff.getElsePart().getBody()));
            final Expression condition = iff.getIfCondition().getTree();

            J result = iff;
            if (Boolean.TRUE.equals(thenValue) && Boolean.FALSE.equals(elseValue)) {
                result = replaceIfSafe(iff, thenExit, condition);
            }
            else if (Boolean.FALSE.equals(thenValue) && Boolean.TRUE.equals(elseValue)) {
                result = replaceIfSafe(iff, thenExit, negate(condition));
            }
            return result;
        }

        private J replaceIfSafe(J.If iff, J exit, Expression value) {
            final J replacement = withValue(exit, value.withPrefix(Space.SINGLE_SPACE))
                    .withPrefix(iff.getPrefix());

            J result = iff;
            // A null wrapper fails in the condition, but could be silently returned.
            if ((isReturnOfPrimitive(exit) || isPrimitive(value.unwrap()))
                    && countComments(replacement) == countComments(iff)) {
                result = replacement;
            }
            return result;
        }

        private boolean isReturnOfPrimitive(J exit) {
            boolean result = false;
            if (exit instanceof J.Return) {
                final Object enclosing = getCursor().dropParentUntil(parent -> {
                    return parent instanceof J.MethodDeclaration || parent instanceof J.Lambda;
                }).getValue();
                result = enclosing instanceof final J.MethodDeclaration method
                        && method.getType() == JavaType.Primitive.Boolean;
            }
            return result;
        }

        private boolean isPrimitive(Expression value) {
            // The type of a ternary or switch can be primitive even if a branch is a wrapper.
            return value.getType() == JavaType.Primitive.Boolean
                    && !(value instanceof J.Ternary)
                    && !(value instanceof J.SwitchExpression);
        }

        private J getExit(J branch) {
            J result = branch;
            if (branch instanceof final J.Block block && !block.getStatements().isEmpty()) {
                result = block.getStatements().get(0);
            }
            return result;
        }

        private Object getLiteralValue(J exit) {
            Expression value = null;
            if (exit instanceof final J.Return returnStatement) {
                value = returnStatement.getExpression();
            }
            else if (exit instanceof final J.Yield yieldStatement) {
                value = yieldStatement.getValue();
            }

            Object result = null;
            if (value instanceof final J.Literal literal) {
                result = literal.getValue();
            }
            return result;
        }

        private J withValue(J exit, Expression value) {
            final J result;
            if (exit instanceof final J.Return returnStatement) {
                result = returnStatement.withExpression(value);
            }
            else {
                result = ((J.Yield) exit).withValue(value);
            }
            return result;
        }

        private Expression negate(Expression condition) {
            final Expression result;
            // The only unary operator with a boolean result is "!".
            if (condition.unwrap() instanceof final J.Unary negation) {
                result = negation.getExpression().unwrap();
            }
            else {
                result = new J.Unary(Tree.randomId(), Space.EMPTY, Markers.EMPTY,
                        JLeftPadded.build(J.Unary.Type.Not), parenthesize(condition.unwrap()),
                        JavaType.Primitive.Boolean);
            }
            return result;
        }

        private Expression parenthesize(Expression condition) {
            final Expression operand = condition.withPrefix(Space.EMPTY);
            Expression result = operand;
            if (WEAKER_THAN_NOT.stream().anyMatch(type -> type.isInstance(operand))) {
                result = new J.Parentheses<>(Tree.randomId(), Space.EMPTY, Markers.EMPTY,
                        JRightPadded.build(operand));
            }
            return result;
        }

        private long countComments(J tree) {
            // A string with "//" in the condition is counted equally before and after the fix.
            return COMMENT_START.matcher(tree.print(getCursor())).results().count();
        }

        private boolean isAtViolationLocation(J.If iff) {
            return iff.getMarkers()
                    .findFirst(SimplifyBooleanReturnMarker.class).isPresent();
        }

    }

}
