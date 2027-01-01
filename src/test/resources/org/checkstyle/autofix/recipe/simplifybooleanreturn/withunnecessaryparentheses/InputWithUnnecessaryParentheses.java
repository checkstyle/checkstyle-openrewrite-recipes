/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.SimplifyBooleanReturnCheck"/>
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.UnnecessaryParenthesesCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.simplifybooleanreturn.withunnecessaryparentheses;

public class InputWithUnnecessaryParentheses {

    public boolean plain(boolean first) {
        // violation below 'Conditional logic can be removed.'
        if (first) {
            return true;
        }
        else {
            return false;
        }
    }

    public boolean negatedOr(boolean first, boolean second) {
        // violation 2 lines below 'Conditional logic can be removed.'
        // violation below 'Unnecessary parentheses around expression.'
        if ((first || second)) {
            return false;
        }
        else {
            return true;
        }
    }

    public boolean negatedAnd(boolean first, boolean second) {
        // violation 2 lines below 'Conditional logic can be removed.'
        // violation below 'Unnecessary parentheses around expression.'
        if ((first && second)) {
            return false;
        }
        else {
            return true;
        }
    }

    public boolean negatedEquality(int first, int second) {
        // violation 2 lines below 'Conditional logic can be removed.'
        // violation below 'Unnecessary parentheses around expression.'
        if ((first == second)) {
            return false;
        }
        else {
            return true;
        }
    }

    public boolean negatedInstanceOf(Object value) {
        // violation 2 lines below 'Conditional logic can be removed.'
        // violation below 'Unnecessary parentheses around expression.'
        if ((value instanceof String)) {
            return false;
        }
        else {
            return true;
        }
    }

    public boolean notNegated(boolean first, boolean second) {
        // violation 2 lines below 'Conditional logic can be removed.'
        // violation below 'Unnecessary parentheses around expression.'
        if ((first || second)) {
            return true;
        }
        else {
            return false;
        }
    }

}
