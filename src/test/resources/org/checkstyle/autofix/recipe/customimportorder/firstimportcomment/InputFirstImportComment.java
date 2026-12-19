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

// Comment on original first import
import java.util.List;
import static java.util.Collections.emptyList; // violation 'wrong order'

public class InputFirstImportComment {

    private List<String> items = emptyList();

}
