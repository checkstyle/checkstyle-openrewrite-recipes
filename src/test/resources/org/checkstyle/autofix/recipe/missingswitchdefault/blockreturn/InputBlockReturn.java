/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.MissingSwitchDefaultCheck"/>
  </module>
</module>
*/
package org.checkstyle.autofix.recipe.missingswitchdefault.blockreturn;

public class InputBlockReturn {
    int endsWithReturn(int value) {
        switch (value) { // violation 'switch without "default" clause.'
            case 1: {
                return 1;
            }
        }
        return 0;
    }

    void endsWithMethodCall(int value) {
        switch (value) { // violation 'switch without "default" clause.'
            case 1: {
                doSomething();
            }
        }
    }

    void emptyBlock(int value) {
        switch (value) { // violation 'switch without "default" clause.'
            case 1: {
            }
        }
    }

    void doSomething() {
    }
}
