/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.ArrayTypeStyleCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.arraytypestyle.mixeddimensions;

public class OutputMixedDimensions {
    // Stays above the first declaration only.
    private int[] scores;
    private int[][] table;

    int count;
    int[] values;

    private int[] alreadyCorrect;

    void local() {
        String name = "a";
        String[] names = {"b"};
        name = names[0];
    }
}
