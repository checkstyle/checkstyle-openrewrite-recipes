/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.NoArrayTrailingCommaCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.noarraytrailingcomma.comments;

public class InputComments {

    // violation below 'Array should not contain trailing comma.'
    int[] before = {1, 2 /* before */,};

    // violation below 'Array should not contain trailing comma.'
    int[] after = {1, 2, /* after */ };

    // violation below 'Array should not contain trailing comma.'
    int[] both = {1, 2 /* before */, /* after */ };

    int[] ownLine = {
        1,
        2, // violation 'Array should not contain trailing comma.'
        // own line
    };

    int[] lineCommentBefore = {
        1,
        2 // before
        , // violation 'Array should not contain trailing comma.'
    };
}
