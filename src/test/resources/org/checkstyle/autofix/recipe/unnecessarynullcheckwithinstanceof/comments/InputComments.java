/*xml
<module name="Checker">
  <module name="com.puppycrawl.tools.checkstyle.filters.SuppressionSingleFilter">
    <property name="files" value="Output.*"/>
    <property name="checks" value="UnnecessaryNullCheck"/>
  </module>
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.UnnecessaryNullCheckWithInstanceOfCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.unnecessarynullcheckwithinstanceof.comments;

public class InputComments {

    boolean insideNullCheck(Object obj) {
        return obj /* a */ != /* b */ null && obj instanceof String; // violation 'Unnecessary nullity check'
    }

    boolean aroundOperator(Object obj) {
        return /* a */ obj != null /* b */ && /* c */ obj instanceof String; // violation 'Unnecessary nullity check'
    }

    boolean beforeMiddleOperand(Object obj, boolean flag) {
        return flag && /* a */ obj != null && obj instanceof String; // violation 'Unnecessary nullity check'
    }

    boolean beforeMiddleOperator(Object obj, boolean flag) {
        return flag /* a */ && obj != null && obj instanceof String; // violation 'Unnecessary nullity check'
    }

    boolean afterRemovedNullCheck(Object obj, Object other, boolean flag) {
        return obj != null /* a */ && flag && other != null // violation 'Unnecessary nullity check'
                && obj instanceof String;
    }

    boolean insideParentheses(Object obj) {
        return (/* a */ obj /* b */ != /* c */ null /* d */ ) && obj instanceof String; // violation 'Unnecessary nullity check'
    }

}
