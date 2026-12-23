/*xml
<module name="Checker">
  <module name="com.puppycrawl.tools.checkstyle.filters.SuppressionXpathSingleFilter">
    <property name="checks" value="UnusedLocalVariable"/>
    <property name="files" value="OutputRecipeEnhancements"/>
  </module>
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.UnusedLocalVariableCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.unusedlocalvariable.recipeenhancements;

import java.util.ArrayList;
import java.util.List;

public class OutputRecipeEnhancements {

    public void redundantAssignment() {
        int a = 1;
        a = 3;
        System.out.println(a);
    }

    public void methodAndNewInitializers() {
        getString();
        new ArrayList<>();
        System.out.println("No use of s or list");
    }

    public void nestedBlockAndTypeCast(boolean flag) {
        Object obj = "test";
        if (flag) {
            obj = (String) getString();
        }
        System.out.println(flag);
    }

    private String getString() {
        return "value";
    }
}
