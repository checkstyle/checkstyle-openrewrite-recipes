/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.SimplifyBooleanReturnCheck"/>
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.UnnecessaryParenthesesCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.simplifybooleanreturn.withunnecessaryparentheses;

public class OutputWithUnnecessaryParentheses {

    public boolean plain(boolean first) {
        return first;
    }

    public boolean negatedOr(boolean first, boolean second) {
        return !(first || second);
    }

    public boolean negatedAnd(boolean first, boolean second) {
        return !(first && second);
    }

    public boolean negatedEquality(int first, int second) {
        return !(first == second);
    }

    public boolean negatedInstanceOf(Object value) {
        return !(value instanceof String);
    }

    public boolean notNegated(boolean first, boolean second) {
        return first || second;
    }

}
