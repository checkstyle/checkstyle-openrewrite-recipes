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

public class InputMethods {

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
        next(1); // violation 'Method call to 'next' needs "this.".'
        this.next(2);
        final int total = 3 + next(4); // violation 'Method call to 'next' needs "this.".'
        // violation below 'Method call to 'same' needs "this.".'
        final String text = /* keep */ same("a").trim();
        if (next(5) > total) { // violation 'Method call to 'next' needs "this.".'
            return hashCode();
        }
        // 2 violations 3 lines below:
        //  'Method call to 'next' needs "this.".'
        //  'Reference to instance variable 'size' needs "this.".'
        return next(size);
    }

    interface Shape {
        int sides();

        default int doubled() {
            return sides() * 2; // violation 'Method call to 'sides' needs "this.".'
        }
    }
}
