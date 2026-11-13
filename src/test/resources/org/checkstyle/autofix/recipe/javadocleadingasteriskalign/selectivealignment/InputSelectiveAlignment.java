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

public class InputSelectiveAlignment {

    // violation 3 lines below 'Leading asterisk has incorrect indentation level 2, expected is 1.'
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
