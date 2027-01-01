/*xml
<module name="Checker">
  <module name="com.puppycrawl.tools.checkstyle.filters.SuppressionSingleFilter">
    <property name="checks" value="SimplifyBooleanReturn"/>
    <property name="files" value="OutputNullableCondition\.java"/>
  </module>
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.SimplifyBooleanReturnCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.simplifybooleanreturn.nullablecondition;

import java.util.List;
import java.util.Map;
import java.util.function.Function;

public class InputNullableCondition {

    public Boolean nullableWrapper(Boolean wrapper) {
        // violation below 'Conditional logic can be removed.'
        if (wrapper) {
            return true;
        }
        else {
            return false;
        }
    }

    public Boolean nullableGeneric(Map<String, Boolean> flags) {
        // violation below 'Conditional logic can be removed.'
        if (flags.get("key")) {
            return true;
        }
        else {
            return false;
        }
    }

    public Boolean nullableWrapperAfterDoubleNegation(Boolean wrapper) {
        // violation below 'Conditional logic can be removed.'
        if (!wrapper) {
            return false;
        }
        else {
            return true;
        }
    }

    public <T extends Boolean> Boolean typeVariable(T wrapper) {
        // violation below 'Conditional logic can be removed.'
        if (wrapper)
            return true;
        else
            return false;
    }

    public Boolean wildcard(List<? extends Boolean> flags) {
        // violation below 'Conditional logic can be removed.'
        if (flags.get(0))
            return true;
        else
            return false;
    }

    public Boolean genericTernary(boolean flag, Boolean wrapper) {
        // violation below 'Conditional logic can be removed.'
        if ((flag ? identity(wrapper) : true))
            return true;
        else
            return false;
    }

    public Boolean switchExpression(int kind, Boolean wrapper) {
        // violation below 'Conditional logic can be removed.'
        if (switch (kind) { case 1 -> wrapper; default -> true; })
            return true;
        else
            return false;
    }

    public boolean lambdaInPrimitiveMethod(Map<String, Boolean> flags) {
        final Function<String, Boolean> lookup = key -> {
            // violation below 'Conditional logic can be removed.'
            if (flags.get(key))
                return true;
            else
                return false;
        };
        return lookup.apply("key") == null;
    }

    public boolean yieldInPrimitiveMethod(int kind, Boolean wrapper) {
        final Boolean result = switch (kind) {
            case 1 -> {
                // violation below 'Conditional logic can be removed.'
                if (wrapper)
                    yield true;
                else
                    yield false;
            }
            default -> true;
        };
        return result == null;
    }

    private static <T> T identity(T value) {
        return value;
    }

}
