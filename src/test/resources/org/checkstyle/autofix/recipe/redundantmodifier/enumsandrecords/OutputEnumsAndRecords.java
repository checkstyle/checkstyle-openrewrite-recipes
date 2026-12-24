/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.modifier.RedundantModifierCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.redundantmodifier.enumsandrecords;

public enum OutputEnumsAndRecords {

    FIRST {
        @Override
        public int number() {
            return 1;
        }
    },
    SECOND;

    OutputEnumsAndRecords() {
    }

    public int number() {
        return 2;
    }

    public static int total() {
        return 3;
    }

    enum Nested {
        ONLY,
    }

    private record Point(int left, int top) {
    }
}
