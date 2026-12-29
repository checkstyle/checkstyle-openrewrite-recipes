/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.EqualsAvoidNullCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.equalsavoidnull.literals;

public class InputLiterals {
    static final String ADMIN = "admin";

    void run(String name, String alias, Object other) {
        boolean a = name.equals("admin"); // violation 'left side of an equals comparison'
        boolean b = !name.equals("admin"); // violation 'left side of an equals comparison'
        boolean c = name.equalsIgnoreCase("admin"); // violation 'left side of an equalsIgnoreCase'
        boolean d = name.equals(alias + "Connector"); // violation 'left side of an equals'
        boolean e = "admin".equals(name);
        boolean f = name.equals(ADMIN);
        boolean g = name.equals(alias);
        boolean h = name.trim().equals("admin");
        boolean i = other.equals("admin");
        boolean j = "a".equals("b");
    }
}
