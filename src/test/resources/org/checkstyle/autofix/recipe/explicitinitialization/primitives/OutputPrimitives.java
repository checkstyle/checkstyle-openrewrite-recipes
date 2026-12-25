/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.ExplicitInitializationCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.explicitinitialization.primitives;

public class OutputPrimitives {
    private int count;
    private boolean ready;
    private String name;
    private int start = 1;
    private final int limit = 0;

    void run() {
        int local = 0;
    }
}
