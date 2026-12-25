/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.imports.AvoidStaticImportCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.avoidstaticimport.simplenamecollision;

import org.checkstyle.autofix.recipe.avoidstaticimport.collisionsupport.InputCollisionSupport.Box;
import org.checkstyle.autofix.recipe.avoidstaticimport.collisionsupport.InputCollisionSupport.Inner;
import org.checkstyle.autofix.recipe.avoidstaticimport.collisionsupport.InputCollisionSupport.Inner2;
import org.checkstyle.autofix.recipe.avoidstaticimport.nestedsupport.InputNestedSupport;

import java.util.List;

public class OutputSimpleNameCollision {

    String unrelatedScope() {
        final String Box = "";
        return Box;
    }

    int useMembers() {
        final int qualified = InputNestedSupport.Inner.VALUE;
        final int alt = Inner.ALT_VALUE;
        final int firstInner2 = Inner2.ALT_INNER2;
        final int secondInner2 = org.checkstyle.autofix.recipe.avoidstaticimport.nestedsupport.InputNestedSupport.Inner2.INNER2_CONST;
        final int held = org.checkstyle.autofix.recipe.avoidstaticimport.collisionsupport.InputCollisionSupport.Holder.hold();
        final int item = org.checkstyle.autofix.recipe.avoidstaticimport.collisionsupport.InputCollisionSupport.List.ITEM;
        final int box = Box.BOX_CONST;
        return qualified + alt + firstInner2 + secondInner2 + held + item + box;
    }

    public static class Holder {

    }

}
