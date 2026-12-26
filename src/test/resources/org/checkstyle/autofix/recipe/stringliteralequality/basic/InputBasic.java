/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.StringLiteralEqualityCheck"/>
  </module>
</module>
*/
package org.checkstyle.autofix.recipe.stringliteralequality.basic;

public class InputBasic {

    boolean equalLiteralRight(String name) {
        return name == "a"; // violation 'Literal Strings should be compared using equals(), not '=='.'
    }

    boolean notEqualLiteralRight(String name) {
        return name != "a"; // violation 'Literal Strings should be compared using equals(), not '!='.'
    }

    boolean equalLiteralLeft(String name) {
        return "a" == name; // violation 'Literal Strings should be compared using equals(), not '=='.'
    }

    boolean notEqualLiteralLeft(String name) {
        return "a" != name; // violation 'Literal Strings should be compared using equals(), not '!='.'
    }

    boolean bothLiteralsEqual() {
        return "a" == "b"; // violation 'Literal Strings should be compared using equals(), not '=='.'
    }

    boolean bothLiteralsNotEqual() {
        return "a" != "b"; // violation 'Literal Strings should be compared using equals(), not '!='.'
    }

    boolean emptyLiteral(String name) {
        return name == ""; // violation 'Literal Strings should be compared using equals(), not '=='.'
    }

    boolean objectOperand(Object obj) {
        return obj == "a"; // violation 'Literal Strings should be compared using equals(), not '=='.'
    }

    boolean charSequenceOperand(CharSequence seq) {
        return seq != "a"; // violation 'Literal Strings should be compared using equals(), not '!='.'
    }

}
