/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.imports.AvoidStaticImportCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.avoidstaticimport.staticstarsubclass;

import org.checkstyle.autofix.recipe.avoidstaticimport.nestedsupport.InputNestedSupport;

public class OutputStaticStarSubclass extends InputNestedSupport {

    int readMembers() {
        return InputNestedSupport.BASE_CONST + instanceField + instanceMethod();
    }

}
