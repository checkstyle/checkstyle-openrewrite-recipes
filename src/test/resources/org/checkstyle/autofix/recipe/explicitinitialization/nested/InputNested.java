/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.ExplicitInitializationCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.explicitinitialization.nested;

public class InputNested {
    private final Runnable task = new Runnable() {
        private int runs = 0; // violation 'Variable 'runs' explicitly initialized to '0''

        @Override
        public void run() {
            runs++;
        }
    };
}
