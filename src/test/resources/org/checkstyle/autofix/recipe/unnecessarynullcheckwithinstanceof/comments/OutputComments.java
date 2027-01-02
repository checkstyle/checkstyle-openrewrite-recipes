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

public class OutputComments {

    boolean insideNullCheck(Object obj) {
        return /* a */ /* b */ obj instanceof String;
    }

    boolean aroundOperator(Object obj) {
        return /* a */ /* b */ /* c */ obj instanceof String;
    }

    boolean beforeMiddleOperand(Object obj, boolean flag) {
        return flag && /* a */ obj != null && obj instanceof String;
    }

    boolean beforeMiddleOperator(Object obj, boolean flag) {
        return flag /* a */ && obj != null && obj instanceof String;
    }

    boolean afterRemovedNullCheck(Object obj, Object other, boolean flag) {
        return /* a */ flag && other != null
                && obj instanceof String;
    }

    boolean insideParentheses(Object obj) {
        return /* a */ /* b */ /* c */ /* d */ obj instanceof String;
    }

}
