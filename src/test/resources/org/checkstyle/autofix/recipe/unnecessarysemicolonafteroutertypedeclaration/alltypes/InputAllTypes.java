/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.UnnecessarySemicolonAfterOuterTypeDeclarationCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.unnecessarysemicolonafteroutertypedeclaration.alltypes;

public class InputAllTypes {}; /* keep */ // violation 'Unnecessary semicolon'

interface InputSecondInterface {}; /* keep */ // violation 'Unnecessary semicolon'

enum InputSecondEnum {}; /* keep */ // violation 'Unnecessary semicolon'

@interface InputSecondAnnotation {}; /* keep */ // violation 'Unnecessary semicolon'

record InputSecondRecord() {}; /* keep */ // violation 'Unnecessary semicolon'
