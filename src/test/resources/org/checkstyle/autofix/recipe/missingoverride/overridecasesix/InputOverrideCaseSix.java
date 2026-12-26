/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.annotation.MissingOverrideCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.missingoverride.overridecasesix;

public class InputOverrideCaseSix {
    static class Parent {
        public void m1() {}
        <T> void m2(T val) {}
        void m3() {}
        public void m4() {}
        public void m5() {}
        public void m6() {}
        public void m7() {}
    }

    static class Child extends Parent {
        /** {@inheritDoc} */
        // violation below 'include.*@java.lang.Override.*when.*'@inheritDoc''
        @Deprecated // comment before modifier
        public void m1() {}

        /** {@inheritDoc} */
        // violation below 'include.*@java.lang.Override.*when.*'@inheritDoc''
        @Deprecated // comment before type parameter
        <T> void m2(T val) {}

        /** {@inheritDoc} */
        // violation below 'include.*@java.lang.Override.*when.*'@inheritDoc''
        @Deprecated // comment before return type
        void m3() {}

        /** {@inheritDoc} */
        // violation below 'include.*@java.lang.Override.*when.*'@inheritDoc''
        @Deprecated /* block comment */ public void m4() {}

        /** {@inheritDoc} */
        // violation below 'include.*@java.lang.Override.*when.*'@inheritDoc''
        @Deprecated
        // comment on its own line
        public void m5() {}

        /** {@inheritDoc} */
        // violation below 'include.*@java.lang.Override.*when.*'@inheritDoc''
        @Deprecated
        public void m6() {}

        /** {@inheritDoc} */
        // violation below 'include.*@java.lang.Override.*when.*'@inheritDoc''
        @Deprecated // inline comment
        // standalone comment
        public void m7() {}
    }
}
