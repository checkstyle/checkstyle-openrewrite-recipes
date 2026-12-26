/*xml
<module name="Checker">
  <module name="com.puppycrawl.tools.checkstyle.filters.SuppressionSingleFilter">
    <property name="checks" value="JavadocLeadingAsteriskAlign"/>
    <property name="lines" value="26-27"/>
  </module>
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.javadoc.JavadocLeadingAsteriskAlignCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.javadocleadingasteriskalign.selectivealignment;

public class OutputSelectiveAlignment {

    /**
     * First line
     * Misaligned line
     */
    public void firstMethod() {
    }

    /**
     * First line
      * Misaligned line
     */
    public void secondMethod() {
    }
}
