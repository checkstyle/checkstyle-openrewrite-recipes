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

public class UnnecessaryNullCheckWithInstanceOfTest extends AbstractRecipeTestSupport {

    public UnnecessaryNullCheckWithInstanceOfTest() {
    }

    @Override
    protected String getSubpackage() {
        return "unnecessarynullcheckwithinstanceof";
    }

    @Test
    public void checkDescription() {
        final UnnecessaryNullCheckWithInstanceOf recipe =
            new UnnecessaryNullCheckWithInstanceOf();

        final String expectedDescription =
            "Remove the null check that is unnecessary because of an `instanceof` "
                + "with the same variable.";

        Assertions.assertEquals(expectedDescription, recipe.getDescription(),
                "Invalid description");
    }

    @Test
    public void checkDisplayName() {
        final UnnecessaryNullCheckWithInstanceOf recipe =
            new UnnecessaryNullCheckWithInstanceOf();

        Assertions.assertEquals("UnnecessaryNullCheckWithInstanceOf recipe",
                recipe.getDisplayName(), "Invalid display name");
    }

    @RecipeTest
    void removedNullCheck(ReportParser parser) throws Exception {
        verify(parser, "RemovedNullCheck");
    }

    @RecipeTest
    void requiredNullCheck(ReportParser parser) throws Exception {
        verify(parser, "RequiredNullCheck");
    }

    @RecipeTest
    void comments(ReportParser parser) throws Exception {
        verify(parser, "Comments");
    }

}
