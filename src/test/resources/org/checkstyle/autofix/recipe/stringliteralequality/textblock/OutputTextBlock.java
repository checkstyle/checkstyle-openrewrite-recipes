/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.StringLiteralEqualityCheck"/>
  </module>
</module>
*/
package org.checkstyle.autofix.recipe.stringliteralequality.textblock;

public class OutputTextBlock {

    boolean textBlockRight(String name) {
        return """
                a
                """.equals(name);
    }

    boolean textBlockLeft(String name) {
        return """
                a
                """.equals(name);
    }

    boolean textBlockNotEqual(String name) {
        return !"""
                a
                """.equals(name);
    }

}
