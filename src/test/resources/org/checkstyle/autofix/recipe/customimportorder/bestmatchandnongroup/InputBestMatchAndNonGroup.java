/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.imports.CustomImportOrderCheck">
      <property name="customImportOrderRules"
        value="STATIC, STANDARD_JAVA_PACKAGE, SPECIAL_IMPORTS, THIRD_PARTY_PACKAGE"/>
      <property name="standardPackageRegExp" value="^java\.|AbstractCheck|Check|jupiter\.api\.Assertions"/>
      <property name="specialImportsRegExp" value="AbstractCheck|ImportOrderCheck|Avoid|junit"/>
      <property name="thirdPartyPackageRegExp" value="^com\.puppycrawl\."/>
      <property name="sortImportsInGroupAlphabetically" value="true"/>
    </module>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.customimportorder.bestmatchandnongroup;

import org.eclipse.jgit.diff.Edit;
import com.puppycrawl.tools.checkstyle.DefaultConfiguration; // violation 'wrong order'
import com.puppycrawl.tools.checkstyle.checks.imports.ImportOrderCheck; // violation 'wrong order'
import com.puppycrawl.tools.checkstyle.checks.imports.AvoidStarImportCheck; // violation 'wrong order'
import com.puppycrawl.tools.checkstyle.api.AbstractCheck; // violation 'wrong order'
import org.junit.jupiter.api.Assertions; // violation 'wrong order'
import java.util.List; // violation 'wrong order'

public class InputBestMatchAndNonGroup {

    private List<String> list;
    private DefaultConfiguration config;
    private ImportOrderCheck importOrder;
    private AvoidStarImportCheck avoidStar;
    private AbstractCheck abstractCheck;
    private Assertions assertions;
    private Edit edit;

}
