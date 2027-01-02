/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.FinalLocalVariableCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.finallocalvariable.dependentinitializer;

public class InputDependentInitializer {

    public void dependentInitializer() {
        int a = 1, b = a + 1;     // violation "should be declared final"
        b = 5;
        System.out.println(a + b);
    }
}
