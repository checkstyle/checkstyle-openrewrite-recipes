/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.FinalLocalVariableCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.finallocalvariable.dependentinitializer;

public class OutputDependentInitializer {

    public void dependentInitializer() {
        final int a = 1;
        int b = a + 1;
        b = 5;
        System.out.println(a + b);
    }
}
