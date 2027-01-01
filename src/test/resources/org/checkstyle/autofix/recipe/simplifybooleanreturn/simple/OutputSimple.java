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

public class OutputSimple {

    private final Predicate<String> lambda = text -> {
        return text.isEmpty();
    };

    public boolean withBraces(int age) {
        return age >= 18;
    }

    public boolean withoutBraces(boolean first, boolean second) {
        // comment above the statement is kept
        return first && second;
    }

    public boolean multiLineCondition(boolean first, boolean second) {
        return first // comment inside the condition is kept
                || second;
    }

    public boolean commentMarkerInString(String link) {
        return link.startsWith("http://");
    }

    public boolean elseIf(int age) {
        if (age < 0) {
            throw new IllegalArgumentException();
        }
        else return age >= 18;
    }

    public boolean nested(boolean first, boolean second) {
        if (first) {
            return second;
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
