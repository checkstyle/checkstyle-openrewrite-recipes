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

public class OutputClasses {

    private final int id = 1;

    private final Object field = new Object() {
        public int hashCode() {
            return 1;
        }
    };

    private int privateMethod() {
        return id;
    }

    public final int read() throws IOException {
        try (StringReader reader = new StringReader("a")) {
            return reader.read();
        }
    }

    Object anonymous() {
        return new Object() {
            public String toString() {
                return "";
            }
        };
    }

    static final class Leaf {
        protected double calculate() {
            return id();
        }

        private int id() {
            return 1;
        }
    }

    static class PackagePrivate {
        PackagePrivate() {
        }

        <T> PackagePrivate(T value) {
        }
    }
}
