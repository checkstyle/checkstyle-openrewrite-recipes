/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.UnnecessaryParenthesesCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.unnecessaryparentheses.parenthesesafterkeyword;

public class InputParenthesesAfterKeyword {
    int returnIdentifier(int value) {
        return(value); // violation 'Unnecessary parentheses around identifier'
    }

    int returnExpression(int value) {
        return(value + 1); // violation 'Unnecessary parentheses around return value'
    }

    int returnLeftOperand(int value) {
        return(value) + 1; // violation 'Unnecessary parentheses around identifier'
    }

    int returnNeededParentheses(int value) {
        return(value + 1) * (value); // violation 'Unnecessary parentheses around identifier'
    }

    int returnWithSpace(int value) {
        return  (value); // violation 'Unnecessary parentheses around identifier'
    }

    void throwIdentifier(RuntimeException exception) {
        throw(exception); // violation 'Unnecessary parentheses around identifier'
    }

    void assertIdentifier(boolean condition) {
        assert(condition); // violation 'Unnecessary parentheses around identifier'
    }

    int yieldIdentifier(int value) {
        return switch (value) {
            case(1): // violation 'Unnecessary parentheses around literal'
                yield(value); // violation 'Unnecessary parentheses around identifier'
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
            case Integer i when(flag) -> 1; // violation 'Unnecessary parentheses around identifier'
            case String s when (flag) -> 2; // violation 'Unnecessary parentheses around identifier'
            case Long l when flag -> 3;
            default -> 0;
        };
    }
}
