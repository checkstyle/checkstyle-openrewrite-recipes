/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.UnusedLocalVariableCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.unusedlocalvariable.orphanednonstatement;

public class InputOrphanedNonStatement {
    private int width;

    public void unaryMinus(int size) {
        int a; // violation 'Unused named local variable'
        a = -size;
    }

    public void fieldAccess() {
        int b; // violation 'Unused named local variable'
        b = this.width;
    }

    public void ternary(boolean flag) {
        int c; // violation 'Unused named local variable'
        c = flag ? 1 : 2;
    }

    public void lambda() {
        Runnable d; // violation 'Unused named local variable'
        d = () -> { };
    }

    public void parenthesized(int size) {
        int e; // violation 'Unused named local variable'
        e = (-size);
    }

    public void increment(int size) {
        int f; // violation 'Unused named local variable'
        f = size++;
    }
}
