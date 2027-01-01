/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.UnnecessarySemicolonInEnumerationCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.unnecessarysemicoloninenumeration.onlyconstants;

public class InputOnlyConstants {

    enum Plain {
        A, B; // violation 'Unnecessary semicolon'
    }

    enum Comma {
        A, B,; // violation 'Unnecessary semicolon'
    }

    enum SemicolonOnNextLine {
        A,
        B
        ; // violation 'Unnecessary semicolon'
    }

    enum SemicolonAfterCommaOnNextLine {
        A,
        B,
        ; // violation 'Unnecessary semicolon'
    }

    enum ConstantWithBody {
        A {
            @Override
            public String toString() {
                return "a";
            }
        }; // violation 'Unnecessary semicolon'
    }

    enum ConstantWithNestedTypes {
        A {
            class Inner {
            }

            enum InnerEnum {
                B; // violation 'Unnecessary semicolon'
                ; // violation 'Unnecessary semicolon'
            }
        }; // violation 'Unnecessary semicolon'
    }

    enum SeveralSemicolons {
        A; // violation 'Unnecessary semicolon'
        ; // violation 'Unnecessary semicolon'
        ; // violation 'Unnecessary semicolon'
    }

    enum NoConstants {
        ; // violation 'Unnecessary semicolon'
    }

    enum SeveralSemicolonsNoConstants {
        ; // violation 'Unnecessary semicolon'
        ; // violation 'Unnecessary semicolon'
    }

    enum Correct {
        A, B
    }

    enum Empty {
    }

}
