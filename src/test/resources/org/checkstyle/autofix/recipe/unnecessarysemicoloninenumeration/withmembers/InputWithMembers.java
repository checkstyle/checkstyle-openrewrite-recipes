/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.UnnecessarySemicolonInEnumerationCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.unnecessarysemicoloninenumeration.withmembers;

public class InputWithMembers {

    enum Needed {
        A, B;

        void method() {
        }
    }

    enum Duplicate {
        A, B;
        ; // violation 'Unnecessary semicolon'
        ; // violation 'Unnecessary semicolon'

        void method() {
        }
    }

    enum AfterMember {
        A;

        void method() {
        };
        ; // violation 'Unnecessary semicolon'
    }

    enum AfterField {
        A;

        private int field;;
    }

    enum NoConstants {
        ;
        ; // violation 'Unnecessary semicolon'
        static final int VALUE = 1;
    }

    enum Outer {
        A;

        enum Inner {
            B; // violation 'Unnecessary semicolon'
        }
    }

    class NotEnum {
        enum Nested {
            A; // violation 'Unnecessary semicolon'
        }
        ;
        ;
    }

}
