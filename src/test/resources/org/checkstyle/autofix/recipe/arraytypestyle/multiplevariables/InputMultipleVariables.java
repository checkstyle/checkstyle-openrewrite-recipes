/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.ArrayTypeStyleCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.arraytypestyle.multiplevariables;

public class InputMultipleVariables {
    int first[], second[];
    // 2 violations above:
    //    'Array brackets at illegal position.'
    //    'Array brackets at illegal position.'

    int[] alreadyCorrect, alsoCorrect;

    void local() {
        String names[] = {"a"}, others[];
        // 2 violations above:
        //    'Array brackets at illegal position.'
        //    'Array brackets at illegal position.'
    }
}
