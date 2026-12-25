/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.annotation.MissingOverrideCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.missingoverride.overridetypeparameters;

public class OutputOverrideTypeParameters {

    static class Parent {
        <T> void second(T val) {
        }

        <T> void third(T val) {
        }

        <T> T getValue(T value) {
            return value;
        }
    }

    static class Child extends Parent {

        /**
         * {@inheritDoc}
         */
        @Deprecated
        @Override
        <T> void second(T val) {
        }

        /**
         * {@inheritDoc}
         */
        @Deprecated
        @SuppressWarnings("unchecked")
        @Override
        <T> void third(T val) {
        }

        /**
         * {@inheritDoc}
         */
        @Deprecated
        @Override
        <T> T getValue(T value) {
            return value;
        }
    }
}
