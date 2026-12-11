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

import org.junit.jupiter.api.Test;

import static java.io.File.separator;
import java.util.List;

import com.puppycrawl.tools.checkstyle.api.AbstractCheck;
import javax.swing.JButton;

public class OutputKillMutation {

    private List<JButton> buttons;
    private AbstractCheck abstractCheck;
    private Test test;
    private String sep = separator;

}
