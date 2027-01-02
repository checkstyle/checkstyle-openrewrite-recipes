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

package org.checkstyle.autofix.recipe.unnecessarynullcheckwithinstanceof.requirednullcheck;

public class OutputRequiredNullCheck {

    private Object field;

    boolean instanceofInsideOr(Object obj, boolean flag) {
        return obj != null && (flag || obj instanceof String);
    }

    boolean unboxing(Boolean value) {
        return value != null && value && value instanceof Boolean;
    }

    boolean negatedUnboxing(Boolean value) {
        return value != null && !value && value instanceof Boolean;
    }

    boolean unboxingInComparison(Integer value) {
        return value != null && 0 < value && value instanceof Integer;
    }

    boolean unboxingInInstanceof(Object obj) {
        return obj != null && ((Object) obj) instanceof Integer && obj instanceof Number;
    }

    boolean variableAsArgument(Object obj) {
        return obj != null && check(obj) && obj instanceof String;
    }

    boolean methodThatUsesField() {
        return field != null && isLong() && field instanceof String;
    }

    boolean sideEffect(Object obj, int count) {
        int index = count;
        return obj != null && index++ > 0 && obj instanceof String;
    }

    boolean nullCheckAfterCall() {
        return field instanceof String && isLong() && field != null;
    }

    boolean noViolation(Object obj, Object other) {
        return obj != null && other instanceof String;
    }

    private boolean isLong() {
        return field.toString().length() > 1;
    }

    private static boolean check(Object obj) {
        return obj.hashCode() > 0;
    }

}
