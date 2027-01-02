/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.StringLiteralEqualityCheck"/>
  </module>
</module>
*/
package org.checkstyle.autofix.recipe.stringliteralequality.expressions;

public class OutputExpressions {

    boolean parenthesized(String name) {
        return ("a".equals(name));
    }

    boolean negatedEqual(String name) {
        return !("a".equals(name));
    }

    boolean negatedNotEqual(String name) {
        return !(!"a".equals(name));
    }

    boolean parenthesizedOperand(String name) {
        return "a".equals((name));
    }

    boolean parenthesizedLiteralRight(String name) {
        return ("a").equals(name);
    }

    boolean parenthesizedLiteralLeft(String name) {
        return ("a").equals(name);
    }

    boolean parenthesizedConcatRight(String name) {
        return ("a" + "b").equals(name);
    }

    boolean methodCallLeft() {
        return "a".equals(getName());
    }

    boolean chainedMethodCall() {
        return !"a".equals(getName().trim());
    }

    boolean logicalAnd(String first, String second) {
        return "x".equals(first) && "y".equals(second);
    }

    boolean logicalOr(String first, String second) {
        return !"x".equals(first) || !"y".equals(second);
    }

    boolean mixedLogical(String first, String second) {
        return "x".equals(first) && !"y".equals(second);
    }

    boolean twoViolationsInCall(String first, String second) {
        return combine("x".equals(first), "y".equals(second));
    }

    int ternaryCondition(String name) {
        return "a".equals(name) ? 1 : 2;
    }

    String getName() {
        return "a";
    }

    boolean combine(boolean first, boolean second) {
        return first && second;
    }

}
