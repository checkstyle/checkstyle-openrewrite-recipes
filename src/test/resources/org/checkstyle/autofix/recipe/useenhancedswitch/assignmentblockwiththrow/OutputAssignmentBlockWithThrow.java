/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.UseEnhancedSwitchCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.useenhancedswitch.assignmentblockwiththrow;

public class OutputAssignmentBlockWithThrow {

    void throwInDefaultCase(int x) {
        int result = switch (x) {
            case 1 -> 1;
            default -> {
                System.out.println("unexpected value: " + x);
                throw new IllegalArgumentException("x must be 1");
            }
        };
        System.out.println(result);
    }

    void mixedAssignmentAndThrowCases(int x) {
        int result = switch (x) {
            case 1 -> {
                System.out.println("computing result");
                yield 10;
            }
            case 2 -> {
                System.out.println("unsupported value: " + x);
                throw new IllegalStateException("x must not be 2");
            }
            default -> 0;
        };
        System.out.println(result);
    }

    void throwOnlyCase(int x) {
        int result = switch (x) {
            case 1 -> throw new IllegalStateException("x must not be 1");
            default -> 0;
        };
        System.out.println(result);
    }
}
