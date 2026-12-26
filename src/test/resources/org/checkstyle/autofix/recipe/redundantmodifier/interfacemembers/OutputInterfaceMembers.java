/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.modifier.RedundantModifierCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.redundantmodifier.interfacemembers;

public interface OutputInterfaceMembers {

    int SIDES = 4;

    int CORNERS = 4;

    void draw();

    int size();

    <T> T convert(T value);

    default int count() {
        return size();
    }

    void resize(int width, int height);

    class Nested {
        private final int value = 1;

        public Nested() {
        }
    }

    enum Color {
        RED,
    }

    interface Inner {
    }

    @interface Marker {
        String value();
    }
}
