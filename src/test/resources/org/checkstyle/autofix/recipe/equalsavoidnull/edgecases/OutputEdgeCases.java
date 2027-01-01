/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.EqualsAvoidNullCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.equalsavoidnull.edgecases;

public class OutputEdgeCases {
    private String field;

    void run(String name, String alias) {
        boolean a = ("a" + "b").equals(name);
        boolean b = ("a" + alias).equals(name);
        boolean c = (alias = "x").equals(name);
        boolean d = "x".equals(this.field);
        boolean e = "x".equals(name);
        boolean f = /* why */ "x".equals(name);
        boolean g = name != null && "x".equals(name);
        boolean h = ("x" + "y".equals(alias)).equals(name);
        boolean i = "x"
            .equals(name);
        boolean j = ("x" + alias).equals(name);
    }
}
