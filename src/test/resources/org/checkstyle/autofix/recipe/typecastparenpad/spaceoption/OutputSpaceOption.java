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

public class OutputSpaceOption {
    public void test(double total) {
        int both = ( int ) total;
        int left = ( int ) total;
        int right = ( int ) total;
        int leftWide = ( int ) total;
        int rightWide = ( int ) total;
        int wide = (  int  ) total;
    }
}
