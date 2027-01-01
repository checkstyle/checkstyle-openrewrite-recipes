/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.SimplifyBooleanReturnCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.simplifybooleanreturn.negation;

public class InputNegation {

    private boolean field;

    public boolean identifier(boolean first) {
        // violation below 'Conditional logic can be removed.'
        if (first) {
            return false;
        }
        else {
            return true;
        }
    }

    public boolean methodCall(String text) {
        // violation below 'Conditional logic can be removed.'
        if (text.isEmpty()) {
            return false;
        }
        else {
            return true;
        }
    }

    public boolean comparisonIsNotFlippedBecauseOfNaN(double value) {
        // violation below 'Conditional logic can be removed.'
        if (value < 1) {
            return false;
        }
        else {
            return true;
        }
    }

    public boolean logicalOperator(boolean first, boolean second) {
        // violation below 'Conditional logic can be removed.'
        if (first && second) {
            return false;
        }
        else {
            return true;
        }
    }

    public boolean spacesInsideParentheses(boolean first, boolean second) {
        // violation below 'Conditional logic can be removed.'
        if ( first && second ) {
            return false;
        }
        else {
            return true;
        }
    }

    public boolean instanceOf(Object value) {
        // violation below 'Conditional logic can be removed.'
        if (value instanceof String) {
            return false;
        }
        else {
            return true;
        }
    }

    public boolean ternary(boolean first, boolean second, boolean third) {
        // violation below 'Conditional logic can be removed.'
        if (first ? second : third) {
            return false;
        }
        else {
            return true;
        }
    }

    public boolean assignment(boolean first) {
        // violation below 'Conditional logic can be removed.'
        if (field = first) {
            return false;
        }
        else {
            return true;
        }
    }

    public boolean compoundAssignment(boolean first) {
        // violation below 'Conditional logic can be removed.'
        if (field &= first) {
            return false;
        }
        else {
            return true;
        }
    }

    public boolean alreadyParenthesized(boolean first, boolean second) {
        // violation below 'Conditional logic can be removed.'
        if ((first || second)) {
            return false;
        }
        else {
            return true;
        }
    }

}
