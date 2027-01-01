/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.imports.AvoidStarImportCheck">
    </module>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.avoidstarimport.nestedtypestarimport;

import java.util.Map.Entry;

public class OutputNestedTypeStarImport {
    String key(Entry<String, String> entry) {
        return entry.getKey();
    }
}
