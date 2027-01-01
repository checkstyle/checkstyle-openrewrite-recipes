/*xml
<module name="Checker">
  <module name="com.puppycrawl.tools.checkstyle.filters.SuppressionXpathSingleFilter">
    <property name="checks" value="SimplifyBooleanReturn"/>
    <property name="query" value="//METHOD_DEF[./IDENT[@text='suppressed']]//LITERAL_IF"/>
  </module>
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.SimplifyBooleanReturnCheck"/>
  </module>
</module>

*/

package org.checkstyle.autofix.recipe.simplifybooleanreturn.simple;

import java.util.function.Predicate;

public class InputSimple {

    // violation 2 lines below 'Conditional logic can be removed.'
    private final Predicate<String> lambda = text -> {
        if (text.isEmpty()) {
            return true;
        }
        else {
            return false;
        }
    };

    public boolean withBraces(int age) {
        // violation below 'Conditional logic can be removed.'
        if (age >= 18) {
            return true;
        }
        else {
            return false;
        }
    }

    public boolean withoutBraces(boolean first, boolean second) {
        // comment above the statement is kept
        // violation below 'Conditional logic can be removed.'
        if (first && second)
            return true;
        else
            return false;
    }

    public boolean multiLineCondition(boolean first, boolean second) {
        // violation below 'Conditional logic can be removed.'
        if (first // comment inside the condition is kept
                || second) {
            return true;
        }
        else {
            return false;
        }
    }

    public boolean commentMarkerInString(String link) {
        // violation below 'Conditional logic can be removed.'
        if (link.startsWith("http://")) {
            return true;
        }
        else {
            return false;
        }
    }

    public boolean elseIf(int age) {
        if (age < 0) {
            throw new IllegalArgumentException();
            // violation 2 lines below 'Conditional logic can be removed.'
        }
        else if (age >= 18) {
            return true;
        }
        else {
            return false;
        }
    }

    public boolean nested(boolean first, boolean second) {
        if (first) {
            // violation below 'Conditional logic can be removed.'
            if (second) {
                return true;
            }
            else {
                return false;
            }
        }
        else {
            return false;
        }
    }

    public boolean suppressed(boolean first) {
        if (first) {
            return true;
        }
        else {
            return false;
        }
    }

    public boolean noViolation(boolean first) {
        if (first) {
            return true;
        }
        return false;
    }

}
