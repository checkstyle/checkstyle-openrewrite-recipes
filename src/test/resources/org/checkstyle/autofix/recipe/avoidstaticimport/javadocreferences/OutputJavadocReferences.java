/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.imports.AvoidStaticImportCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.avoidstaticimport.javadocreferences;

import org.checkstyle.autofix.recipe.avoidstaticimport.nestedsupport.InputNestedSupport.Inner;

/**
 * Uses {@link DocTarget}, {@link Math#abs(double)}, and {@link Math#PI}.
 *
 * @see Math#PI
 * @see DocTarget
 */
public class OutputJavadocReferences {

    /**
     * Computes value using {@link #compute(double)} and {@link DocTarget}.
     *
     * @param inputValue input value
     * @return computed sum
     */
    double compute(double inputValue) {
        return Math.abs(inputValue) + Math.PI + Inner.VALUE;
    }

    /**
     * Target type linked from Javadoc.
     */
    public static class DocTarget {

    }

}
