/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.SimplifyBooleanExpressionCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.simplifybooleanexpression.basic;

public class OutputBasic {

    public void test(boolean flag) {
        boolean a = flag;
        boolean b = flag;
        boolean c = !flag;
        boolean d = false;
        boolean e = true;
    }

}
