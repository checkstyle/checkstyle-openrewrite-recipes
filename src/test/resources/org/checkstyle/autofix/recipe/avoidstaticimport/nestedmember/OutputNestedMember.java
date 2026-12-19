/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.imports.AvoidStaticImportCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.avoidstaticimport.nestedmember;

import org.checkstyle.autofix.recipe.avoidstaticimport.nestedsupport.InputNestedSupport;
import org.checkstyle.autofix.recipe.avoidstaticimport.nestedsupport.InputNestedSupport.Inner;

import java.util.Map;

public class OutputNestedMember extends InputNestedSupport {

    @SuppressWarnings("MethodName")
    static Map.Entry<String, Integer> Entry() {
        return null;
    }

    int useMembers(String text) {
        final Map.Entry<String, Integer> first = Entry();
        final Map.Entry<String, Integer> second = first;
        final InputNestedSupport.Inner2 inner2 = new InputNestedSupport.Inner2();
        final String echoed = Inner.echo(InputNestedSupport.LABEL);
        final int alreadyQualified = Inner.VALUE + BASE_CONST + InputNestedSupport.Inner2.INNER2_CONST;
        switch (text) {
            case InputNestedSupport.LABEL:
                return Inner.VALUE;
            default:
                return echoed.length() + inner2.hashCode() + alreadyQualified
                        + (second == null ? 0 : 1);
        }
    }

}
