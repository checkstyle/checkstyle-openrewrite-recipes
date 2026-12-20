/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.MissingSwitchDefaultCheck"/>
  </module>
</module>
*/
package org.checkstyle.autofix.recipe.missingswitchdefault.blockreturn;

public class OutputBlockReturn {
    int endsWithReturn(int value) {
        switch (value) {
            case 1: {
                return 1;
            }
            default:
                break;
        }
        return 0;
    }

    void endsWithMethodCall(int value) {
        switch (value) {
            case 1: {
                doSomething();
                break;
            }
            default:
                break;
        }
    }

    void emptyBlock(int value) {
        switch (value) {
            case 1: {
                break;
            }
            default:
                break;
        }
    }

    void doSomething() {
    }
}
