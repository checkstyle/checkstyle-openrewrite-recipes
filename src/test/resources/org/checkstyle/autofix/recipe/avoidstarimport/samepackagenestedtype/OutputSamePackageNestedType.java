/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.imports.AvoidStarImportCheck">
    </module>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.avoidstarimport.samepackagenestedtype;

import org.checkstyle.autofix.recipe.avoidstarimport.samepackagenestedtype.InputShape.Circle;

public class OutputSamePackageNestedType {
    Circle circle;
}

class OutputShape {
    static class Circle {
    }
}
