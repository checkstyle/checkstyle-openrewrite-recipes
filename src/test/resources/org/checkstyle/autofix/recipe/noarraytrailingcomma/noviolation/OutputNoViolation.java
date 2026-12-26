/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.NoArrayTrailingCommaCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.noarraytrailingcomma.noviolation;

public class OutputNoViolation {

    int[] numbers = {1, 2, 3};

    int[] empty = {};

    int[] noInitializer = new int[3];

    int[][] nested = {{1, 2}, {}};
}
