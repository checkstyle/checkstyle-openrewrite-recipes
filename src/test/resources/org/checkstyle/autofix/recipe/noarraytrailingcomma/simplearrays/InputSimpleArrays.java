/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.NoArrayTrailingCommaCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.noarraytrailingcomma.simplearrays;

public class InputSimpleArrays {

    int[] multiLine = new int[] {
        1,
        2,
        3, // violation 'Array should not contain trailing comma.'
    };

    int[] singleLine = {1, 2, 3,}; // violation 'Array should not contain trailing comma.'

    int[] spaceAfterComma = {1, 2, 3, }; // violation 'Array should not contain trailing comma.'

    int[] spaceBeforeComma = {1, 2, 3 ,}; // violation 'Array should not contain trailing comma.'

    int[] oneElement = new int[] {1,}; // violation 'Array should not contain trailing comma.'

    int[] sum = {1, 2 + 3,}; // violation 'Array should not contain trailing comma.'

    int[] call = {max(1, 2), max(3, 4),}; // violation 'Array should not contain trailing comma.'

    int[] empty = {};

    int[] noInitializer = new int[3];

    static int max(int first, int second) {
        return Math.max(first, second);
    }
}
