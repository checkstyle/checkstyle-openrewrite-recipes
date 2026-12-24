/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.UnnecessarySemicolonInEnumerationCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.unnecessarysemicoloninenumeration.withmembers;

public class OutputWithMembers {

    enum Needed {
        A, B;

        void method() {
        }
    }

    enum Duplicate {
        A, B;

        void method() {
        }
    }

    enum AfterMember {
        A;

        void method() {
        };
    }

    enum AfterField {
        A;

        private int field;;
    }

    enum NoConstants {
        ;
        static final int VALUE = 1;
    }

    enum Outer {
        A;

        enum Inner {
            B
        }
    }

    class NotEnum {
        enum Nested {
            A
        }
        ;
        ;
    }

}
