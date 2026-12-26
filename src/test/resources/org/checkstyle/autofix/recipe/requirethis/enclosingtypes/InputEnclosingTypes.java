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

public class InputEnclosingTypes {

    static class Outer {

        int shared;
        private int hidden;

        int compute() {
            // violation below 'Reference to instance variable 'shared' needs "this.".'
            return shared + 1;
        }

        private int secret() {
            return 0;
        }

        class Inner {
            int own;

            int sum() {
                // violation below 'Reference to instance variable 'own' needs "this.".'
                int result = own;
                // violation below 'Reference to instance variable 'shared' needs "Outer.this.".'
                result += shared;
                // violation below 'Reference to instance variable 'hidden' needs "Outer.this.".'
                result += hidden;
                // violation below 'Method call to 'compute' needs "Outer.this.".'
                return result + compute();
            }
        }

        class Child extends Outer {
            int privateMethod() {
                // violation below 'Method call to 'secret' needs "Outer.this.".'
                return secret();
            }

            int inherited() {
                // violation below 'Reference to instance variable 'shared' needs "Outer.this.".'
                int result = shared;
                // violation below 'Reference to instance variable 'hidden' needs "Outer.this.".'
                result += hidden;
                // violation below 'Method call to 'compute' needs "Outer.this.".'
                return result + compute();
            }
        }

        Object anonymous = new Object() {
            int own;

            int sum() {
                // violation below 'Reference to instance variable 'own' needs "this.".'
                int result = own;
                // violation below 'Reference to instance variable 'shared' needs "Outer.this.".'
                result += shared;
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
                // violation below 'Reference to instance variable 'value' needs "Generic.this.".'
                return value;
            }
        }
    }
}
