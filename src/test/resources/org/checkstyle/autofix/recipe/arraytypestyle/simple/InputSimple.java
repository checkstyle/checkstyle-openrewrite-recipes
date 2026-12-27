/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.ArrayTypeStyleCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.arraytypestyle.simple;

public class InputSimple {
    int field[]; // violation 'Array brackets at illegal position.'

    int initialised[] = {1, 2, 3}; // violation 'Array brackets at illegal position.'

    int[] alreadyCorrect;

    // violation below 'Array brackets at illegal position.'
    public static void main(String args[]) {
        // violation below 'Array brackets at illegal position.'
        String local[] = new String[2];
    }

    // violation below 'Array brackets at illegal position.'
    void parameter(int values[]) {
    }
}
