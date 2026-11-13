/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.javadoc.JavadocLeadingAsteriskAlignCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.javadocleadingasteriskalign.stackedjavadoc;

public class InputStackedJavadoc {

    /**
     * First comment
      * Misaligned line
     */
    // violation 3 lines below 'Leading asterisk has incorrect indentation level 2, expected is 1.'
    /**
     * Second comment
      * Misaligned line
     */
    public void method() {
    }
}
