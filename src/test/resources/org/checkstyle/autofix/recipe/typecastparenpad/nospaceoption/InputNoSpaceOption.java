/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.whitespace.TypecastParenPadCheck">
      <property name="option" value="nospace"/>
    </module>
  </module>
</module>
*/
package org.checkstyle.autofix.recipe.typecastparenpad.nospaceoption;

public class InputNoSpaceOption {
    public void test(double total) {
        // 2 violations 3 lines below:
        // ''(' is followed by whitespace.'
        // '')' is preceded with whitespace.'
        int both = ( int ) total;
        // violation below ''(' is followed by whitespace.'
        int left = ( int) total;
        // violation below '')' is preceded with whitespace.'
        int right = (int ) total;
        // 2 violations 3 lines below:
        // ''(' is followed by whitespace.'
        // '')' is preceded with whitespace.'
        Runnable task = ( Runnable & java.io.Serializable ) () -> { };
    }
}
