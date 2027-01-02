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

public class OutputUnnamedMultipleParameters {

    String x, y;

    void testUnused() {

        BiFunction<String, String, String> function = (_, _) -> {
            return "x" + "y";
        };

        function = (x, _) -> x + "y";

        function = (_, y) -> {
            return this.x + y;
        };

        function = (_, _) -> this.x + this.y;
        function = (_, Y) -> {
            X x = new X();
            return x.s() + Y;
        };


        function = (_, _) -> {
            return x("x") + y("y");
        };

        function = (_, Y) -> {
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
        BiFunction<String, String, String> function = (_, _) -> "x" + "y";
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
