/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.ArrayTypeStyleCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.arraytypestyle.mixeddimensions;

public class InputMixedDimensions {
    // Stays above the first declaration only.
    private int scores[], table[][];
    // 3 violations above:
    //    'Array brackets at illegal position.'
    //    'Array brackets at illegal position.'
    //    'Array brackets at illegal position.'

    int count,values[]; // violation 'Array brackets at illegal position.'

    private int[] alreadyCorrect;

    void local() {
        String name = "a", names[] = {"b"}; // violation 'Array brackets at illegal position.'
        name = names[0];
    }
}
