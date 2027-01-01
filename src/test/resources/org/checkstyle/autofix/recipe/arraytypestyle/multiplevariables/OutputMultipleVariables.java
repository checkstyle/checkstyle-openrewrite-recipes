/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.ArrayTypeStyleCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.arraytypestyle.multiplevariables;

public class OutputMultipleVariables {
    int[] first, second;

    int[] alreadyCorrect, alsoCorrect;

    void local() {
        String[] names = {"a"}, others;
    }
}
