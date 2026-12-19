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

import org.checkstyle.autofix.recipe.customimportorder.samepackage.SamePackageHelper;

import java.util.List;

public class OutputSamePackagePrefix {

    private List<SamePackageHelper> helpers;

}
