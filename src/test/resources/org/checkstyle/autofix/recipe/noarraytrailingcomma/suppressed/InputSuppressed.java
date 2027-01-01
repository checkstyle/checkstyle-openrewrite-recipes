/*xml
<module name="Checker">
  <module name="SuppressWarningsFilter"/>
  <module name="TreeWalker">
    <module name="SuppressWarningsHolder"/>
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.NoArrayTrailingCommaCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.noarraytrailingcomma.suppressed;

public class InputSuppressed {

    @SuppressWarnings("checkstyle:NoArrayTrailingComma")
    int[] suppressed = {1, 2,};

    int[] fixed = {1, 2,}; // violation 'Array should not contain trailing comma.'
}
