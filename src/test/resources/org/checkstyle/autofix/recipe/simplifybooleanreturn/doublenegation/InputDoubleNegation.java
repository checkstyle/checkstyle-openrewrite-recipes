/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.SimplifyBooleanReturnCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.simplifybooleanreturn.doublenegation;

public class InputDoubleNegation {

    public boolean doubleNegation(boolean first) {
        // violation below 'Conditional logic can be removed.'
        if (!first) {
            return false;
        }
        else {
            return true;
        }
    }

    public boolean doubleNegationWithParentheses(boolean first, boolean second) {
        // violation below 'Conditional logic can be removed.'
        if ((!(first && second))) {
            return false;
        }
        else {
            return true;
        }
    }

    public boolean negationIsKept(boolean first) {
        // violation below 'Conditional logic can be removed.'
        if (!first) {
            return true;
        }
        else {
            return false;
        }
    }

    public Boolean negatedWrapper(Boolean wrapper) {
        // violation below 'Conditional logic can be removed.'
        if (wrapper) {
            return false;
        }
        else {
            return true;
        }
    }

}
