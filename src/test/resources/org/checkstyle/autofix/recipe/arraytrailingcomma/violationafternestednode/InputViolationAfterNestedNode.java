/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.ArrayTrailingCommaCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.arraytrailingcomma.violationafternestednode;

public class InputViolationAfterNestedNode {

    int[] values = {
        1,
        2,
    };

    int[] sameLine = {
        1,
        values[0] + 1 // violation 'Array should contain trailing comma.'
    };

    int[] noSpace = {
        1,
        values[0]+1 // violation 'Array should contain trailing comma.'
    };

    int[] nestedCall = {
        1,
        sum(1, 2) + 3 // violation 'Array should contain trailing comma.'
    };

    int[] previousLine = {
        1,
        sum(1,
            2)
            + 3 // violation 'Array should contain trailing comma.'
    };

    int sum(int first, int second) {
        return first + second;
    }
}
