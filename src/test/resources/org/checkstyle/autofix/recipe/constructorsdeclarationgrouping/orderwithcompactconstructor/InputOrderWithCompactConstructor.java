/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module
        name="com.puppycrawl.tools.checkstyle.checks.coding.ConstructorsDeclarationGroupingCheck">
      <property name="orderByIncreasingParameterCount" value="true"/>
    </module>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.constructorsdeclarationgrouping.orderwithcompactconstructor;

/**
 * Compact constructors have no parameter list. Verifies that they are treated
 * as constructors without parameters, both in a record that has to be reordered
 * and in a record without violations.
 */
public class InputOrderWithCompactConstructor {

    record Unordered(int low, int high) {

        Unordered {}

        Unordered(int a, int b, int c) {
            this(a, b + c);
        }

        Unordered(int a) {
            this(a, a);
        }
        // violation 3 lines above 'Constructors should be ordered.*'
    }

    record Ordered(int low, int high) {

        Ordered {}

        Ordered(int a) {
            this(a, a);
        }
    }
}
