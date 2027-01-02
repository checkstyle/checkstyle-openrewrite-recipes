/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.UnnecessaryNullCheckWithInstanceOfCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.unnecessarynullcheckwithinstanceof.removednullcheck;

public class OutputRemovedNullCheck {

    boolean simple(Object obj) {
        return obj instanceof String;
    }

    boolean nullOnTheLeft(Object obj) {
        return obj instanceof String;
    }

    boolean nullCheckAfterInstanceof(Object obj) {
        return obj instanceof String;
    }

    boolean parentheses(Object obj) {
        return (obj instanceof String);
    }

    boolean parenthesesAroundVariable(Object obj) {
        return (obj) instanceof String;
    }

    void condition(Object obj) {
        if (obj instanceof String text) {
            System.out.println(text);
        }
    }

    void multiline(Object obj) {
        if (obj instanceof String
                && !obj.toString().isEmpty()) {
            System.out.println(obj);
        }
    }

    boolean firstOperands(Object obj, boolean flag) {
        return obj instanceof String && flag;
    }

    boolean middleOperand(Object obj, boolean flag) {
        return flag && obj instanceof String;
    }

    boolean nestedChain(Object obj, boolean flag) {
        return flag && (obj instanceof String);
    }

    boolean independentOperands(Object obj, Object other, boolean flag, int count) {
        return !flag && (count > 0 || other instanceof Integer)
                && obj instanceof String;
    }

    boolean twoVariables(Object first, Object second) {
        return first instanceof String && second instanceof String;
    }

    boolean insideOr(Object obj, boolean flag) {
        return obj instanceof String && (flag || obj.hashCode() > 0);
    }

    boolean nullCheckInParentheses(Object obj, boolean flag) {
        return (flag) && obj instanceof String;
    }

    boolean independentGroup(Object obj, boolean flag, int count) {
        return !(flag || count > 0) && obj instanceof String;
    }

    boolean severalInstanceofs(Object obj) {
        return obj instanceof String && obj instanceof Comparable;
    }

}
