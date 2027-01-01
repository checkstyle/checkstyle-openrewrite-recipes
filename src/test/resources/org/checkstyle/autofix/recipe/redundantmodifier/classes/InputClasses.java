/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.modifier.RedundantModifierCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.redundantmodifier.classes;

import java.io.IOException;
import java.io.StringReader;

public class InputClasses {

    private final int id = 1;

    private final Object field = new Object() {
        public final int hashCode() { // violation 'Redundant 'final' modifier.'
            return 1;
        }
    };

    private final int privateMethod() { // violation 'Redundant 'final' modifier.'
        return id;
    }

    public final int read() throws IOException {
        try (final StringReader reader = new StringReader("a")) { // violation 'Redundant 'final' modifier.'
            return reader.read();
        }
    }

    Object anonymous() {
        return new Object() {
            public final String toString() { // violation 'Redundant 'final' modifier.'
                return "";
            }
        };
    }

    static final class Leaf {
        protected final strictfp double calculate() {
            // 2 violations above:
            //   'Redundant 'final' modifier.'
            //   'Redundant 'strictfp' modifier.'
            return id();
        }

        private int id() {
            return 1;
        }
    }

    static class PackagePrivate {
        public PackagePrivate() { // violation 'Redundant 'public' modifier.'
        }

        public <T> PackagePrivate(T value) { // violation 'Redundant 'public' modifier.'
        }
    }
}
