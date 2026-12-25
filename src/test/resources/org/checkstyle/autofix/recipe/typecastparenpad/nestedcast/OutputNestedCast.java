/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.whitespace.TypecastParenPadCheck">
      <property name="option" value="nospace"/>
    </module>
  </module>
</module>
*/
package org.checkstyle.autofix.recipe.typecastparenpad.nestedcast;

public class OutputNestedCast {
    public void test(double total) {
        int outer = (int) (long) total;
        int inner = (int) (long) total;
    }
}
