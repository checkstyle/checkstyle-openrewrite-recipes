/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.imports.AvoidStaticImportCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.avoidstaticimport.javadocreferences;

import static java.lang.Math.PI; // violation 'Using a static member import should be avoided - java.lang.Math.PI.'
import static java.lang.Math.abs; // violation 'Using a static member import should be avoided - java.lang.Math.abs.'
// violation below 'Using a static member import should be avoided - org.checkstyle.autofix.recipe.avoidstaticimport.nestedsupport.InputNestedSupport.Inner.VALUE.'
import static org.checkstyle.autofix.recipe.avoidstaticimport.nestedsupport.InputNestedSupport.Inner.VALUE;

/**
 * Uses {@link DocTarget}, {@link Math#abs(double)}, and {@link Math#PI}.
 *
 * @see Math#PI
 * @see DocTarget
 */
public class InputJavadocReferences {

    /**
     * Computes value using {@link #compute(double)} and {@link DocTarget}.
     *
     * @param inputValue input value
     * @return computed sum
     */
    double compute(double inputValue) {
        return abs(inputValue) + PI + VALUE;
    }

    /**
     * Target type linked from Javadoc.
     */
    public static class DocTarget {

    }

}
