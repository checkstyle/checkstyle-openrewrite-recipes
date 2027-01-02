/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.StringLiteralEqualityCheck"/>
  </module>
</module>
*/
package org.checkstyle.autofix.recipe.stringliteralequality.textblock;

public class InputTextBlock {

    boolean textBlockRight(String name) {
        return name == """
                a
                """; // violation 2 lines above 'Literal Strings should be compared using equals(), not '=='.'
    }

    boolean textBlockLeft(String name) {
        return """
                a
                """ == name; // violation 'Literal Strings should be compared using equals(), not '=='.'
    }

    boolean textBlockNotEqual(String name) {
        return name != """
                a
                """; // violation 2 lines above 'Literal Strings should be compared using equals(), not '!='.'
    }

}
