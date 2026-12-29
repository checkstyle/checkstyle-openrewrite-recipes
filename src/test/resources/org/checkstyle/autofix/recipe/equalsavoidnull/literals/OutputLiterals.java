/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.EqualsAvoidNullCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.equalsavoidnull.literals;

public class OutputLiterals {
    static final String ADMIN = "admin";

    void run(String name, String alias, Object other) {
        boolean a = "admin".equals(name);
        boolean b = !"admin".equals(name);
        boolean c = "admin".equalsIgnoreCase(name);
        boolean d = (alias + "Connector").equals(name);
        boolean e = "admin".equals(name);
        boolean f = name.equals(ADMIN);
        boolean g = name.equals(alias);
        boolean h = name.trim().equals("admin");
        boolean i = other.equals("admin");
        boolean j = "a".equals("b");
    }
}
