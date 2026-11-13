/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.javadoc.JavadocLeadingAsteriskAlignCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.javadocleadingasteriskalign.nonjavadoccomment;

public class InputNonJavadocComment {

    /* Plain block comment
      * is not a Javadoc and stays untouched
     */
    // violation 3 lines below 'Leading asterisk has incorrect indentation level 2, expected is 1.'
    /**
     * First line
      * Misaligned line
     */
    // trailing plain comment
    public void method() {
    }
}
