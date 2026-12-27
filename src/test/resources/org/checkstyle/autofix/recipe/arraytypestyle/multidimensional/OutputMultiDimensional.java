/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.ArrayTypeStyleCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.arraytypestyle.multidimensional;

public class OutputMultiDimensional {
    int[][] matrix;

    int[][] mixed;

    String[][][] cube = new String[1][2][3];

    int[][] alreadyCorrect;

    void parameter(int[][] grid) {
    }
}
