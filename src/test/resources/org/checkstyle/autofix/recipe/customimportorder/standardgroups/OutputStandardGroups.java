/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.imports.CustomImportOrderCheck">
      <property name="customImportOrderRules"
        value="STATIC, STANDARD_JAVA_PACKAGE, SPECIAL_IMPORTS, THIRD_PARTY_PACKAGE"/>
      <property name="specialImportsRegExp" value="^org\."/>
      <property name="sortImportsInGroupAlphabetically" value="true"/>
    </module>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.customimportorder.standardgroups;

import static java.io.File.separator;
import static java.util.Collections.emptyList;

import java.io.Writer;
import java.util.Arrays;
import java.util.Map;
import java.util.Map.Entry;
import javax.swing.JButton;

import org.checkstyle.autofix.CheckstyleAutoFix;
import org.junit.jupiter.api.Test;

import com.puppycrawl.tools.checkstyle.api.AbstractCheck;
import com.puppycrawl.tools.checkstyle.checks.imports.ImportOrderCheck;

public class OutputStandardGroups {

    private JButton button;
    private Map<String, Entry<String, Writer>> map;
    private Test test;
    private ImportOrderCheck importOrderCheck;
    private CheckstyleAutoFix autoFix;
    private AbstractCheck abstractCheck;

    String separator() {
        return separator + emptyList().size() + Arrays.asList().size();
    }

}
