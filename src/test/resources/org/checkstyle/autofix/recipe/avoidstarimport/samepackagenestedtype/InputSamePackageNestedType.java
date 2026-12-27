/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.imports.AvoidStarImportCheck">
    </module>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.avoidstarimport.samepackagenestedtype;

import org.checkstyle.autofix.recipe.avoidstarimport.samepackagenestedtype.InputShape.*; // violation 'Using the .* form of import should be avoided'

public class InputSamePackageNestedType {
    Circle circle;
}

class InputShape {
    static class Circle {
    }
}
