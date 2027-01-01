/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.imports.CustomImportOrderCheck">
      <property name="customImportOrderRules"
        value="STATIC, STANDARD_JAVA_PACKAGE, THIRD_PARTY_PACKAGE"/>
      <property name="separateLineBetweenGroups" value="false"/>
      <property name="sortImportsInGroupAlphabetically" value="false"/>
    </module>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.customimportorder.separatelinefalse;

import java.util.List;

import java.io.File; // violation 'Extra separation in import group'
import static java.util.Collections.emptyList; // violation 'wrong order'
import org.junit.jupiter.api.Test;

public class InputSeparateLineFalse {

    private List<File> files;
    private Test test;

    int count() {
        return emptyList().size();
    }

}
