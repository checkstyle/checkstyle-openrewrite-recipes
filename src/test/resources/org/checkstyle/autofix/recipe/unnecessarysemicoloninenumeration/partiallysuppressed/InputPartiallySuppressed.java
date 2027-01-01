/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.filters.SuppressWithNearbyCommentFilter">
      <property name="commentFormat" value="suppressed"/>
      <property name="checkFormat" value="UnnecessarySemicolonInEnumeration"/>
    </module>
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.UnnecessarySemicolonInEnumerationCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.unnecessarysemicoloninenumeration.partiallysuppressed;

public class InputPartiallySuppressed {

    enum BeforeMember {
        A;
        ; // suppressed
        ; // violation 'Unnecessary semicolon'

        void method() {
        }
    }

    enum AfterConstant {
        A; // violation 'Unnecessary semicolon'
        ; // suppressed
    }

    enum AfterSuppressed {
        A; // suppressed
        ; // violation 'Unnecessary semicolon'
    }

    enum NoConstants {
        ; // violation 'Unnecessary semicolon'
        ; // suppressed
    }

}
