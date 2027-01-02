/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.StringLiteralEqualityCheck"/>
  </module>
</module>
*/
package org.checkstyle.autofix.recipe.stringliteralequality.expressions;

public class InputExpressions {

    boolean parenthesized(String name) {
        return (name == "a"); // violation 'Literal Strings should be compared using equals(), not '=='.'
    }

    boolean negatedEqual(String name) {
        return !(name == "a"); // violation 'Literal Strings should be compared using equals(), not '=='.'
    }

    boolean negatedNotEqual(String name) {
        return !(name != "a"); // violation 'Literal Strings should be compared using equals(), not '!='.'
    }

    boolean parenthesizedOperand(String name) {
        return (name) == "a"; // violation 'Literal Strings should be compared using equals(), not '=='.'
    }

    boolean parenthesizedLiteralRight(String name) {
        return name == ("a"); // violation 'Literal Strings should be compared using equals(), not '=='.'
    }

    boolean parenthesizedLiteralLeft(String name) {
        return ("a") == name; // violation 'Literal Strings should be compared using equals(), not '=='.'
    }

    boolean parenthesizedConcatRight(String name) {
        return name == ("a" + "b"); // violation 'Literal Strings should be compared using equals(), not '=='.'
    }

    boolean methodCallLeft() {
        return getName() == "a"; // violation 'Literal Strings should be compared using equals(), not '=='.'
    }

    boolean chainedMethodCall() {
        return getName().trim() != "a"; // violation 'Literal Strings should be compared using equals(), not '!='.'
    }

    boolean logicalAnd(String first, String second) {
        return first == "x" && second == "y";
        // 2 violations above:
        //    'Literal Strings should be compared using equals(), not '=='.'
        //    'Literal Strings should be compared using equals(), not '=='.'
    }

    boolean logicalOr(String first, String second) {
        return first != "x" || second != "y";
        // 2 violations above:
        //    'Literal Strings should be compared using equals(), not '!='.'
        //    'Literal Strings should be compared using equals(), not '!='.'
    }

    boolean mixedLogical(String first, String second) {
        return first == "x" && second != "y";
        // 2 violations above:
        //    'Literal Strings should be compared using equals(), not '=='.'
        //    'Literal Strings should be compared using equals(), not '!='.'
    }

    boolean twoViolationsInCall(String first, String second) {
        return combine(first == "x", second == "y");
        // 2 violations above:
        //    'Literal Strings should be compared using equals(), not '=='.'
        //    'Literal Strings should be compared using equals(), not '=='.'
    }

    int ternaryCondition(String name) {
        return name == "a" ? 1 : 2; // violation 'Literal Strings should be compared using equals(), not '=='.'
    }

    String getName() {
        return "a";
    }

    boolean combine(boolean first, boolean second) {
        return first && second;
    }

}
