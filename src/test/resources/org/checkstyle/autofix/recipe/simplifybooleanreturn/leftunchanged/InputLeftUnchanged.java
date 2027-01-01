/*xml
<module name="Checker">
  <module name="com.puppycrawl.tools.checkstyle.filters.SuppressionSingleFilter">
    <property name="checks" value="SimplifyBooleanReturn"/>
    <property name="files" value="OutputLeftUnchanged\.java"/>
  </module>
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.SimplifyBooleanReturnCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.simplifybooleanreturn.leftunchanged;

public class InputLeftUnchanged {

    private int counter;

    public boolean bothTrue() {
        // violation below 'Conditional logic can be removed.'
        if (counter++ > 1) {
            return true;
        }
        else {
            return true;
        }
    }

    public boolean bothFalse() {
        // violation below 'Conditional logic can be removed.'
        if (counter++ > 1) {
            return false;
        }
        else {
            return false;
        }
    }

    public boolean commentInBranch(int age) {
        // violation below 'Conditional logic can be removed.'
        if (age >= 18) {
            // adults are allowed
            return true;
        }
        else {
            return false;
        }
    }

    public boolean commentAfterCondition(int age) {
        // violation below 'Conditional logic can be removed.'
        if (age >= 18 /* adult */) {
            return true;
        }
        else {
            return false;
        }
    }

    public boolean commentBeforeElse(int age) {
        // violation below 'Conditional logic can be removed.'
        if (age >= 18) {
            return true;
        }
        // children are not allowed
        else {
            return false;
        }
    }

    public boolean loopInsteadOfBlock(int age) {
        // violation below 'Conditional logic can be removed.'
        if (age >= 18)
            do return true; while (age > 0);
        else
            return false;
    }

}
