/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.EqualsAvoidNullCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.equalsavoidnull.edgecases;

public class InputEdgeCases {
    private String field;

    void run(String name, String alias) {
        boolean a = name.equals("a" + "b"); // violation 'left side of an equals'
        boolean b = name.equals(("a" + alias)); // violation 'left side of an equals'
        boolean c = name.equals(alias = "x"); // violation 'left side of an equals'
        boolean d = this.field.equals("x"); // violation 'left side of an equals'
        boolean e = name.equals( "x" ); // violation 'left side of an equals'
        boolean f = name.equals(/* why */ "x"); // violation 'left side of an equals'
        boolean g = name != null && name.equals("x"); // violation 'left side of an equals'
        // 2 violations 3 lines below:
        // 'left side of an equals'
        // 'left side of an equals'
        boolean h = name.equals("x" + alias.equals("y"));
        boolean i = name
            .equals("x"); // violation 'left side of an equals'
        boolean j = name.equals( "x" + alias); // violation 'left side of an equals'
    }
}
