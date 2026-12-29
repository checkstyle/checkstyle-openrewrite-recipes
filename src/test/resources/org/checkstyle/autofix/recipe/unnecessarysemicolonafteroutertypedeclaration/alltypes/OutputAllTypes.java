/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.UnnecessarySemicolonAfterOuterTypeDeclarationCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.unnecessarysemicolonafteroutertypedeclaration.alltypes;

public class OutputAllTypes {} /* keep */

interface OutputSecondInterface {} /* keep */

enum OutputSecondEnum {} /* keep */

@interface OutputSecondAnnotation {} /* keep */

record OutputSecondRecord() {} /* keep */
