/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.SimplifyBooleanReturnCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.simplifybooleanreturn.primitivereturntype;

import java.util.Map;

public class InputPrimitiveReturnType {

    public boolean wrapperFromMap(Map<String, Boolean> flags) {
        // violation below 'Conditional logic can be removed.'
        if (flags.get("key")) {
            return true;
        }
        else {
            return false;
        }
    }

    public boolean doubleNegatedWrapper(Boolean wrapper) {
        // violation below 'Conditional logic can be removed.'
        if (!wrapper) {
            return false;
        }
        else {
            return true;
        }
    }

    public boolean ternary(boolean first, boolean second) {
        // violation below 'Conditional logic can be removed.'
        if (first ? second : true) {
            return true;
        }
        else {
            return false;
        }
    }

}
