/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.whitespace.TypecastParenPadCheck">
      <property name="option" value="nospace"/>
    </module>
  </module>
</module>
*/
package org.checkstyle.autofix.recipe.typecastparenpad.comments;

public class InputComments {
    public void test(double total) {
        // violation below ''(' is followed by whitespace.'
        int before = ( /* first */ int) total;
        // violation below '')' is preceded with whitespace.'
        int after = (int /* one */ /* two */ ) total;
    }
}
