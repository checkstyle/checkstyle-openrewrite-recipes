/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.javadoc.JavadocLeadingAsteriskAlignCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.javadocleadingasteriskalign.stackedjavadoc;

public class OutputStackedJavadoc {

    /**
     * First comment
      * Misaligned line
     */
    /**
     * Second comment
     * Misaligned line
     */
    public void method() {
    }
}
