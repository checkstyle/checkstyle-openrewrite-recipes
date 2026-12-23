/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.NoArrayTrailingCommaCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.noarraytrailingcomma.nestedarrays;

public class OutputNestedArrays {

    int[][] outer = {{1, 2}, {5, 6}};

    int[][] inner = {{1, 2}, {5, 6}};

    int[][] lastInner = {{1, 2}, {5, 6}};

    int[][] both = {
        {1, 2},
        {5, 6}
    };

    Runnable[] lambda = {
        () -> {
            int[] local = {7};
        }
    };
}
