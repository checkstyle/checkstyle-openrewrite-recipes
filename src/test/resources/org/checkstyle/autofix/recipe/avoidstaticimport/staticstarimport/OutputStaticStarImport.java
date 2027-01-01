/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.imports.AvoidStaticImportCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.avoidstaticimport.staticstarimport;

import java.util.Collections;
import java.util.List;

public class OutputStaticStarImport {

    void compute() {
        final double pi = Math.PI;
        final double euler = java.lang.Math.E;
        final double absVal = Math.abs(-3.0);
        final List<String> empty = Collections.emptyList();
        System.out.println(pi + euler + absVal + empty.size());
    }

}
