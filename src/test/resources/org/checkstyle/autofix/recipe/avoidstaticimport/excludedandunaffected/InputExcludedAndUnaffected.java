/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.imports.AvoidStaticImportCheck">
      <property name="excludes" value="java.lang.Math.PI, java.util.Collections.*"/>
    </module>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.avoidstaticimport.excludedandunaffected;

import static java.lang.Math.*; // violation 'Using a static member import should be avoided - java.lang.Math.*.'
import static java.lang.Math.PI;
import static java.util.Collections.*;

import java.util.List;

public class InputExcludedAndUnaffected {

    void test() {
        final double pi = PI;
        final double absVal = abs(-1.0);
        final List<String> list = emptyList();
        System.out.println(pi + absVal + list.size());
    }

}
