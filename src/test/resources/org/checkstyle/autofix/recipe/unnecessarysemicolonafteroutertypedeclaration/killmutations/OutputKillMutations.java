/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.UnnecessarySemicolonAfterOuterTypeDeclarationCheck"/>
    <module name="SuppressionXpathSingleFilter">
      <property name="checks" value="UnnecessarySemicolonAfterOuterTypeDeclarationCheck"/>
      <property name="query" value="//CLASS_DEF[./IDENT[@text='InputKillMutations']]/following-sibling::SEMI[1]"/>
    </module>
    <module name="SuppressionXpathSingleFilter">
      <property name="checks" value="UnnecessarySemicolonAfterOuterTypeDeclarationCheck"/>
      <property name="query" value="//CLASS_DEF[./IDENT[@text='OutputKillMutations']]/following-sibling::SEMI[1]"/>
    </module>
    <module name="SuppressionXpathSingleFilter">
      <property name="checks" value="UnnecessarySemicolonAfterOuterTypeDeclarationCheck"/>
      <property name="query" value="//CLASS_DEF[./IDENT[@text='InputThirdKillMutations']]/following-sibling::SEMI[1]"/>
    </module>
    <module name="SuppressionXpathSingleFilter">
      <property name="checks" value="UnnecessarySemicolonAfterOuterTypeDeclarationCheck"/>
      <property name="query" value="//CLASS_DEF[./IDENT[@text='OutputThirdKillMutations']]/following-sibling::SEMI[1]"/>
    </module>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.unnecessarysemicolonafteroutertypedeclaration.killmutations;

public class OutputKillMutations {};

class OutputSecondKillMutations {}
 /* keep */

class OutputThirdKillMutations {};

class OutputFourthKillMutations {}
 /* keep */
