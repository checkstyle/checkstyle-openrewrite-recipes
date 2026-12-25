/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.whitespace.TypecastParenPadCheck">
      <property name="option" value="space"/>
    </module>
  </module>
</module>
*/
package org.checkstyle.autofix.recipe.typecastparenpad.spaceoption;

public class InputSpaceOption {
    public void test(double total) {
        // 2 violations 3 lines below:
        // ''(' is not followed by whitespace.'
        // '')' is not preceded with whitespace.'
        int both = (int) total;
        // violation below ''(' is not followed by whitespace.'
        int left = (int ) total;
        // violation below '')' is not preceded with whitespace.'
        int right = ( int) total;
        // violation below ''(' is not followed by whitespace.'
        int leftWide = (int  ) total;
        // violation below '')' is not preceded with whitespace.'
        int rightWide = (  int) total;
        int wide = (  int  ) total;
    }
}
