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

import org.junit.jupiter.api.Test;
import java.util.List; // violation 'Wrong lexicographical order'

public class InputMultiRegexMatch {

    private List<Test> tests;

}
