/*xml
<module name="Checker">
  <module name="com.puppycrawl.tools.checkstyle.filters.SuppressionSingleFilter">
    <property name="checks" value="RequireThis"/>
    <property name="files" value="OutputTabIndentation\.java"/>
  </module>
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.RequireThisCheck">
      <property name="validateOnlyOverlapping" value="false"/>
    </module>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.requirethis.tabindentation;

public class InputTabIndentation {

	static class Item {

		int first;
		int second = first, third = 2; // violation 'Reference to instance variable 'first' needs "this.".'

		int sum(Item other) {
			return first + other.first; // violation 'Reference to instance variable 'first' needs "this.".'
		}
	}
}
