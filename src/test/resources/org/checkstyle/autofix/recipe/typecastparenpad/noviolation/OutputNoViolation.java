/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.whitespace.TypecastParenPadCheck">
      <property name="option" value="nospace"/>
    </module>
  </module>
</module>
*/
package org.checkstyle.autofix.recipe.typecastparenpad.noviolation;

public class OutputNoViolation {
    public void test(double total) {
        int cast = (int) total;
        int parentheses = ( 1 + 2 );
    }
}
