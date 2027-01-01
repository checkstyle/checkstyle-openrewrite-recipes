/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.ExplicitInitializationCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.explicitinitialization.primitives;

public class InputPrimitives {
    private int count = 0; // violation 'Variable 'count' explicitly initialized to '0''
    private boolean ready = false; // violation 'Variable 'ready' explicitly initialized to 'false''
    private String name = null; // violation 'Variable 'name' explicitly initialized to 'null''
    private int start = 1;
    private final int limit = 0;

    void run() {
        int local = 0;
    }
}
