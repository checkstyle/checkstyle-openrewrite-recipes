/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.imports.AvoidStaticImportCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.avoidstaticimport.explicitstaticimport;

import java.io.File;
import java.util.Collections;
import java.util.List;

public class OutputExplicitStaticImport {

    private final int instanceField = 10;

    int helper() {
        return 1;
    }

    void execute() {
        final double pi = Math.PI;
        final double qualifiedPi = java.lang.Math.PI;
        final double absVal = Math.abs(-5.0);
        final double cosVal = java.lang.Math.cos(0.0);
        final double absQualified = java.lang.Math.abs(-2.0);
        final List<String> list = Collections.emptyList();
        final int sepLen = File.separator.length();
        final String sepQualified = File.separator;
        final int localVar = instanceField + helper();
        System.out.println(pi + qualifiedPi + absVal + cosVal + absQualified
                + list.size() + sepLen + sepQualified.length() + localVar);
    }

}
