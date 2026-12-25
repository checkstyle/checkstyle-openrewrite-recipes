/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.whitespace.TypecastParenPadCheck">
      <property name="option" value="nospace"/>
    </module>
  </module>
</module>
*/
package org.checkstyle.autofix.recipe.typecastparenpad.multiline;

public class InputMultiLine {
    public void test(double total) {
        // violation below ''(' is followed by whitespace.'
        int comment = ( int // keep
                ) total;
        // violation 2 lines below '')' is preceded with whitespace.'
        int newLine = (
                int ) total;
    }
}
