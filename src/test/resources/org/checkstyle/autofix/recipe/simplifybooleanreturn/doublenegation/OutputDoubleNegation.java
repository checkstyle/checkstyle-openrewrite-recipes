/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.SimplifyBooleanReturnCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.simplifybooleanreturn.doublenegation;

public class OutputDoubleNegation {

    public boolean doubleNegation(boolean first) {
        return first;
    }

    public boolean doubleNegationWithParentheses(boolean first, boolean second) {
        return first && second;
    }

    public boolean negationIsKept(boolean first) {
        return !first;
    }

    public Boolean negatedWrapper(Boolean wrapper) {
        return !wrapper;
    }

}
