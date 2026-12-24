/*xml
<module name="Checker">
  <module name="com.puppycrawl.tools.checkstyle.filters.SuppressionSingleFilter">
    <property name="checks" value="RequireThis"/>
    <property name="files" value="OutputInheritedMembers\.java"/>
  </module>
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.RequireThisCheck">
      <property name="validateOnlyOverlapping" value="false"/>
    </module>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.requirethis.inheritedmembers;

import java.util.ArrayList;

public class InputInheritedMembers {

    static class Base {
        static int limit = 1;

        static int max() {
            return 1;
        }
    }

    static class Outer {
        int limit;
        int modCount;

        int max() {
            return 3;
        }

        int size() {
            return 4;
        }

        class StaticMembers extends Base {
            int sum() {
                // violation below 'Reference to instance variable 'limit' needs "Outer.this.".'
                final int first = limit;
                // violation below 'Method call to 'max' needs "Outer.this.".'
                return first + max();
            }
        }

        Object anonymous = new ArrayList<String>() {
            Object nested = new Object() {
                int sum() {
                    // violation below 'Reference to instance variable 'modCount' needs "Outer.this.".'
                    final int first = modCount;
                    // violation below 'Method call to 'size' needs "Outer.this.".'
                    return first + size();
                }
            };
        };
    }
}
