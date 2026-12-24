/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.modifier.RedundantModifierCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.redundantmodifier.interfacemembers;

public interface InputInterfaceMembers {

    public static final int SIDES = 4;
    // 3 violations above:
    //   'Redundant 'public' modifier.'
    //   'Redundant 'static' modifier.'
    //   'Redundant 'final' modifier.'

    int CORNERS = 4;

    public abstract void draw();
    // 2 violations above:
    //   'Redundant 'public' modifier.'
    //   'Redundant 'abstract' modifier.'

    abstract int size(); // violation 'Redundant 'abstract' modifier.'

    public <T> T convert(T value); // violation 'Redundant 'public' modifier.'

    public default int count() { // violation 'Redundant 'public' modifier.'
        return size();
    }

    void resize(final int width, int height); // violation 'Redundant 'final' modifier.'

    public static class Nested {
        // 2 violations above:
        //   'Redundant 'public' modifier.'
        //   'Redundant 'static' modifier.'
        private final int value = 1;

        public Nested() {
        }
    }

    public enum Color { // violation 'Redundant 'public' modifier.'
        RED,
    }

    abstract interface Inner { // violation 'Redundant 'abstract' modifier.'
    }

    @interface Marker {
        public abstract String value();
        // 2 violations above:
        //   'Redundant 'public' modifier.'
        //   'Redundant 'abstract' modifier.'
    }
}
