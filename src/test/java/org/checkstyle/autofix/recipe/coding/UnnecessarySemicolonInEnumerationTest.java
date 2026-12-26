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

import org.checkstyle.autofix.parser.ReportParser;
import org.checkstyle.autofix.recipe.AbstractRecipeTestSupport;
import org.checkstyle.autofix.recipe.RecipeTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class UnnecessarySemicolonInEnumerationTest extends AbstractRecipeTestSupport {

    public UnnecessarySemicolonInEnumerationTest() {
    }

    @Override
    protected String getSubpackage() {
        return "unnecessarysemicoloninenumeration";
    }

    @Test
    public void checkDescription() {
        final UnnecessarySemicolonInEnumeration recipe = new UnnecessarySemicolonInEnumeration();

        Assertions.assertEquals("Remove unnecessary semicolons from enum definitions.",
                recipe.getDescription(), "Invalid description");
    }

    @Test
    public void checkDisplayName() {
        final UnnecessarySemicolonInEnumeration recipe = new UnnecessarySemicolonInEnumeration();

        Assertions.assertEquals("UnnecessarySemicolonInEnumeration recipe",
                recipe.getDisplayName(), "Invalid display name");
    }

    @RecipeTest
    void onlyConstants(ReportParser parser) throws Exception {
        verify(parser, "OnlyConstants");
    }

    @RecipeTest
    void withMembers(ReportParser parser) throws Exception {
        verify(parser, "WithMembers");
    }

    @RecipeTest
    void comments(ReportParser parser) throws Exception {
        verify(parser, "Comments");
    }

    @RecipeTest
    void suppressed(ReportParser parser) throws Exception {
        verify(parser, "Suppressed");
    }

}
