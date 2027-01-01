/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.javadoc.JavadocLeadingAsteriskAlignCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.javadocleadingasteriskalign.nonjavadoccomment;

public class OutputNonJavadocComment {

    /* Plain block comment
      * is not a Javadoc and stays untouched
     */
    /**
     * First line
     * Misaligned line
     */
    // trailing plain comment
    public void method() {
    }
}
