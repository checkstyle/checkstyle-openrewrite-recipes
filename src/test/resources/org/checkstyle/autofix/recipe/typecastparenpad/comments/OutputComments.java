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

public class OutputComments {
    public void test(double total) {
        int before = (/* first */ int) total;
        int after = (int /* one */ /* two */) total;
    }
}
