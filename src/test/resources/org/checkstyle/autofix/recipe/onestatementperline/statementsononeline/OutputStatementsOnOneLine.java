/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.OneStatementPerLineCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.onestatementperline.statementsononeline;

public class OutputStatementsOnOneLine {

    void declarations() {
        int first = 1;
        int second = 2;
    }

    void commentSuffix() {
        int first = 1;
        int second = 2;
        // The next statement already starts on a new line.
        int third = 3;
    }

    void nestedBlock() {
        if (true) {
            int first = 1;
            int second = 2;
        }
    }

    void loopHeader() {
        for (int index = 0; index < 2; index++) {
            System.out.println(index);
        }
    }
}
