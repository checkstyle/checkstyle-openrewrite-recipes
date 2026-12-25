/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.ExplicitInitializationCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.explicitinitialization.comments;

public class InputComments {
    private int count = /* reason */ 0; // violation 'Variable 'count' explicitly initialized to '0''
    private int a = /* first */ 0 /* second */, b = 1; // violation 'Variable 'a' explicitly initialized to '0''
    private boolean ready /* one */ = /* two */ false /* three */; // violation 'Variable 'ready' explicitly initialized to 'false''
    private long total = 0 /* after */; // violation 'Variable 'total' explicitly initialized to '0''
    // violation below 'Variable 'name' explicitly initialized to 'null''
    private String name = // reason
            null;
}
