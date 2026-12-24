/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.annotation.MissingOverrideCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.missingoverride.overridetypeparameters;

public class InputOverrideTypeParameters {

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
        @Deprecated // violation 'include.*@java.lang.Override.*when.*'@inheritDoc''
        <T> void second(T val) {
        }

        /**
         * {@inheritDoc}
         */
        @Deprecated // violation 'include.*@java.lang.Override.*when.*'@inheritDoc''
        @SuppressWarnings("unchecked")
        <T> void third(T val) {
        }

        /**
         * {@inheritDoc}
         */
        @Deprecated <T> T getValue(T value) { // violation 'include.*@java.lang.Override.*when.*'@inheritDoc''
            return value;
        }
    }
}
