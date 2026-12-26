/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.StringLiteralEqualityCheck"/>
  </module>
</module>
*/
package org.checkstyle.autofix.recipe.stringliteralequality.comments;

public class OutputComments {

    boolean blockBeforeOp(String name) {
        return "a" /* c1 */ .equals(name);
    }

    boolean blockAfterOp(String name) {
        return "a".equals( /* c2 */ name);
    }

    boolean bothBlockCommentsNotEqual(String name) {
        return !"a" /* c1 */ .equals( /* c2 */ name);
    }

    boolean lineCommentBeforeOp(String name) {
        return "a" // c1
                .equals(name);
    }

    boolean lineCommentAfterOp(String name) {
        return "a".equals( // c2
                name);
    }

    boolean bothLineComments(String name) {
        return "a" // c1
                .equals( // c2
                name);
    }

    boolean commentBeforeExpr(String name) {
        return /* before */ "a".equals(name);
    }

    boolean commentInsideConcat(String name) {
        return ("a" /* mid */ + "b").equals(name);
    }

}
