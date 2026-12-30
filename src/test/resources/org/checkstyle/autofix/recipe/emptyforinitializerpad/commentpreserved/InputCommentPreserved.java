/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.whitespace.EmptyForInitializerPadCheck">
      <property name="option" value="nospace"/>
    </module>
  </module>
</module>
*/
package org.checkstyle.autofix.recipe.emptyforinitializerpad.commentpreserved;

public class InputCommentPreserved {
    public void test() {
        for ( /* keep */ ; true; ) { // violation "';' is preceded with whitespace."
        }
    }
}
