/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.imports.AvoidStaticImportCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.avoidstaticimport.nestedmember;

import static java.util.Map.Entry; // violation 'Using a static member import should be avoided - java.util.Map.Entry.'
// violation below 'Using a static member import should be avoided - org.checkstyle.autofix.recipe.avoidstaticimport.nestedsupport.InputNestedSupport.Inner.VALUE.'
import static org.checkstyle.autofix.recipe.avoidstaticimport.nestedsupport.InputNestedSupport.Inner.VALUE;
// violation below 'Using a static member import should be avoided - org.checkstyle.autofix.recipe.avoidstaticimport.nestedsupport.InputNestedSupport.Inner.echo.'
import static org.checkstyle.autofix.recipe.avoidstaticimport.nestedsupport.InputNestedSupport.Inner.echo;
// violation below 'Using a static member import should be avoided - org.checkstyle.autofix.recipe.avoidstaticimport.nestedsupport.InputNestedSupport.Inner2.'
import static org.checkstyle.autofix.recipe.avoidstaticimport.nestedsupport.InputNestedSupport.Inner2;
// violation below 'Using a static member import should be avoided - org.checkstyle.autofix.recipe.avoidstaticimport.nestedsupport.InputNestedSupport.LABEL.'
import static org.checkstyle.autofix.recipe.avoidstaticimport.nestedsupport.InputNestedSupport.LABEL;

import org.checkstyle.autofix.recipe.avoidstaticimport.nestedsupport.InputNestedSupport;

public class InputNestedMember extends InputNestedSupport {

    @SuppressWarnings("MethodName")
    static Entry<String, Integer> Entry() {
        return null;
    }

    int useMembers(String text) {
        final Entry<String, Integer> first = Entry();
        final java.util.Map.Entry<String, Integer> second = first;
        final Inner2 inner2 = new Inner2();
        final String echoed = echo(LABEL);
        final int alreadyQualified = Inner.VALUE + BASE_CONST + Inner2.INNER2_CONST;
        switch (text) {
            case LABEL:
                return VALUE;
            default:
                return echoed.length() + inner2.hashCode() + alreadyQualified
                        + (second == null ? 0 : 1);
        }
    }

}
