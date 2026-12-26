/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.annotation.MissingOverrideCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.missingoverride.overridecasesix;

public class OutputOverrideCaseSix {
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
        @Deprecated // comment before modifier
        @Override
        public void m1() {}

        /** {@inheritDoc} */
        @Deprecated // comment before type parameter
        @Override
        <T> void m2(T val) {}

        /** {@inheritDoc} */
        @Deprecated // comment before return type
        @Override
        void m3() {}

        /** {@inheritDoc} */
        @Deprecated /* block comment */
        @Override
        public void m4() {}

        /** {@inheritDoc} */
        @Deprecated
        // comment on its own line
        @Override
        public void m5() {}

        /** {@inheritDoc} */
        @Deprecated
        @Override
        public void m6() {}

        /** {@inheritDoc} */
        @Deprecated // inline comment
        // standalone comment
        @Override
        public void m7() {}
    }
}
