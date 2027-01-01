/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.SimplifyBooleanExpressionCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.simplifybooleanexpression.basic;

public class InputBasic {

    public void test(boolean flag) {
        boolean a = flag == true;
        boolean b = flag != false;
        boolean c = flag == false;
        boolean d = !true;
        boolean e = !false;
    }

}
