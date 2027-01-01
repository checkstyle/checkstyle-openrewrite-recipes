/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.UnnecessarySemicolonAfterOuterTypeDeclarationCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.unnecessarysemicolonafteroutertypedeclaration.commentpreserved;

public class InputCommentPreserved {}; /* keep this comment */ // violation 'Unnecessary semicolon'
