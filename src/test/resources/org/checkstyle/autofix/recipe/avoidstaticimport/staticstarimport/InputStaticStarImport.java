/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.imports.AvoidStaticImportCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.avoidstaticimport.staticstarimport;

import static java.lang.Math.*; // violation 'Using a static member import should be avoided - java.lang.Math.*.'
import static java.util.Collections.*; // violation 'Using a static member import should be avoided - java.util.Collections.*.'

import java.util.List;

public class InputStaticStarImport {

    void compute() {
        final double pi = PI;
        final double euler = java.lang.Math.E;
        final double absVal = abs(-3.0);
        final List<String> empty = emptyList();
        System.out.println(pi + euler + absVal + empty.size());
    }

}
