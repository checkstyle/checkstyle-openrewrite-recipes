/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.StringLiteralEqualityCheck"/>
  </module>
</module>
*/
package org.checkstyle.autofix.recipe.stringliteralequality.basic;

public class OutputBasic {

    boolean equalLiteralRight(String name) {
        return "a".equals(name);
    }

    boolean notEqualLiteralRight(String name) {
        return !"a".equals(name);
    }

    boolean equalLiteralLeft(String name) {
        return "a".equals(name);
    }

    boolean notEqualLiteralLeft(String name) {
        return !"a".equals(name);
    }

    boolean bothLiteralsEqual() {
        return "a".equals("b");
    }

    boolean bothLiteralsNotEqual() {
        return !"a".equals("b");
    }

    boolean emptyLiteral(String name) {
        return "".equals(name);
    }

    boolean objectOperand(Object obj) {
        return "a".equals(obj);
    }

    boolean charSequenceOperand(CharSequence seq) {
        return !"a".equals(seq);
    }

}
