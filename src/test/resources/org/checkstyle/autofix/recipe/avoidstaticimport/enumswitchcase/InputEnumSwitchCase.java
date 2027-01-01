/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.imports.AvoidStaticImportCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.avoidstaticimport.enumswitchcase;

import static java.lang.Thread.State.*; // violation 'Using a static member import should be avoided - java.lang.Thread.State.*.'
import static java.util.Calendar.JANUARY; // violation 'Using a static member import should be avoided - java.util.Calendar.JANUARY.'

import java.lang.Thread.State;

public class InputEnumSwitchCase {

    int classify(State state) {
        return switch (state) {
            case NEW -> 0;
            case RUNNABLE -> 1;
            case BLOCKED -> 2;
            default -> 3;
        };
    }

    State mapMonth(int month) {
        final State fallback = WAITING;
        return switch (month) {
            case JANUARY -> TERMINATED;
            default -> fallback;
        };
    }

}
