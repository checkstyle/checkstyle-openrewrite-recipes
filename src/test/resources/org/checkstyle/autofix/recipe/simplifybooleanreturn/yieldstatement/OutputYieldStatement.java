/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.SimplifyBooleanReturnCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.simplifybooleanreturn.yieldstatement;

public class OutputYieldStatement {

    private final boolean field = switch (hashCode()) {
        case 1 -> {
            yield toString().isEmpty();
        }
        default -> false;
    };

    public boolean yieldStatement(int kind, boolean first, boolean second) {
        return switch (kind) {
            case 1 -> {
                yield first;
            }
            case 2 -> {
                yield !(first || second);
            }
            default -> false;
        };
    }

}
