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

public class OutputSpaceOptionComments {
    public void test(double total) {
        int before = ( /* first */ int ) total;
        int after = ( int /* last */ ) total;
    }
}
