/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.StringLiteralEqualityCheck"/>
  </module>
</module>
*/
package org.checkstyle.autofix.recipe.stringliteralequality.concatenation;

public class OutputConcatenation {

    boolean concatRight(String name) {
        return ("a" + "b").equals(name);
    }

    boolean concatRightNotEqual(String name, String other) {
        return !("a" + other).equals(name);
    }

    boolean concatRightNumberFirst(String name) {
        return (1 + "a").equals(name);
    }

    boolean concatRightChain(String name) {
        return ("a" + 1 + 2).equals(name);
    }

    boolean concatRightNumberChain(String name) {
        return (1 + 2 + "a").equals(name);
    }

    boolean concatRightWithParens(String name) {
        return ((1 + 2) + "a").equals(name);
    }

    boolean concatRightVarFirst(String name, String other) {
        return (other + "a").equals(name);
    }

    boolean concatRightLiteralOnLeft(String name) {
        return "a".equals(name + "b");
    }

}
