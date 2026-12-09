/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.imports.CustomImportOrderCheck">
      <property name="customImportOrderRules"
        value="STATIC, STANDARD_JAVA_PACKAGE, THIRD_PARTY_PACKAGE"/>
    </module>
    <module name="SuppressionXpathSingleFilter">
      <property name="checks" value="CustomImportOrder"/>
    </module>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.customimportorder.noviolation;

import java.util.List;
import static java.util.Collections.emptyList;

public class OutputNoViolation {

    private List<String> list = emptyList();

}
