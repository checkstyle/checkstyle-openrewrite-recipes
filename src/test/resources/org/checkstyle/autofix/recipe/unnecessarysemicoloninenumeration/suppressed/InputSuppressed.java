/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.UnnecessarySemicolonInEnumerationCheck"/>
  </module>
  <module name="SuppressionXpathSingleFilter">
    <property name="checks" value="UnnecessarySemicolonInEnumeration"/>
    <property name="query" value="//ENUM_DEF[./IDENT[@text='NotReported']]//SEMI"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.unnecessarysemicoloninenumeration.suppressed;

public class InputSuppressed {

    enum Reported {
        A; // violation 'Unnecessary semicolon'
    }

    enum NotReported {
        A;
    }

}
