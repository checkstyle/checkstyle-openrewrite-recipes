/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.RequireThisCheck">
      <property name="validateOnlyOverlapping" value="false"/>
    </module>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.requirethis.fields;

import java.util.function.IntSupplier;
import java.util.function.Supplier;

public class OutputFields {

    private static int counter;

    private int count;
    private int[] values = {1, 2};
    private String name = "a";
    private final StringBuilder builder = new StringBuilder();

    OutputFields(int start) {
        this.count = start;
        this.name = "b";
    }

    int operators() {
        this.count++;
        this.count += 2;
        int result = -this.count;
        result += this.count + 1;
        result += (int) this.count;
        counter = 5;
        return result * (this.count - 1);
    }

    int nested() {
        if (this.name.isEmpty()) {
            this.values[0] = 1;
        }
        for (int value : this.values) {
            Math.abs(this.count + value);
        }
        final int copy = this.count;
        final int length = this.values.length;
        return /* keep */ this.name
                .length();
    }

    void lambdas() {
        final IntSupplier supplier = () -> this.count;
        final Supplier<String> text = this.builder::toString;
    }

    record Point(int x) {
        int doubled() {
            return this.x * 2;
        }
    }
}
