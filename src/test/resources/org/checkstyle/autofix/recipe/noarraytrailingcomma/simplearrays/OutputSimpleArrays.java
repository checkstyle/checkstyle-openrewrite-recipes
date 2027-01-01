/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.NoArrayTrailingCommaCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.noarraytrailingcomma.simplearrays;

public class OutputSimpleArrays {

    int[] multiLine = new int[] {
        1,
        2,
        3
    };

    int[] singleLine = {1, 2, 3};

    int[] spaceAfterComma = {1, 2, 3 };

    int[] spaceBeforeComma = {1, 2, 3};

    int[] oneElement = new int[] {1};

    int[] sum = {1, 2 + 3};

    int[] call = {max(1, 2), max(3, 4)};

    int[] empty = {};

    int[] noInitializer = new int[3];

    static int max(int first, int second) {
        return Math.max(first, second);
    }
}
