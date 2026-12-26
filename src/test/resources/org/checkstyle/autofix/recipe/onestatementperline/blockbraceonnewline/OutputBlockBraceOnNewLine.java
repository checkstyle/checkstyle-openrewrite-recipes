/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.OneStatementPerLineCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.onestatementperline.blockbraceonnewline;

public class OutputBlockBraceOnNewLine {

    void test(boolean condition) {
        if (condition)
        {
            /* Preserve this comment. */ int first = 1;
            int second = 2;
        }
    }
}
