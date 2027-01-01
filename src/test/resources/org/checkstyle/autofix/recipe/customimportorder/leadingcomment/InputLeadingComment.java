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

import java.util.List;
// Leading comment
import java.lang.reflect.Method; // violation 'Wrong lexicographical order'
import static java.util.Collections.emptyList; // violation 'wrong order'

public class InputLeadingComment {

    private List<Method> methods = emptyList();

}
