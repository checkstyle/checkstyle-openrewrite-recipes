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

public class OutputHiddenSideEffect {
    private int counter;
    private int field;
    private final int[] values = new int[4];

    {
        int inInitializer;
        inInitializer = next().value;
    }

    public void incrementInsideUnary() {
        int a;
        a = -counter++;
    }

    public void callInsideTernary(boolean flag) {
        int b;
        b = flag ? doWork() : 0;
    }

    public void fieldOfCallResult() {
        int c;
        c = next().value;
    }

    public void callInsideBinary() {
        int d;
        d = doWork() + 1;
    }

    public void compoundAssignmentInsideBinary() {
        int e;
        e = (counter += 2) * 3;
    }

    public void declarationWithFieldOfCallResult() {
        int f = next().value;
    }

    public void declarationWithIncrementInIndex() {
        int g = values[counter++];
    }

    public void declarationWithSwitchExpression() {
        int h = switch (counter) {
            case 0 -> doWork();
            default -> 0;
        };
    }

    public void multiVariableDeclaration() {
        int used = 1, i = doWork() + 1;
        field = used;
    }

    public void lambdaBodyIsNotRun() {
    }

    public void pureExpression() {
    }

    public void callAsStatement() {
        doWork();
    }

    public void otherVariableAssigned() {
        int other;
        other = next().value;
        field = other;
    }

    public void sameNameRemoved() {
    }

    public void sameNameKept() {
        int reused;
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
