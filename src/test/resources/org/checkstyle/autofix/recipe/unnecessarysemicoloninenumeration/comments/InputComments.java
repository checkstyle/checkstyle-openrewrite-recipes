/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.UnnecessarySemicolonInEnumerationCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.unnecessarysemicoloninenumeration.comments;

public class InputComments {

    enum AfterConstant {
        A, // first
        B  // second
        ; // violation 'Unnecessary semicolon'
    }

    enum AfterComma {
        A, // first
        B, // second
        ; // violation 'Unnecessary semicolon'
    }

    enum SameLine {
        // violation below 'Unnecessary semicolon'
        A /* before */; /* after */
    }

    enum SameLineAfterComma {
        // violation below 'Unnecessary semicolon'
        A, /* before */; /* after */
    }

    enum BraceOnSameLine {
        A // first
        // violation below 'Unnecessary semicolon'
        ; }

    enum OwnLine {
        A
        // violation below 'Unnecessary semicolon'
        ; // after
    }

    enum BeforeBrace {
        A
        // violation below 'Unnecessary semicolon'
        ;
    }

    enum BeforeEachSemicolon {
        A /* one */; // violation 'Unnecessary semicolon'
        /* two */; // violation 'Unnecessary semicolon'
    }

    enum NoConstants {
        // before
        ; // violation 'Unnecessary semicolon'
    }

    enum BetweenSemicolons {
        A; // violation 'Unnecessary semicolon'
        // between
        ; // violation 'Unnecessary semicolon'
        // after
    }

    enum BeforeMember {
        A;
        /* between */
        ; // violation 'Unnecessary semicolon'

        // method comment
        void method() {
        }
    }

}
