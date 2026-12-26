/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.StringLiteralEqualityCheck"/>
    <module name="com.puppycrawl.tools.checkstyle.filters.SuppressionCommentFilter"/>
  </module>
</module>
*/
package org.checkstyle.autofix.recipe.stringliteralequality.suppressed;

public class InputSuppressed {

    boolean suppressed(String name) {
        // CHECKSTYLE:OFF
        return name == "a";
        // CHECKSTYLE:ON
    }

    boolean reported(String name) {
        return name == "b"; // violation 'Literal Strings should be compared using equals(), not '=='.'
    }

}
