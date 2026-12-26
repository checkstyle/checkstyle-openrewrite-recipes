/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.ExplicitInitializationCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.explicitinitialization.nested;

public class OutputNested {
    private final Runnable task = new Runnable() {
        private int runs;

        @Override
        public void run() {
            runs++;
        }
    };
}
