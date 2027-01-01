/*xml
<module name="Checker">
  <module name="com.puppycrawl.tools.checkstyle.filters.SuppressionSingleFilter">
    <property name="checks" value="ExplicitInitialization"/>
    <property name="files" value="OutputSuperclass\.java"/>
  </module>
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.ExplicitInitializationCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.explicitinitialization.superclass;

import java.io.Serializable;

public class InputSuperclass {

    static class Parent {
        private int count = 0; // violation 'Variable 'count' explicitly initialized to '0''

        Parent() {
            init();
        }

        void init() {
            count++;
        }
    }

    static class Child extends Parent {
        private String name = null; // violation 'Variable 'name' explicitly initialized to 'null''

        @Override
        void init() {
            name = "set by init";
        }
    }

    static class Data implements Serializable {
        private int size = 0; // violation 'Variable 'size' explicitly initialized to '0''
    }

    enum Color {
        RED;

        private boolean used = false; // violation 'Variable 'used' explicitly initialized to 'false''
    }

    private final Parent anonymous = new Parent() {
        private int calls = 0; // violation 'Variable 'calls' explicitly initialized to '0''

        @Override
        void init() {
            calls++;
        }
    };
}
