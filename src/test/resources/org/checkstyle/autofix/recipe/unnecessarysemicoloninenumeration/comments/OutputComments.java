/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.UnnecessarySemicolonInEnumerationCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.unnecessarysemicoloninenumeration.comments;

public class OutputComments {

    enum AfterConstant {
        A, // first
        B  // second
    }

    enum AfterComma {
        A, // first
        B, // second
    }

    enum SameLine {
        A /* before */ /* after */
    }

    enum SameLineAfterComma {
        A, /* before */ /* after */
    }

    enum BraceOnSameLine {
        A // first
        }

    enum OwnLine {
        A
        // after
    }

    enum BeforeBrace {
        A
    }

    enum BeforeEachSemicolon {
        A /* one */
        /* two */
    }

    enum NoConstants {
        // before
    }

    enum BetweenSemicolons {
        A
        // between
        // after
    }

    enum BeforeMember {
        A;
        /* between */

        // method comment
        void method() {
        }
    }

}
