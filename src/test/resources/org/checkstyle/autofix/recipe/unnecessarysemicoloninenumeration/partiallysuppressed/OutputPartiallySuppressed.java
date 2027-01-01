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

public class OutputPartiallySuppressed {

    enum BeforeMember {
        A;
        ; // suppressed

        void method() {
        }
    }

    enum AfterConstant {
        A
        ; // suppressed
    }

    enum AfterSuppressed {
        A; // suppressed
    }

    enum NoConstants {
        ; // suppressed
    }

}
