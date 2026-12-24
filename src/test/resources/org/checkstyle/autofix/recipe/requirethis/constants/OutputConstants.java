/*xml
<module name="Checker">
  <module name="com.puppycrawl.tools.checkstyle.filters.SuppressionSingleFilter">
    <property name="checks" value="RequireThis"/>
    <property name="files" value="OutputConstants\.java"/>
  </module>
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.RequireThisCheck">
      <property name="validateOnlyOverlapping" value="false"/>
    </module>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.requirethis.constants;

public class OutputConstants {

    private final int limit = 1;
    private final String text = "a";
    private final int computed = Math.abs(1);
    private final int assigned;

    OutputConstants() {
        this.assigned = 2;
    }

    int constants(int value) {
        final byte narrowed = limit;
        final String copy = text;
        switch (value) {
            case limit:
                return narrowed;
            default:
                return copy.length();
        }
    }

    void localWithSameName() {
        final byte narrowed = limit;
        final int limit = Math.abs(narrowed);
    }

    int notConstants() {
        final int first = this.computed;
        return this.assigned + first;
    }
}
