///////////////////////////////////////////////////////////////////////////////////////////////
// checkstyle-openrewrite-recipes: Automatically fix Checkstyle violations with OpenRewrite.
// Copyright (C) 2026 The Checkstyle OpenRewrite Recipes Authors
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

import static com.google.common.truth.Truth.assertWithMessage;

import org.checkstyle.autofix.parser.ReportParser;
import org.checkstyle.autofix.recipe.AbstractRecipeTestSupport;
import org.checkstyle.autofix.recipe.RecipeTest;
import org.junit.jupiter.api.Test;

public class NoArrayTrailingCommaTest extends AbstractRecipeTestSupport {

    public NoArrayTrailingCommaTest() {
    }

    @Override
    protected String getSubpackage() {
        return "noarraytrailingcomma";
    }

    @Test
    public void checkDescription() {
        final NoArrayTrailingComma recipe =
            new NoArrayTrailingComma();

        final String expectedDescription =
            "Remove trailing comma from array initializers"
                + " to satisfy the NoArrayTrailingComma check.";

        assertWithMessage("Invalid description")
            .that(recipe.getDescription())
            .isEqualTo(expectedDescription);
    }

    @Test
    public void checkDisplayName() {
        final NoArrayTrailingComma recipe =
            new NoArrayTrailingComma();

        final String expectedDisplayName =
            "NoArrayTrailingComma recipe";

        assertWithMessage("Invalid display name")
            .that(recipe.getDisplayName())
            .isEqualTo(expectedDisplayName);
    }

    @RecipeTest
    void simpleArrays(ReportParser parser) throws Exception {
        verify(parser, "SimpleArrays");
    }

    @RecipeTest
    void nestedArrays(ReportParser parser) throws Exception {
        verify(parser, "NestedArrays");
    }

    @RecipeTest
    void comments(ReportParser parser) throws Exception {
        verify(parser, "Comments");
    }

    @RecipeTest
    void noViolation(ReportParser parser) throws Exception {
        verify(parser, "NoViolation");
    }

    @RecipeTest
    void suppressed(ReportParser parser) throws Exception {
        verify(parser, "Suppressed");
    }

}
