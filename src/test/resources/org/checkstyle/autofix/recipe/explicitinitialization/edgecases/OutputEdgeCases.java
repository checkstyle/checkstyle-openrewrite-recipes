/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.ExplicitInitializationCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.explicitinitialization.edgecases;

public class OutputEdgeCases {
    private int a, b = 1;
    private int[] numbers;
    private int old[];
    private double price;
    private char letter;
}
