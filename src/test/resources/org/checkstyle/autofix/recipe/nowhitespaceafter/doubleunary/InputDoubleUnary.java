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

class InputDoubleUnary {
    public void doubleUnary(int a, boolean flag, int[] arr) {
        int a1 = - -a; // violation ''-' is followed by whitespace.'
        int a2 = + +a; // violation 'is followed by whitespace.'
        int a3 = - --a; // violation ''-' is followed by whitespace.'
        int a4 = + ++a; // violation 'is followed by whitespace.'
        int a5 = - -1; // violation ''-' is followed by whitespace.'
        int a6 = - +a; // violation ''-' is followed by whitespace.'
        int a7 = + -a; // violation 'is followed by whitespace.'
        boolean b1 = ! !flag; // violation ''!' is followed by whitespace.'
        int a8 = ~ ~a; // violation ''~' is followed by whitespace.'
        int a10 = + +1; // violation 'is followed by whitespace.'
        int a9 = - a; // violation ''-' is followed by whitespace.'
        int a11 = - -value(); // violation ''-' is followed by whitespace.'
        int a12 = - -arr[0]; // violation ''-' is followed by whitespace.'
        int a13 = - -a++; // violation ''-' is followed by whitespace.'
        int a14 = + -1; // violation 'is followed by whitespace.'
        int a15 = - +1; // violation ''-' is followed by whitespace.'
        double d1 = - -1.0; // violation ''-' is followed by whitespace.'
        double d2 = + +1.0; // violation 'is followed by whitespace.'
        long l1 = - -1L; // violation ''-' is followed by whitespace.'
        long l2 = + +1L; // violation 'is followed by whitespace.'
        int a18 = + 1; // violation 'is followed by whitespace.'
        double d3 = - 1.0; // violation ''-' is followed by whitespace.'
        int a16 = - /* keep */ -a; // violation ''-' is followed by whitespace.'
        int b2 = - - a; // violation ''-' is followed by whitespace.'
        // violation above ''-' is followed by whitespace.'
        int b3 = + + a; // violation 'is followed by whitespace.'
        // violation above 'is followed by whitespace.'
    }

    public int value() {
        return 1;
    }
}
