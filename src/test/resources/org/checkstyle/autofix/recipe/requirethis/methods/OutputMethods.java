/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.RequireThisCheck">
      <property name="validateOnlyOverlapping" value="false"/>
    </module>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.requirethis.methods;

public class OutputMethods {

    private int size;

    static int helper() {
        return 1;
    }

    int next(int value) {
        return value + helper();
    }

    private <T> T same(T value) {
        return value;
    }

    int calls() {
        this.next(1);
        this.next(2);
        final int total = 3 + this.next(4);
        final String text = /* keep */ this.same("a").trim();
        if (this.next(5) > total) {
            return hashCode();
        }
        return this.next(this.size);
    }

    interface Shape {
        int sides();

        default int doubled() {
            return this.sides() * 2;
        }
    }
}
