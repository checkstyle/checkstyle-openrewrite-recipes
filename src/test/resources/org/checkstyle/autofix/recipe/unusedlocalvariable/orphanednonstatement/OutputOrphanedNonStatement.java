/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.UnusedLocalVariableCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.unusedlocalvariable.orphanednonstatement;

public class OutputOrphanedNonStatement {
    private int width;

    public void unaryMinus(int size) {
    }

    public void fieldAccess() {
    }

    public void ternary(boolean flag) {
    }

    public void lambda() {
    }

    public void parenthesized(int size) {
    }

    public void increment(int size) {
        size++;
    }
}
