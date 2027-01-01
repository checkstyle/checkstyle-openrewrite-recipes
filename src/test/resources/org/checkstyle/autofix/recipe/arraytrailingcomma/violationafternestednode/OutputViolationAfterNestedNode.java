/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.ArrayTrailingCommaCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.arraytrailingcomma.violationafternestednode;

public class OutputViolationAfterNestedNode {

    int[] values = {
        1,
        2,
    };

    int[] sameLine = {
        1,
        values[0] + 1,
    };

    int[] noSpace = {
        1,
        values[0]+1,
    };

    int[] nestedCall = {
        1,
        sum(1, 2) + 3,
    };

    int[] previousLine = {
        1,
        sum(1,
            2)
            + 3,
    };

    int sum(int first, int second) {
        return first + second;
    }
}
