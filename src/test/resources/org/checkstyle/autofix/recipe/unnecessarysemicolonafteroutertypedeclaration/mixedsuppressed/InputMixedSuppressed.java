/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.UnnecessarySemicolonAfterOuterTypeDeclarationCheck"/>
    <module name="SuppressionXpathSingleFilter">
      <property name="checks" value="UnnecessarySemicolonAfterOuterTypeDeclarationCheck"/>
      <property name="query" value="//CLASS_DEF[./IDENT[@text='InputMixedSuppressed']]/following-sibling::SEMI[1]"/>
    </module>
    <module name="SuppressionXpathSingleFilter">
      <property name="checks" value="UnnecessarySemicolonAfterOuterTypeDeclarationCheck"/>
      <property name="query" value="//CLASS_DEF[./IDENT[@text='OutputMixedSuppressed']]/following-sibling::SEMI[1]"/>
    </module>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.unnecessarysemicolonafteroutertypedeclaration.mixedsuppressed;

public class InputMixedSuppressed {};

class InputSecondMixedSuppressed {}; /* keep */ // violation 'Unnecessary semicolon'
