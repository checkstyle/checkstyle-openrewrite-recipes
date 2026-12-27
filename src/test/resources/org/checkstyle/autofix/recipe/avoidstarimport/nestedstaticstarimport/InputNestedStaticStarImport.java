/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.imports.AvoidStarImportCheck">
    </module>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.avoidstarimport.nestedstaticstarimport;

import static java.lang.Character.UnicodeBlock.*; // violation 'Using the .* form of import should be avoided'

public class InputNestedStaticStarImport {
    boolean isBasicLatin(char character) {
        return of(character) == BASIC_LATIN;
    }
}
