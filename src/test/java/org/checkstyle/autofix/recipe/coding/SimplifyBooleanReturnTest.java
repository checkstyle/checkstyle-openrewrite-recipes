///////////////////////////////////////////////////////////////////////////////////////////////
// checkstyle-openrewrite-recipes: Automatically fix Checkstyle violations with OpenRewrite.
// Copyright (C) 2027 The Checkstyle OpenRewrite Recipes Authors
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.
///////////////////////////////////////////////////////////////////////////////////////////////

package org.checkstyle.autofix.recipe.coding;

import org.checkstyle.autofix.parser.ReportParser;
import org.checkstyle.autofix.recipe.AbstractRecipeTestSupport;
import org.checkstyle.autofix.recipe.RecipeTest;
import org.junit.jupiter.api.Assertions;

public class SimplifyBooleanReturnTest extends AbstractRecipeTestSupport {

    public SimplifyBooleanReturnTest() {
    }

    @Override
    protected String getSubpackage() {
        return "simplifybooleanreturn";
    }

    @RecipeTest
    public void checkDescription(ReportParser parser) {
        final SimplifyBooleanReturn recipe = new SimplifyBooleanReturn();
        final String expectedDescription =
            "Replaces if-else statements that only return boolean literals "
                + "with a return of the condition.";
        Assertions.assertEquals(expectedDescription,
                recipe.getDescription(), "Invalid description");
    }

    @RecipeTest
    public void checkDisplayName(ReportParser parser) {
        final SimplifyBooleanReturn recipe = new SimplifyBooleanReturn();
        final String expectedDisplayName = "SimplifyBooleanReturn recipe";
        Assertions.assertEquals(expectedDisplayName,
                recipe.getDisplayName(), "Invalid display name");
    }

    @RecipeTest
    void simple(ReportParser parser) throws Exception {
        verify(parser, "Simple");
    }

    @RecipeTest
    void negation(ReportParser parser) throws Exception {
        verify(parser, "Negation");
    }

    @RecipeTest
    void yieldStatement(ReportParser parser) throws Exception {
        verify(parser, "YieldStatement");
    }

    @RecipeTest
    void leftUnchanged(ReportParser parser) throws Exception {
        verify(parser, "LeftUnchanged");
    }

    @RecipeTest
    void doubleNegation(ReportParser parser) throws Exception {
        verify(parser, "DoubleNegation");
    }

    @RecipeTest
    void nullableCondition(ReportParser parser) throws Exception {
        verify(parser, "NullableCondition");
    }

    @RecipeTest
    void primitiveReturnType(ReportParser parser) throws Exception {
        verify(parser, "PrimitiveReturnType");
    }

    @RecipeTest
    void tabIndentation(ReportParser parser) throws Exception {
        verify(parser, "TabIndentation");
    }

    @RecipeTest
    void withUnnecessaryParentheses(ReportParser parser) throws Exception {
        verify(parser, "WithUnnecessaryParentheses");
    }

}
