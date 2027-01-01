/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.imports.AvoidStaticImportCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.avoidstaticimport.allremoved;

import static java.lang.Math.PI; // violation 'Using a static member import should be avoided - java.lang.Math.PI.'

public class InputAllRemoved {

    double value() {
        return PI;
    }

}
