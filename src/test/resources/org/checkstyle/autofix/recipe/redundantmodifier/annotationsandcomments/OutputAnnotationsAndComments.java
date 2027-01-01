/*xml
<module name="Checker">
  <module name="com.puppycrawl.tools.checkstyle.filters.SuppressionSingleFilter">
    <property name="checks" value="RedundantModifier"/>
    <property name="files" value="OutputAnnotationsAndComments\.java"/>
  </module>
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.modifier.RedundantModifierCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.redundantmodifier.annotationsandcomments;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

public interface OutputAnnotationsAndComments {

    @Target(ElementType.TYPE_USE)
    @interface Mark {
    }

    @Deprecated
    int onPreviousLine();

    @Deprecated int onSameLine();

    @Mark String typeAnnotation();

    @Mark String FIELD = "a";

    @Deprecated <T> T typeParameters();

    @Deprecated enum Kind {
        ONE;

        @Deprecated Kind() {
        }
    }

    @Deprecated abstract int betweenModifiers();

    /* first */ /* second */ /* third */ int comments();

    int plain();
    // kept
        int lineComment();
}
