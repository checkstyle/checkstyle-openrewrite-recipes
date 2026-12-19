/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.imports.AvoidStaticImportCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.avoidstaticimport.enumswitchcase;

import java.lang.Thread.State;
import java.util.Calendar;

public class OutputEnumSwitchCase {

    int classify(State state) {
        return switch (state) {
            case NEW -> 0;
            case RUNNABLE -> 1;
            case BLOCKED -> 2;
            default -> 3;
        };
    }

    State mapMonth(int month) {
        final State fallback = State.WAITING;
        return switch (month) {
            case Calendar.JANUARY -> State.TERMINATED;
            default -> fallback;
        };
    }

}
