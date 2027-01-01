/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.whitespace.TypecastParenPadCheck">
      <property name="option" value="nospace"/>
    </module>
  </module>
</module>
*/
package org.checkstyle.autofix.recipe.typecastparenpad.nospaceoption;

public class OutputNoSpaceOption {
    public void test(double total) {
        int both = (int) total;
        int left = (int) total;
        int right = (int) total;
        Runnable task = (Runnable & java.io.Serializable) () -> { };
    }
}
