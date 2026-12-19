/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.imports.AvoidStaticImportCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.avoidstaticimport.staticstarsubclass;

import static org.checkstyle.autofix.recipe.avoidstaticimport.nestedsupport.InputNestedSupport.*; // violation 'Using a static member import should be avoided - org.checkstyle.autofix.recipe.avoidstaticimport.nestedsupport.InputNestedSupport.*.'

import org.checkstyle.autofix.recipe.avoidstaticimport.nestedsupport.InputNestedSupport;

public class InputStaticStarSubclass extends InputNestedSupport {

    int readMembers() {
        return BASE_CONST + instanceField + instanceMethod();
    }

}
