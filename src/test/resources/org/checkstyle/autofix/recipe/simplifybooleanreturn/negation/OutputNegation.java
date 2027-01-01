/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.SimplifyBooleanReturnCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.simplifybooleanreturn.negation;

public class OutputNegation {

    private boolean field;

    public boolean identifier(boolean first) {
        return !first;
    }

    public boolean methodCall(String text) {
        return !text.isEmpty();
    }

    public boolean comparisonIsNotFlippedBecauseOfNaN(double value) {
        return !(value < 1);
    }

    public boolean logicalOperator(boolean first, boolean second) {
        return !(first && second);
    }

    public boolean spacesInsideParentheses(boolean first, boolean second) {
        return !(first && second);
    }

    public boolean instanceOf(Object value) {
        return !(value instanceof String);
    }

    public boolean ternary(boolean first, boolean second, boolean third) {
        return !(first ? second : third);
    }

    public boolean assignment(boolean first) {
        return !(field = first);
    }

    public boolean compoundAssignment(boolean first) {
        return !(field &= first);
    }

    public boolean alreadyParenthesized(boolean first, boolean second) {
        return !(first || second);
    }

}
