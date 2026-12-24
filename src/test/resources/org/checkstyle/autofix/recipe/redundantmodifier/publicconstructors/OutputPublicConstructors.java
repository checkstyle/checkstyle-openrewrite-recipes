/*xml
<module name="Checker">
  <module name="com.puppycrawl.tools.checkstyle.filters.SuppressionSingleFilter">
    <property name="checks" value="RedundantModifier"/>
    <property name="files" value="OutputPublicConstructors\.java"/>
  </module>
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.modifier.RedundantModifierCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.redundantmodifier.publicconstructors;

import java.io.Externalizable;
import java.io.ObjectInput;
import java.io.ObjectOutput;

class OutputPublicConstructors {

    OutputPublicConstructors() {
    }

    public static class PublicNested {
        public PublicNested() {
        }
    }

    public record PublicRecord(int value) {
        public PublicRecord(int value) {
            this.value = value;
        }
    }

    interface Shape {
        class Square {
            public Square() {
            }
        }
    }

    @interface Marker {
        class Holder {
            public Holder() {
            }
        }
    }

    static class Saved implements Externalizable {
        public Saved() {
        }

        @Override
        public void writeExternal(ObjectOutput out) {
        }

        @Override
        public void readExternal(ObjectInput in) {
        }
    }
}
