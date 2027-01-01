/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.imports.AvoidStaticImportCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.avoidstaticimport.collisionsupport;

public class OutputCollisionSupport {

    public static class Inner {

        public static final int ALT_VALUE = 10;

    }

    public static class Inner2 {

        public static final int ALT_INNER2 = 20;

    }

    public static class Holder {

        public static int hold() {
            return 30;
        }

    }

    public static class Box {

        public static final int BOX_CONST = 40;

    }

    public static class List {

        public static final int ITEM = 50;

    }

}
