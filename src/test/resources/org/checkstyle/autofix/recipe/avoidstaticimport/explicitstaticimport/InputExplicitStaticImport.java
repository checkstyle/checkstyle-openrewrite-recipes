/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.imports.AvoidStaticImportCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.avoidstaticimport.explicitstaticimport;

import static java.io.File.separator; // violation 'Using a static member import should be avoided - java.io.File.separator.'
import static java.lang.Math.PI; // violation 'Using a static member import should be avoided - java.lang.Math.PI.'
import static java.lang.Math.abs; // violation 'Using a static member import should be avoided - java.lang.Math.abs.'
import static java.util.Arrays.asList; // violation 'Using a static member import should be avoided - java.util.Arrays.asList.'
import static java.util.Collections.emptyList; // violation 'Using a static member import should be avoided - java.util.Collections.emptyList.'

import java.util.List;

public class InputExplicitStaticImport {

    private final int instanceField = 10;

    int helper() {
        return 1;
    }

    void execute() {
        final double pi = PI;
        final double qualifiedPi = java.lang.Math.PI;
        final double absVal = abs(-5.0);
        final double cosVal = java.lang.Math.cos(0.0);
        final double absQualified = java.lang.Math.abs(-2.0);
        final List<String> list = emptyList();
        final int sepLen = separator.length();
        final String sepQualified = java.io.File.separator;
        final int localVar = instanceField + helper();
        System.out.println(pi + qualifiedPi + absVal + cosVal + absQualified
                + list.size() + sepLen + sepQualified.length() + localVar);
    }

}
