/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.imports.CustomImportOrderCheck">
      <property name="customImportOrderRules"
        value="STATIC, STANDARD_JAVA_PACKAGE"/>
      <property name="sortImportsInGroupAlphabetically" value="true"/>
    </module>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.customimportorder.leadingcomment;

import static java.util.Collections.emptyList;

// Leading comment
import java.lang.reflect.Method;
import java.util.List;

public class OutputLeadingComment {

    private List<Method> methods = emptyList();

}
