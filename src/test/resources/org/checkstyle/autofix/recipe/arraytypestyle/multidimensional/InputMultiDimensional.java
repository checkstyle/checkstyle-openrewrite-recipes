/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.ArrayTypeStyleCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.arraytypestyle.multidimensional;

public class InputMultiDimensional {
    int matrix[][];
    // 2 violations above:
    //    'Array brackets at illegal position.'
    //    'Array brackets at illegal position.'

    int[] mixed[]; // violation 'Array brackets at illegal position.'

    String cube[][][] = new String[1][2][3];
    // 3 violations above:
    //    'Array brackets at illegal position.'
    //    'Array brackets at illegal position.'
    //    'Array brackets at illegal position.'

    int[][] alreadyCorrect;

    void parameter(int grid[][]) {
        // 2 violations above:
        //    'Array brackets at illegal position.'
        //    'Array brackets at illegal position.'
    }
}
