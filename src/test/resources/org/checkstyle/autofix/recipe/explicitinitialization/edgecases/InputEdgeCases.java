/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.ExplicitInitializationCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.explicitinitialization.edgecases;

public class InputEdgeCases {
    private int a = 0, b = 1; // violation 'Variable 'a' explicitly initialized to '0''
    private int[] numbers = null; // violation 'Variable 'numbers' explicitly initialized to 'null''
    private int old[] = null; // violation 'Variable 'old' explicitly initialized to 'null''
    private double price = 0.0; // violation 'Variable 'price' explicitly initialized to '0''
    private char letter = '\0'; // violation 'Variable 'letter' explicitly initialized to '\\0''
}
