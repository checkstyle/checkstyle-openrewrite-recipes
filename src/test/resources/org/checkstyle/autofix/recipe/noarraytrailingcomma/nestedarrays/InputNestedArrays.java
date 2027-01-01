/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.NoArrayTrailingCommaCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.noarraytrailingcomma.nestedarrays;

public class InputNestedArrays {

    int[][] outer = {{1, 2}, {5, 6},}; // violation 'Array should not contain trailing comma.'

    int[][] inner = {{1, 2,}, {5, 6}}; // violation 'Array should not contain trailing comma.'

    int[][] lastInner = {{1, 2}, {5, 6,}}; // violation 'Array should not contain trailing comma.'

    int[][] both = {
        {1, 2},
        {5, 6,},
        // 2 violations above:
        //    'Array should not contain trailing comma.'
        //    'Array should not contain trailing comma.'
    };

    Runnable[] lambda = {
        () -> {
            int[] local = {7,}; // violation 'Array should not contain trailing comma.'
        }, // violation 'Array should not contain trailing comma.'
    };
}
