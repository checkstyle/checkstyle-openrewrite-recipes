/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.ArrayTypeStyleCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.arraytypestyle.simple;

public class OutputSimple {
    int[] field;

    int[] initialised = {1, 2, 3};

    int[] alreadyCorrect;

    public static void main(String[] args) {
        String[] local = new String[2];
    }

    void parameter(int[] values) {
    }
}
