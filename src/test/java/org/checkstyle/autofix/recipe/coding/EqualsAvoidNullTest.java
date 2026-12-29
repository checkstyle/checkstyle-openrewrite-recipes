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

public class EqualsAvoidNullTest extends AbstractRecipeTestSupport {

    public EqualsAvoidNullTest() {
    }

    @Test
    public void checkDisplayName() {
        final EqualsAvoidNull recipe = new EqualsAvoidNull();

        Assertions.assertEquals("EqualsAvoidNull recipe", recipe.getDisplayName(),
                "Invalid display name");
    }

    @Test
    public void checkDescription() {
        final EqualsAvoidNull recipe = new EqualsAvoidNull();

        Assertions.assertEquals("Moves string literals to the left side of equals comparisons.",
                recipe.getDescription(), "Invalid description");
    }

    @Override
    protected String getSubpackage() {
        return "equalsavoidnull";
    }

    @RecipeTest
    void literals(ReportParser parser) throws Exception {
        verify(parser, "Literals");
    }

    @RecipeTest
    void edgeCases(ReportParser parser) throws Exception {
        verify(parser, "EdgeCases");
    }

}
