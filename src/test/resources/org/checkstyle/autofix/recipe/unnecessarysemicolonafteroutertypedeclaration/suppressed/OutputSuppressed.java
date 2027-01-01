/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.UnnecessarySemicolonAfterOuterTypeDeclarationCheck"/>
    <module name="SuppressionXpathSingleFilter">
      <property name="checks" value="UnnecessarySemicolonAfterOuterTypeDeclarationCheck"/>
      <property name="query" value="//CLASS_DEF[./IDENT[@text='InputSuppressed']]/following-sibling::SEMI[1]"/>
    </module>
    <module name="SuppressionXpathSingleFilter">
      <property name="checks" value="UnnecessarySemicolonAfterOuterTypeDeclarationCheck"/>
      <property name="query" value="//CLASS_DEF[./IDENT[@text='OutputSuppressed']]/following-sibling::SEMI[1]"/>
    </module>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.unnecessarysemicolonafteroutertypedeclaration.suppressed;

public class OutputSuppressed {};
