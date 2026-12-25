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

public class InputNestedCast {
    public void test(double total) {
        // 2 violations 3 lines below:
        // ''(' is followed by whitespace.'
        // '')' is preceded with whitespace.'
        int outer = ( int ) (long) total;
        // 2 violations 3 lines below:
        // ''(' is followed by whitespace.'
        // '')' is preceded with whitespace.'
        int inner = (int) ( long ) total;
    }
}
