/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.imports.CustomImportOrderCheck">
      <property name="customImportOrderRules"
        value="STATIC, STANDARD_JAVA_PACKAGE"/>
    </module>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.customimportorder.firstimportcomment;

import static java.util.Collections.emptyList;

// Comment on original first import
import java.util.List;

public class OutputFirstImportComment {

    private List<String> items = emptyList();

}
