/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.imports.AvoidStaticImportCheck">
      <property name="excludes" value="java.lang.Math.PI, java.util.Collections.*"/>
    </module>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.avoidstaticimport.unaffectedonly;

import static java.lang.Math.PI;
import static java.util.Collections.*;

import java.util.List;

public class OutputUnaffectedOnly {

    void test() {
        final double pi = PI;
        final List<String> list = emptyList();
        System.out.println(pi + list.size());
    }

}
