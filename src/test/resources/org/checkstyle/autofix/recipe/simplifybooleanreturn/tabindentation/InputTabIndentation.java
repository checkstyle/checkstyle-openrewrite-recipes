/*xml
<module name="Checker">
  <module name="com.puppycrawl.tools.checkstyle.filters.SuppressionSingleFilter">
    <property name="checks" value="SimplifyBooleanReturn"/>
    <property name="files" value="OutputTabIndentation\.java"/>
  </module>
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.SimplifyBooleanReturnCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.simplifybooleanreturn.tabindentation;

import java.util.function.BooleanSupplier;

public class InputTabIndentation {

	static class Nested {

		boolean innerIfWithoutElse(boolean first, boolean second) {
			// violation below 'Conditional logic can be removed.'
			if (run(() -> { if (first) hashCode(); return second; }))
				return true;
			else
				return false;
		}

		boolean innerIfWithEmptyBlocks(boolean first, boolean second) {
			// violation below 'Conditional logic can be removed.'
			if (run(() -> { if (first) { } else { } return second; }))
				return true;
			else
				return false;
		}

		private static boolean run(BooleanSupplier supplier) {
			return supplier.getAsBoolean();
		}

	}

}
