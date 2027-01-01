/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.SimplifyBooleanReturnCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.simplifybooleanreturn.yieldstatement;

public class InputYieldStatement {

    private final boolean field = switch (hashCode()) {
        case 1 -> {
            // violation below 'Conditional logic can be removed.'
            if (toString().isEmpty())
                yield true;
            else
                yield false;
        }
        default -> false;
    };

    public boolean yieldStatement(int kind, boolean first, boolean second) {
        return switch (kind) {
            case 1 -> {
                // violation below 'Conditional logic can be removed.'
                if (first) {
                    yield true;
                }
                else {
                    yield false;
                }
            }
            case 2 -> {
                // violation below 'Conditional logic can be removed.'
                if (first || second)
                    yield false;
                else
                    yield true;
            }
            default -> false;
        };
    }

}
