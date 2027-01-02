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

public class InputSimpleLambdaParameter {

    void test() {
        // violation below 'Unused lambda parameter 'y' should be unnamed'
        BiFunction<Integer, Integer, Integer> f1 = (x, y) -> x;
        // violation below 'Unused lambda parameter 'x' should be unnamed'
        Function<Integer, Integer> f2 = x -> 1;
        // violation below 'Unused lambda parameter 'x' should be unnamed'
        Function<Integer, Integer> f3 = (x) -> 1;
        // violation below 'Unused lambda parameter 's' should be unnamed'
        Function<String, Integer> f4 = (String s) -> 1;
        // violation below 'Unused lambda parameter 's' should be unnamed'
        Function<String, Integer> f5 = (final var s) -> 1;
        // violation below 'Unused lambda parameter 'b' should be unnamed'
        Function<Integer, Function<Integer, Integer>> f6 = a -> b -> a;
    }
}
