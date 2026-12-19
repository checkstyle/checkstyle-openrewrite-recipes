/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.imports.CustomImportOrderCheck">
      <property name="customImportOrderRules"
        value="SAME_PACKAGE(5), STANDARD_JAVA_PACKAGE"/>
    </module>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.customimportorder.samepackageprefix;

import java.util.List;
import org.checkstyle.autofix.recipe.customimportorder.samepackage.SamePackageHelper; // violation 'wrong order'

public class InputSamePackagePrefix {

    private List<SamePackageHelper> helpers;

}
