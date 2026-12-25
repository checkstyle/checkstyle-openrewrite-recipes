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

public class OutputMultiLine {
    public void test(double total) {
        int comment = (int // keep
                ) total;
        int newLine = (
                int) total;
    }
}
