/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.UpperEllCheck"/>
  </module>
</module>
*/

// non-compiled with javac: Compilable with Java22
package org.checkstyle.autofix.recipe.upperell.unnamedvariable;

import java.util.function.BiFunction;

public class InputUnnamedVariable {
    // violation below 'Should use uppercase 'L'.'
    BiFunction<Long, Long, Long> add = (value, _) -> value + 100l;
}
