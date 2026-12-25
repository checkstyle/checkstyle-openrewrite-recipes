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

package org.checkstyle.autofix.recipe.whitespace;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.checkstyle.autofix.parser.ReportParser;
import org.checkstyle.autofix.recipe.AbstractRecipeTestSupport;
import org.checkstyle.autofix.recipe.RecipeTest;
import org.junit.jupiter.api.Test;

public class TypecastParenPadTest extends AbstractRecipeTestSupport {

    public TypecastParenPadTest() {
    }

    @Override
    protected String getSubpackage() {
        return "typecastparenpad";
    }

    @Test
    public void checkDescription() {
        final TypecastParenPad recipe = new TypecastParenPad(null);

        assertEquals("Fixes padding inside type cast parentheses.",
                recipe.getDescription(), "Invalid description");
    }

    @Test
    public void checkDisplayName() {
        final TypecastParenPad recipe = new TypecastParenPad(null);

        assertEquals("TypecastParenPad recipe",
                recipe.getDisplayName(), "Invalid display name");
    }

    @RecipeTest
    void noSpaceOption(ReportParser parser) throws Exception {
        verify(parser, "NoSpaceOption");
    }

    @RecipeTest
    void spaceOption(ReportParser parser) throws Exception {
        verify(parser, "SpaceOption");
    }

    @RecipeTest
    void nestedCast(ReportParser parser) throws Exception {
        verify(parser, "NestedCast");
    }

    @RecipeTest
    void comments(ReportParser parser) throws Exception {
        verify(parser, "Comments");
    }

    @RecipeTest
    void spaceOptionComments(ReportParser parser) throws Exception {
        verify(parser, "SpaceOptionComments");
    }

    @RecipeTest
    void multiLine(ReportParser parser) throws Exception {
        verify(parser, "MultiLine");
    }

    @RecipeTest
    void noViolation(ReportParser parser) throws Exception {
        verify(parser, "NoViolation");
    }

}
