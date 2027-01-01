/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.ArrayTypeStyleCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.arraytypestyle.nested;

public class InputNested {
    Runnable task = () -> {
        int inner[] = {1}; // violation 'Array brackets at illegal position.'
    };
}
