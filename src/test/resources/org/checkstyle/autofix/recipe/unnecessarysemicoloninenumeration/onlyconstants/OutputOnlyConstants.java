/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.UnnecessarySemicolonInEnumerationCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.unnecessarysemicoloninenumeration.onlyconstants;

public class OutputOnlyConstants {

    enum Plain {
        A, B
    }

    enum Comma {
        A, B,
    }

    enum SemicolonOnNextLine {
        A,
        B
    }

    enum SemicolonAfterCommaOnNextLine {
        A,
        B,
    }

    enum ConstantWithBody {
        A {
            @Override
            public String toString() {
                return "a";
            }
        }
    }

    enum ConstantWithNestedTypes {
        A {
            class Inner {
            }

            enum InnerEnum {
                B
            }
        }
    }

    enum SeveralSemicolons {
        A
    }

    enum NoConstants {
    }

    enum SeveralSemicolonsNoConstants {
    }

    enum Correct {
        A, B
    }

    enum Empty {
    }

}
