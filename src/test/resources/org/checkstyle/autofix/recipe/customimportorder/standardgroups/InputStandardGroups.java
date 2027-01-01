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

import javax.swing.JButton;
import java.util.Map.Entry; // violation 'Wrong lexicographical order'
import java.util.Map; // violation 'Wrong lexicographical order'
import java.util.Arrays; // violation 'Wrong lexicographical order'
import java.io.Writer; // violation 'Wrong lexicographical order'
import static java.util.Collections.emptyList; // violation 'wrong order'
import org.junit.jupiter.api.Test; // violation 'should be separated'
import com.puppycrawl.tools.checkstyle.checks.imports.ImportOrderCheck; // violation 'should be separated'
import org.checkstyle.autofix.CheckstyleAutoFix; // violation 'wrong order'
import static java.io.File.separator; // violation 'wrong order'
import com.puppycrawl.tools.checkstyle.api.AbstractCheck; // violation 'Wrong lexicographical order'

public class InputStandardGroups {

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
