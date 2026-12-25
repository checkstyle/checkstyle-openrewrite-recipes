/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.whitespace.TypecastParenPadCheck">
      <property name="option" value=" SPACE "/>
    </module>
  </module>
</module>
*/
package org.checkstyle.autofix.recipe.typecastparenpad.spaceoptioncomments;

public class InputSpaceOptionComments {
    public void test(double total) {
        // violation below ''(' is not followed by whitespace.'
        int before = (/* first */ int ) total;
        // violation below '')' is not preceded with whitespace.'
        int after = ( int /* last */) total;
    }
}
