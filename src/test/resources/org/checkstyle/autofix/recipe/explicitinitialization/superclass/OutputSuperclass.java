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

public class OutputSuperclass {

    static class Parent {
        private int count;

        Parent() {
            init();
        }

        void init() {
            count++;
        }
    }

    static class Child extends Parent {
        private String name = null;

        @Override
        void init() {
            name = "set by init";
        }
    }

    static class Data implements Serializable {
        private int size;
    }

    enum Color {
        RED;

        private boolean used;
    }

    private final Parent anonymous = new Parent() {
        private int calls = 0;

        @Override
        void init() {
            calls++;
        }
    };
}
