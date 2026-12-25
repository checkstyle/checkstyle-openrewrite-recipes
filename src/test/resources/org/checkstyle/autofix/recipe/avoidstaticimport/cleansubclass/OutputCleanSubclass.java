/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.imports.AvoidStaticImportCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.avoidstaticimport.cleansubclass;

import org.checkstyle.autofix.recipe.avoidstaticimport.nestedsupport.InputNestedSupport;

public class OutputCleanSubclass extends InputNestedSupport {

    int readBaseConst() {
        return VALUE + BASE_CONST + LABEL.length();
    }

    private static final int VALUE = 1;

}
