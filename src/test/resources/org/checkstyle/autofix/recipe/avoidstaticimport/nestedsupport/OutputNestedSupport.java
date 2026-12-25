/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.imports.AvoidStaticImportCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.avoidstaticimport.nestedsupport;

public class OutputNestedSupport {

    public static final int BASE_CONST = 7;
    public static final String LABEL = "abc";
    public int instanceField = 3;

    public int instanceMethod() {
        return instanceField;
    }

    public static class Inner {

        public static final int VALUE = 42;

        public static String echo(String text) {
            return text;
        }

    }

    public static class Inner2 {

        public static final int INNER2_CONST = 9;

    }

}
