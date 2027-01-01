/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.OneStatementPerLineCheck">
      <property name="treatTryResourcesAsStatement" value="true"/>
    </module>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.onestatementperline.trywithoutresources;

public class InputTryWithoutResources {

    void test() {
        try { int first = 1; int second = 2; } catch (RuntimeException exception) { // violation 'Only one statement per line allowed.'
        }
    }
}
