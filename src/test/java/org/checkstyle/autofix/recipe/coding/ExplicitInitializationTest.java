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
import org.junit.jupiter.api.Test;

public class ExplicitInitializationTest extends AbstractRecipeTestSupport {

    public ExplicitInitializationTest() {
    }

    @Test
    public void checkDisplayName() {
        final ExplicitInitialization recipe = new ExplicitInitialization();

        final String expectedDisplayName =
                "ExplicitInitialization recipe";

        Assertions.assertEquals(expectedDisplayName, recipe.getDisplayName(),
                "Invalid display name");
    }

    @Test
    public void checkDescription() {
        final ExplicitInitialization recipe = new ExplicitInitialization();

        final String expectedDescription =
                "Removes explicit initialization of fields to their default values.";

        Assertions.assertEquals(expectedDescription, recipe.getDescription(),
                "Invalid description");
    }

    @Override
    protected String getSubpackage() {
        return "explicitinitialization";
    }

    @RecipeTest
    void primitives(ReportParser parser) throws Exception {
        verify(parser, "Primitives");
    }

    @RecipeTest
    void edgeCases(ReportParser parser) throws Exception {
        verify(parser, "EdgeCases");
    }

    @RecipeTest
    void nested(ReportParser parser) throws Exception {
        verify(parser, "Nested");
    }

    @RecipeTest
    void superclass(ReportParser parser) throws Exception {
        verify(parser, "Superclass");
    }

    @RecipeTest
    void comments(ReportParser parser) throws Exception {
        verify(parser, "Comments");
    }

}
