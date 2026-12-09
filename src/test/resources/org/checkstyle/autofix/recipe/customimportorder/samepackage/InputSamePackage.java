/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.imports.CustomImportOrderCheck">
      <property name="customImportOrderRules"
        value="STATIC###SAME_PACKAGE(6)###STANDARD_JAVA_PACKAGE###THIRD_PARTY_PACKAGE"/>
    </module>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.customimportorder.samepackage;

import java.util.List;
import org.checkstyle.autofix.recipe.imports.CustomImportOrder; // violation 'should be separated'
import org.checkstyle.autofix.recipe.customimportorder.samepackage.SamePackageHelper; // violation 'wrong order'
import static org.checkstyle.autofix.recipe.customimportorder.samepackage.SamePackageHelper.SAMPLE_CONSTANT; // violation 'wrong order'

public class InputSamePackage {

    private List<SamePackageHelper> helpers;
    private CustomImportOrder recipe;
    private int value = SAMPLE_CONSTANT;

}
