/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.RequireThisCheck">
      <property name="validateOnlyOverlapping" value="false"/>
    </module>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.requirethis.enclosingtypes;

public class OutputEnclosingTypes {

    static class Outer {

        int shared;
        private int hidden;

        int compute() {
            return this.shared + 1;
        }

        private int secret() {
            return 0;
        }

        class Inner {
            int own;

            int sum() {
                int result = this.own;
                result += Outer.this.shared;
                result += Outer.this.hidden;
                return result + Outer.this.compute();
            }
        }

        class Child extends Outer {
            int privateMethod() {
                return Outer.this.secret();
            }

            int inherited() {
                int result = this.shared;
                result += Outer.this.hidden;
                return result + this.compute();
            }
        }

        Object anonymous = new Object() {
            int own;

            int sum() {
                int result = this.own;
                result += Outer.this.shared;
                return result;
            }

            Object nested = new Object() {
                int unnamed() {
                    return own;
                }
            };
        };
    }

    static class Generic<T> {
        T value;

        class Reader {
            T read() {
                return Generic.this.value;
            }
        }
    }
}
