/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.imports.CustomImportOrderCheck">
      <property name="customImportOrderRules"
        value="SPECIAL_IMPORTS, STANDARD_JAVA_PACKAGE"/>
      <property name="specialImportsRegExp" value="^org\.junit\."/>
      <property name="standardPackageRegExp" value="^java\."/>
      <property name="sortImportsInGroupAlphabetically" value="true"/>
    </module>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.customimportorder.killmutation;

import java.util.List;
import javax.swing.JButton; // violation 'should be separated'
import com.puppycrawl.tools.checkstyle.api.AbstractCheck; // violation 'Wrong lexicographical order'
import static java.io.File.separator; // violation 'wrong order'
import org.junit.jupiter.api.Test; // violation 'wrong order'

public class InputKillMutation {

    private List<JButton> buttons;
    private AbstractCheck abstractCheck;
    private Test test;
    private String sep = separator;

}
