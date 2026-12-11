/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.imports.CustomImportOrderCheck">
      <property name="customImportOrderRules"
        value="SAME_PACKAGE(8), STANDARD_JAVA_PACKAGE, THIRD_PARTY_PACKAGE"/>
    </module>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.customimportorder.samepackageoverflow;

import org.checkstyle.autofix.recipe.customimportorder.samepackage.SamePackageHelper;
import java.util.List; // violation 'wrong order'

public class InputSamePackageOverflow {

    private List<SamePackageHelper> helpers;

}
