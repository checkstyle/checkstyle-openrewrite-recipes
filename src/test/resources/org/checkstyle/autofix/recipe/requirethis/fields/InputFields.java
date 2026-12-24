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

public class InputFields {

    private static int counter;

    private int count;
    private int[] values = {1, 2};
    private String name = "a";
    private final StringBuilder builder = new StringBuilder();

    InputFields(int start) {
        count = start; // violation 'Reference to instance variable 'count' needs "this.".'
        this.name = "b";
    }

    int operators() {
        count++; // violation 'Reference to instance variable 'count' needs "this.".'
        count += 2; // violation 'Reference to instance variable 'count' needs "this.".'
        int result = -count; // violation 'Reference to instance variable 'count' needs "this.".'
        result += count + 1; // violation 'Reference to instance variable 'count' needs "this.".'
        // violation below 'Reference to instance variable 'count' needs "this.".'
        result += (int) count;
        counter = 5;
        // violation below 'Reference to instance variable 'count' needs "this.".'
        return result * (count - 1);
    }

    int nested() {
        if (name.isEmpty()) { // violation 'Reference to instance variable 'name' needs "this.".'
            values[0] = 1; // violation 'Reference to instance variable 'values' needs "this.".'
        }
        // violation below 'Reference to instance variable 'values' needs "this.".'
        for (int value : values) {
            // violation below 'Reference to instance variable 'count' needs "this.".'
            Math.abs(count + value);
        }
        final int copy = count; // violation 'Reference to instance variable 'count' needs "this.".'
        final int length = values.length; // violation 'Reference to instance variable 'values' needs "this.".'
        return /* keep */ name // violation 'Reference to instance variable 'name' needs "this.".'
                .length();
    }

    void lambdas() {
        // violation below 'Reference to instance variable 'count' needs "this.".'
        final IntSupplier supplier = () -> count;
        // violation below 'Reference to instance variable 'builder' needs "this.".'
        final Supplier<String> text = builder::toString;
    }

    record Point(int x) {
        int doubled() {
            return x * 2; // violation 'Reference to instance variable 'x' needs "this.".'
        }
    }
}
