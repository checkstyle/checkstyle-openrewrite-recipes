/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.imports.CustomImportOrderCheck">
      <property name="customImportOrderRules"
        value="STANDARD_JAVA_PACKAGE, SPECIAL_IMPORTS"/>
      <property name="standardPackageRegExp" value="a|util\.List"/>
      <property name="specialImportsRegExp" value="java"/>
      <property name="sortImportsInGroupAlphabetically" value="true"/>
    </module>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.customimportorder.multiregexmatch;

import java.util.List;
import org.junit.jupiter.api.Test;

public class OutputMultiRegexMatch {

    private List<Test> tests;

}
