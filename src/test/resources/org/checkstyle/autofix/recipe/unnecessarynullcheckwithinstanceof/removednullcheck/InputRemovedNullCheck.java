/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.UnnecessaryNullCheckWithInstanceOfCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.unnecessarynullcheckwithinstanceof.removednullcheck;

public class InputRemovedNullCheck {

    boolean simple(Object obj) {
        return obj != null && obj instanceof String; // violation 'Unnecessary nullity check'
    }

    boolean nullOnTheLeft(Object obj) {
        return null != obj && obj instanceof String; // violation 'Unnecessary nullity check'
    }

    boolean nullCheckAfterInstanceof(Object obj) {
        return obj instanceof String && obj != null; // violation 'Unnecessary nullity check'
    }

    boolean parentheses(Object obj) {
        return (obj != null) && (obj instanceof String); // violation 'Unnecessary nullity check'
    }

    boolean parenthesesAroundVariable(Object obj) {
        return null != (obj) && (obj) instanceof String; // violation 'Unnecessary nullity check'
    }

    void condition(Object obj) {
        if (obj != null && obj instanceof String text) { // violation 'Unnecessary nullity check'
            System.out.println(text);
        }
    }

    void multiline(Object obj) {
        // violation below 'Unnecessary nullity check'
        if (obj != null
                && obj instanceof String
                && !obj.toString().isEmpty()) {
            System.out.println(obj);
        }
    }

    boolean firstOperands(Object obj, boolean flag) {
        return obj != null && obj instanceof String && flag; // violation 'Unnecessary nullity check'
    }

    boolean middleOperand(Object obj, boolean flag) {
        return flag && obj != null && obj instanceof String; // violation 'Unnecessary nullity check'
    }

    boolean nestedChain(Object obj, boolean flag) {
        return flag && (obj != null && obj instanceof String); // violation 'Unnecessary nullity check'
    }

    boolean independentOperands(Object obj, Object other, boolean flag, int count) {
        return obj != null && !flag && (count > 0 || other instanceof Integer) // violation 'Unnecessary nullity check'
                && obj instanceof String;
    }

    boolean twoVariables(Object first, Object second) {
        // violation below 'Unnecessary nullity check'
        return first != null
                && second != null && first instanceof String && second instanceof String; // violation 'Unnecessary nullity check'
    }

    boolean insideOr(Object obj, boolean flag) {
        return obj != null && obj instanceof String && (flag || obj.hashCode() > 0); // violation 'Unnecessary nullity check'
    }

    boolean nullCheckInParentheses(Object obj, boolean flag) {
        return (obj != null && flag) && obj instanceof String; // violation 'Unnecessary nullity check'
    }

    boolean independentGroup(Object obj, boolean flag, int count) {
        return obj != null && !(flag || count > 0) && obj instanceof String; // violation 'Unnecessary nullity check'
    }

    boolean severalInstanceofs(Object obj) {
        return obj != null && obj instanceof String && obj instanceof Comparable; // violation 'Unnecessary nullity check'
    }

}
