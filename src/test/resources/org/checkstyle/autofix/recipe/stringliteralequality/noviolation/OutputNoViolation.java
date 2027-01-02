/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.StringLiteralEqualityCheck"/>
  </module>
</module>
*/
package org.checkstyle.autofix.recipe.stringliteralequality.noviolation;

public class OutputNoViolation {

    boolean alreadyEquals(String name) {
        return name.equals("a");
    }

    boolean literalEquals(String name) {
        return "a".equals(name);
    }

    boolean twoVariablesEqual(String first, String second) {
        return first == second;
    }

    boolean twoVariablesNotEqual(String first, String second) {
        return first != second;
    }

    boolean nullEqual(String name) {
        return name == null;
    }

    boolean nullNotEqual(String name) {
        return name != null;
    }

    boolean intEqual(int number) {
        return number == 1;
    }

    boolean charEqual(char ch) {
        return ch == 'a';
    }

    boolean parenthesizedTernary(boolean flag, String name) {
        return (flag ? "a" : "b") == name;
    }

    String literalContainingComparison() {
        return "name == \"a\"";
    }

}
