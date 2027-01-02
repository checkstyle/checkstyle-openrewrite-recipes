/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.StringLiteralEqualityCheck"/>
  </module>
</module>
*/
package org.checkstyle.autofix.recipe.stringliteralequality.comments;

public class InputComments {

    boolean blockBeforeOp(String name) {
        return name /* c1 */ == "a"; // violation 'Literal Strings should be compared using equals(), not '=='.'
    }

    boolean blockAfterOp(String name) {
        return name == /* c2 */ "a"; // violation 'Literal Strings should be compared using equals(), not '=='.'
    }

    boolean bothBlockCommentsNotEqual(String name) {
        return name /* c1 */ != /* c2 */ "a"; // violation 'Literal Strings should be compared using equals(), not '!='.'
    }

    boolean lineCommentBeforeOp(String name) {
        return name // c1
                == "a"; // violation 'Literal Strings should be compared using equals(), not '=='.'
    }

    boolean lineCommentAfterOp(String name) {
        return name == // c2
                "a"; // violation above 'Literal Strings should be compared using equals(), not '=='.'
    }

    boolean bothLineComments(String name) {
        return name // c1
                == // c2
                "a"; // violation above 'Literal Strings should be compared using equals(), not '=='.'
    }

    boolean commentBeforeExpr(String name) {
        return /* before */ name == "a"; // violation 'Literal Strings should be compared using equals(), not '=='.'
    }

    boolean commentInsideConcat(String name) {
        return name == "a" /* mid */ + "b"; // violation 'Literal Strings should be compared using equals(), not '=='.'
    }

}
