/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.UnusedLambdaParameterShouldBeUnnamedCheck"/>
  </module>
</module>
*/

// non-compiled with javac: Compilable with Java22
package org.checkstyle.autofix.recipe.unusedlambdaparametershouldbeunnamed.simplelambdaparameter;

import java.util.function.BiFunction;
import java.util.function.Function;

public class OutputSimpleLambdaParameter {

    void test() {
        BiFunction<Integer, Integer, Integer> f1 = (x, _) -> x;
        Function<Integer, Integer> f2 = _ -> 1;
        Function<Integer, Integer> f3 = (_) -> 1;
        Function<String, Integer> f4 = (String _) -> 1;
        Function<String, Integer> f5 = (final var _) -> 1;
        Function<Integer, Function<Integer, Integer>> f6 = a -> _ -> a;
    }
}
