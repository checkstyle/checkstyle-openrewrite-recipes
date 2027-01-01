/*xml
<module name="Checker">
  <module name="com.puppycrawl.tools.checkstyle.filters.SuppressionSingleFilter">
    <property name="checks" value="RequireThis"/>
    <property name="files" value="OutputOverlapping\.java"/>
  </module>
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.RequireThisCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.requirethis.overlapping;

public class OutputOverlapping {

    private int size;
    private String name = "a";

    void parameter(int size) {
        size = size + 1;
        this.name = "b";
    }

    void compound(String name) {
        name += "c";
    }
}
