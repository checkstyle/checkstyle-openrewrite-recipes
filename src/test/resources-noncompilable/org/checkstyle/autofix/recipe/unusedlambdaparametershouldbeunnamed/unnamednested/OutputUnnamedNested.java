/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.UnusedLambdaParameterShouldBeUnnamedCheck"/>
  </module>
</module>
*/

// non-compiled with javac: Compilable with Java22
package org.checkstyle.autofix.recipe.unusedlambdaparametershouldbeunnamed.unnamednested;

import java.util.function.BiFunction;
import java.util.function.Function;

public class OutputUnnamedNested {

    void m1() {

        BiFunction<String, String, String> function = (_, _) -> {
            Function<String, String> function2 = (_) -> {
                return "a";
            };
            return "a";
        };




        function = (x, y) -> {
            Function<String, String> function2 = (_) -> {
                return x;
            };
            int z = 0;
            return y + z;
        };

        function = (x, _) -> {
            BiFunction<String, String, String> function2 = (_, w) -> {
                return x + w;
            };
            int z = 0;
            return "" + z;
        };

        function = (x, y) -> {
            BiFunction<String, String, String> function2 = (_, _) -> {
                return x + y;
            };
            int z = 0;
            return "" + z;
        };

        function = (x, y) -> {
            BiFunction<String, String, String> function2 = (z, _) -> {
                return x + y + z;
            };
            String w = "a";
            return w;
        };
    }

    void TypedLambdaParameter() {
        BiFunction<String, String, String> function = (String x, String _) -> {
            Function<Integer, String> function2 = (Integer _) -> {
                return "a" + x;
            };
            return "a";
        };

        function = (String _, String y) -> {
            Function<Integer, String> function2 = (Integer z) -> {
                return "a" + z;
            };
            return y;
        };

        function = (String x, String y) -> {
            Function<Integer, String> function2 = (Integer _) -> {
                return "a" + x + y;
            };
            return x;
        };
    }
}
