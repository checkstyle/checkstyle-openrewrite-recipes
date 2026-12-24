/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.modifier.RedundantModifierCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.redundantmodifier.enumsandrecords;

public enum InputEnumsAndRecords {

    FIRST {
        @Override
        public final int number() { // violation 'Redundant 'final' modifier.'
            return 1;
        }
    },
    SECOND;

    private InputEnumsAndRecords() { // violation 'Redundant 'private' modifier.'
    }

    public int number() {
        return 2;
    }

    public static final int total() { // violation 'Redundant 'final' modifier.'
        return 3;
    }

    static enum Nested { // violation 'Redundant 'static' modifier.'
        ONLY,
    }

    private static final record Point(int left, int top) {
        // 2 violations above:
        //   'Redundant 'static' modifier.'
        //   'Redundant 'final' modifier.'
    }
}
