/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.UnusedLambdaParameterShouldBeUnnamedCheck"/>
  </module>
</module>
*/

// non-compiled with javac: Compilable with Java22
package org.checkstyle.autofix.recipe.unusedlambdaparametershouldbeunnamed.unnamedmultipleparameters;

import java.util.function.BiFunction;

public class InputUnnamedMultipleParameters {

    String x, y;

    void testUnused() {

        BiFunction<String, String, String> function = (x, y) -> {
            // 2 violations above:
            //                  'Unused lambda parameter 'x' should be unnamed'
            //                  'Unused lambda parameter 'y' should be unnamed'
            return "x" + "y";
        };

        // violation below 'Unused lambda parameter 'y' should be unnamed'
        function = (x, y) -> x + "y";

        // violation below 'Unused lambda parameter 'x' should be unnamed'
        function = (x, y) -> {
            return this.x + y;
        };

        function = (x, y) -> this.x + this.y;
        // 2 violations above:
        //                  'Unused lambda parameter 'x' should be unnamed'
        //                  'Unused lambda parameter 'y' should be unnamed'

        // violation below 'Unused lambda parameter 'X' should be unnamed'
        function = (X, Y) -> {
            X x = new X();
            return x.s() + Y;
        };


        function = (x, y) -> {
            // 2 violations above:
            //                  'Unused lambda parameter 'x' should be unnamed'
            //                  'Unused lambda parameter 'y' should be unnamed'
            return x("x") + y("y");
        };

        // violation below 'Unused lambda parameter 'X' should be unnamed'
        function = (X, Y) -> {
            Object a = new X();
            return a.toString() + Y.toString();
        };

        function = (X, Y) -> {
            x = X;
            return x + Y.toString();
        };

    }

    void testAllUsed() {
        BiFunction<String, String, String> function = (x, y) -> {
            return x + y;
        };

        function = (x, y) -> x + y;

        function = (x, y) -> {
            return this.x + y + x + this.y;
        };
    }

    void testWithUnnamed() {
        // violation below 'Unused lambda parameter 'x' should be unnamed'
        BiFunction<String, String, String> function = (x, _) -> "x" + "y";
    }

    class X {
        String s() {
            return "x";
        }
    }

    String x(String x) {
        return x;
    }

    String y(String y) {
        return y;
    }
}
