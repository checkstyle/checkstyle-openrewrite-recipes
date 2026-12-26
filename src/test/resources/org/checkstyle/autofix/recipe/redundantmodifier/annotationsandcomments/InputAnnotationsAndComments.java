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

public interface InputAnnotationsAndComments {

    @Target(ElementType.TYPE_USE)
    @interface Mark {
    }

    @Deprecated
    public int onPreviousLine(); // violation 'Redundant 'public' modifier.'

    @Deprecated public int onSameLine(); // violation 'Redundant 'public' modifier.'

    public @Mark String typeAnnotation(); // violation 'Redundant 'public' modifier.'

    public static final @Mark String FIELD = "a";
    // 3 violations above:
    //   'Redundant 'public' modifier.'
    //   'Redundant 'static' modifier.'
    //   'Redundant 'final' modifier.'

    public @Deprecated <T> T typeParameters(); // violation 'Redundant 'public' modifier.'

    public @Deprecated enum Kind { // violation 'Redundant 'public' modifier.'
        ONE;

        private @Deprecated Kind() { // violation 'Redundant 'private' modifier.'
        }
    }

    public @Deprecated abstract int betweenModifiers();
    // 2 violations above:
    //   'Redundant 'public' modifier.'
    //   'Redundant 'abstract' modifier.'

    /* first */ public /* second */ abstract /* third */ int comments();
    // 2 violations above:
    //   'Redundant 'public' modifier.'
    //   'Redundant 'abstract' modifier.'

    int plain();
    // violation below 'Redundant 'public' modifier.'
    public // kept
        int lineComment();
}
