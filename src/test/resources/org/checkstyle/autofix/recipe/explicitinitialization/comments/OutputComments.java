/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.ExplicitInitializationCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.explicitinitialization.comments;

public class OutputComments {
    private int count /* reason */;
    private int a /* first */ /* second */, b = 1;
    private boolean ready /* one */ /* two */ /* three */;
    private long total /* after */;
    private String name /* reason */;
}
