/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.UnnecessarySemicolonAfterOuterTypeDeclarationCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.unnecessarysemicolonafteroutertypedeclaration.nestedtype;

public class OutputNestedType {
    static class OutputInner {};
} /* keep */
