/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.UnnecessarySemicolonInTryWithResourcesCheck">
      <property name="allowWhenNoBraceAfterSemicolon" value="false"/>
    </module>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.unnecessarysemicolonintrywithresources.parenthesisonnextline;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

public class InputParenthesisOnNextLine {

    void parenthesisOnNextLine() throws IOException {
        try (Reader first = new StringReader("a");
             Reader second = new StringReader("b"); // violation 'Unnecessary semicolon'
        ) {
            first.read();
            second.read();
        }
    }

    void commentIsKept() throws IOException {
        try (Reader first = new StringReader("a"); /* keep */ // violation 'Unnecessary semicolon'
        ) {
            first.read();
        }
    }

    void noViolation() throws IOException {
        try (Reader first = new StringReader("a")
        ) {
            first.read();
        }
    }
}
