/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.NoArrayTrailingCommaCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.noarraytrailingcomma.comments;

public class OutputComments {

    int[] before = {1, 2 /* before */};

    int[] after = {1, 2 /* after */ };

    int[] both = {1, 2 /* before */ /* after */ };

    int[] ownLine = {
        1,
        2
        // own line
    };

    int[] lineCommentBefore = {
        1,
        2 // before
    };
}
