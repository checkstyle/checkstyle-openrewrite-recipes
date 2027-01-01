/*xml
<module name="Checker">
  <module name="com.puppycrawl.tools.checkstyle.filters.SuppressionXpathSingleFilter">
    <property name="checks" value="UnusedLocalVariable"/>
    <property name="files" value="OutputHiddenSideEffect"/>
  </module>
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.UnusedLocalVariableCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.unusedlocalvariable.hiddensideeffect;

public class InputHiddenSideEffect {
    private int counter;
    private int field;
    private final int[] values = new int[4];

    {
        int inInitializer; // violation 'Unused named local variable'
        inInitializer = next().value;
    }

    public void incrementInsideUnary() {
        int a; // violation 'Unused named local variable'
        a = -counter++;
    }

    public void callInsideTernary(boolean flag) {
        int b; // violation 'Unused named local variable'
        b = flag ? doWork() : 0;
    }

    public void fieldOfCallResult() {
        int c; // violation 'Unused named local variable'
        c = next().value;
    }

    public void callInsideBinary() {
        int d; // violation 'Unused named local variable'
        d = doWork() + 1;
    }

    public void compoundAssignmentInsideBinary() {
        int e; // violation 'Unused named local variable'
        e = (counter += 2) * 3;
    }

    public void declarationWithFieldOfCallResult() {
        int f = next().value; // violation 'Unused named local variable'
    }

    public void declarationWithIncrementInIndex() {
        int g = values[counter++]; // violation 'Unused named local variable'
    }

    public void declarationWithSwitchExpression() {
        int h = switch (counter) { // violation 'Unused named local variable'
            case 0 -> doWork();
            default -> 0;
        };
    }

    public void multiVariableDeclaration() {
        int used = 1, i = doWork() + 1; // violation 'Unused named local variable'
        field = used;
    }

    public void lambdaBodyIsNotRun() {
        Runnable j; // violation 'Unused named local variable'
        j = () -> doWork();
    }

    public void pureExpression() {
        int k; // violation 'Unused named local variable'
        k = counter + 1;
    }

    public void callAsStatement() {
        int m; // violation 'Unused named local variable'
        m = doWork();
    }

    public void otherVariableAssigned() {
        int n; // violation 'Unused named local variable'
        n = 1;
        int other;
        other = next().value;
        field = other;
    }

    public void sameNameRemoved() {
        int reused; // violation 'Unused named local variable'
        reused = 1;
    }

    public void sameNameKept() {
        int reused; // violation 'Unused named local variable'
        reused = next().value;
    }

    private int doWork() {
        counter++;
        return counter;
    }

    private Holder next() {
        counter++;
        return new Holder();
    }

    private static final class Holder {
        private int value;
    }
}
