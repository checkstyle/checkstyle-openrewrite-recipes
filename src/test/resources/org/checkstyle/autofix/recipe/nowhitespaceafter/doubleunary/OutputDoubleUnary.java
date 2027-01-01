/*xml
  <module name="Checker">
    <module name="TreeWalker">
      <module name="com.puppycrawl.tools.checkstyle.checks.whitespace.NoWhitespaceAfterCheck">
        <property name="tokens" value="INC, DEC, UNARY_MINUS, UNARY_PLUS, BNOT, LNOT"/>
      </module>
    </module>
  </module>
*/
package org.checkstyle.autofix.recipe.nowhitespaceafter.doubleunary;

class OutputDoubleUnary {
    public void doubleUnary(int a, boolean flag, int[] arr) {
        int a1 = -(-a);
        int a2 = +(+a);
        int a3 = -(--a);
        int a4 = +(++a);
        int a5 = -(-1);
        int a6 = -+a;
        int a7 = +-a;
        boolean b1 = !!flag;
        int a8 = ~~a;
        int a10 = +(+1);
        int a9 = -a;
        int a11 = -(-value());
        int a12 = -(-arr[0]);
        int a13 = -(-a++);
        int a14 = +-1;
        int a15 = -+1;
        double d1 = -(-1.0);
        double d2 = +(+1.0);
        long l1 = -(-1L);
        long l2 = +(+1L);
        int a18 = +1;
        double d3 = -1.0;
        int a16 = -(/* keep */ -a);
        int b2 = -(-a);
        int b3 = +(+a);
    }

    public int value() {
        return 1;
    }
}
