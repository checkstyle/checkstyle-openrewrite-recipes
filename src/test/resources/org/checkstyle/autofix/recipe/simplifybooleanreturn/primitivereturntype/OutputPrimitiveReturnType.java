/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.SimplifyBooleanReturnCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.simplifybooleanreturn.primitivereturntype;

import java.util.Map;

public class OutputPrimitiveReturnType {

    public boolean wrapperFromMap(Map<String, Boolean> flags) {
        return flags.get("key");
    }

    public boolean doubleNegatedWrapper(Boolean wrapper) {
        return wrapper;
    }

    public boolean ternary(boolean first, boolean second) {
        return first ? second : true;
    }

}
