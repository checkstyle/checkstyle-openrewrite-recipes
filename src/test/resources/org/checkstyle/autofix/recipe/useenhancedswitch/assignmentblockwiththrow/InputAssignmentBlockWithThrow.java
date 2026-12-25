/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.UseEnhancedSwitchCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.useenhancedswitch.assignmentblockwiththrow;

public class InputAssignmentBlockWithThrow {

    void throwInDefaultCase(int x) {
        int result;
        // violation below 'Switch can be replaced with enhanced switch'
        switch (x) {
            case 1:
                result = 1;
                break;
            default:
                System.out.println("unexpected value: " + x);
                throw new IllegalArgumentException("x must be 1");
        }
        System.out.println(result);
    }

    void mixedAssignmentAndThrowCases(int x) {
        int result;
        // violation below 'Switch can be replaced with enhanced switch'
        switch (x) {
            case 1:
                System.out.println("computing result");
                result = 10;
                break;
            case 2:
                System.out.println("unsupported value: " + x);
                throw new IllegalStateException("x must not be 2");
            default:
                result = 0;
                break;
        }
        System.out.println(result);
    }

    void throwOnlyCase(int x) {
        int result;
        // violation below 'Switch can be replaced with enhanced switch'
        switch (x) {
            case 1:
                throw new IllegalStateException("x must not be 1");
            default:
                result = 0;
                break;
        }
        System.out.println(result);
    }
}
