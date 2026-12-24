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

public class InputConstants {

    private final int limit = 1;
    private final String text = "a";
    private final int computed = Math.abs(1);
    private final int assigned;

    InputConstants() {
        assigned = 2; // violation 'Reference to instance variable 'assigned' needs "this.".'
    }

    int constants(int value) {
        final byte narrowed = limit; // violation 'Reference to instance variable 'limit' needs "this.".'
        final String copy = text; // violation 'Reference to instance variable 'text' needs "this.".'
        switch (value) {
            case limit: // violation 'Reference to instance variable 'limit' needs "this.".'
                return narrowed;
            default:
                return copy.length();
        }
    }

    void localWithSameName() {
        final byte narrowed = limit; // violation 'Reference to instance variable 'limit' needs "this.".'
        final int limit = Math.abs(narrowed);
    }

    int notConstants() {
        // violation below 'Reference to instance variable 'computed' needs "this.".'
        final int first = computed;
        return assigned + first; // violation 'Reference to instance variable 'assigned' needs "this.".'
    }
}
