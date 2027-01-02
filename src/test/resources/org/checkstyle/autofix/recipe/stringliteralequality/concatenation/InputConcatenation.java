/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.StringLiteralEqualityCheck"/>
  </module>
</module>
*/
package org.checkstyle.autofix.recipe.stringliteralequality.concatenation;

public class InputConcatenation {

    boolean concatRight(String name) {
        return name == "a" + "b"; // violation 'Literal Strings should be compared using equals(), not '=='.'
    }

    boolean concatRightNotEqual(String name, String other) {
        return name != "a" + other; // violation 'Literal Strings should be compared using equals(), not '!='.'
    }

    boolean concatRightNumberFirst(String name) {
        return name == 1 + "a"; // violation 'Literal Strings should be compared using equals(), not '=='.'
    }

    boolean concatRightChain(String name) {
        return name == "a" + 1 + 2; // violation 'Literal Strings should be compared using equals(), not '=='.'
    }

    boolean concatRightNumberChain(String name) {
        return name == 1 + 2 + "a"; // violation 'Literal Strings should be compared using equals(), not '=='.'
    }

    boolean concatRightWithParens(String name) {
        return name == (1 + 2) + "a"; // violation 'Literal Strings should be compared using equals(), not '=='.'
    }

    boolean concatRightVarFirst(String name, String other) {
        return name == other + "a"; // violation 'Literal Strings should be compared using equals(), not '=='.'
    }

    boolean concatRightLiteralOnLeft(String name) {
        return "a" == name + "b"; // violation 'Literal Strings should be compared using equals(), not '=='.'
    }

}
