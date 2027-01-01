/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.imports.AvoidStaticImportCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.avoidstaticimport.simplenamecollision;

// violation below 'Using a static member import should be avoided - org.checkstyle.autofix.recipe.avoidstaticimport.collisionsupport.InputCollisionSupport.Box.BOX_CONST.'
import static org.checkstyle.autofix.recipe.avoidstaticimport.collisionsupport.InputCollisionSupport.Box.BOX_CONST;
// violation below 'Using a static member import should be avoided - org.checkstyle.autofix.recipe.avoidstaticimport.collisionsupport.InputCollisionSupport.Holder.hold.'
import static org.checkstyle.autofix.recipe.avoidstaticimport.collisionsupport.InputCollisionSupport.Holder.hold;
// violation below 'Using a static member import should be avoided - org.checkstyle.autofix.recipe.avoidstaticimport.collisionsupport.InputCollisionSupport.Inner.ALT_VALUE.'
import static org.checkstyle.autofix.recipe.avoidstaticimport.collisionsupport.InputCollisionSupport.Inner.ALT_VALUE;
// violation below 'Using a static member import should be avoided - org.checkstyle.autofix.recipe.avoidstaticimport.collisionsupport.InputCollisionSupport.Inner2.ALT_INNER2.'
import static org.checkstyle.autofix.recipe.avoidstaticimport.collisionsupport.InputCollisionSupport.Inner2.ALT_INNER2;
// violation below 'Using a static member import should be avoided - org.checkstyle.autofix.recipe.avoidstaticimport.collisionsupport.InputCollisionSupport.List.ITEM.'
import static org.checkstyle.autofix.recipe.avoidstaticimport.collisionsupport.InputCollisionSupport.List.ITEM;
// violation below 'Using a static member import should be avoided - org.checkstyle.autofix.recipe.avoidstaticimport.nestedsupport.InputNestedSupport.Inner2.INNER2_CONST.'
import static org.checkstyle.autofix.recipe.avoidstaticimport.nestedsupport.InputNestedSupport.Inner2.INNER2_CONST;

import org.checkstyle.autofix.recipe.avoidstaticimport.nestedsupport.InputNestedSupport;

import java.util.List;

public class InputSimpleNameCollision {

    String unrelatedScope() {
        final String Box = "";
        return Box;
    }

    int useMembers() {
        final int qualified = InputNestedSupport.Inner.VALUE;
        final int alt = ALT_VALUE;
        final int firstInner2 = ALT_INNER2;
        final int secondInner2 = INNER2_CONST;
        final int held = hold();
        final int item = ITEM;
        final int box = BOX_CONST;
        return qualified + alt + firstInner2 + secondInner2 + held + item + box;
    }

    public static class Holder {

    }

}
