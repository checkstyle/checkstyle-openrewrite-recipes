/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.UnnecessaryParenthesesCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.unnecessaryparentheses.parenthesesafterkeyword;

public class OutputParenthesesAfterKeyword {
    int returnIdentifier(int value) {
        return value;
    }

    int returnExpression(int value) {
        return value + 1;
    }

    int returnLeftOperand(int value) {
        return value + 1;
    }

    int returnNeededParentheses(int value) {
        return(value + 1) * value;
    }

    int returnWithSpace(int value) {
        return  value;
    }

    void throwIdentifier(RuntimeException exception) {
        throw exception;
    }

    void assertIdentifier(boolean condition) {
        assert condition;
    }

    int yieldIdentifier(int value) {
        return switch (value) {
            case 1:
                yield value;
            default:
                yield 0;
        };
    }

    void returnNothing() {
        return;
    }

    int arrowCase(int value) {
        return switch (value) {
            case 1 ->value;
            default ->0;
        };
    }

    int guard(Object value, boolean flag) {
        return switch (value) {
            case Integer i when flag -> 1;
            case String s when flag -> 2;
            case Long l when flag -> 3;
            default -> 0;
        };
    }
}
