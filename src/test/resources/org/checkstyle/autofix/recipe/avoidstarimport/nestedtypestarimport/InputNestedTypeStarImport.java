/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.imports.AvoidStarImportCheck">
    </module>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.avoidstarimport.nestedtypestarimport;

import java.util.Map.*; // violation 'Using the .* form of import should be avoided'

public class InputNestedTypeStarImport {
    String key(Entry<String, String> entry) {
        return entry.getKey();
    }
}
