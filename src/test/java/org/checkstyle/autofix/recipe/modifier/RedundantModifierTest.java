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

package org.checkstyle.autofix.recipe.modifier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.checkstyle.autofix.parser.ReportParser;
import org.checkstyle.autofix.recipe.AbstractRecipeTestSupport;
import org.checkstyle.autofix.recipe.RecipeTest;
import org.junit.jupiter.api.Test;

public class RedundantModifierTest extends AbstractRecipeTestSupport {

    public RedundantModifierTest() {
    }

    @Override
    protected String getSubpackage() {
        return "redundantmodifier";
    }

    @Test
    public void checkDescription() {
        final RedundantModifier recipe = new RedundantModifier();

        final String expectedDescription = "Removes redundant modifiers.";

        assertEquals(expectedDescription, recipe.getDescription(),
                "Invalid description");
    }

    @Test
    public void checkDisplayName() {
        final RedundantModifier recipe = new RedundantModifier();

        final String expectedDisplayName = "RedundantModifier recipe";

        assertEquals(expectedDisplayName, recipe.getDisplayName(),
                "Invalid display name");
    }

    @RecipeTest
    void interfaceMembers(ReportParser parser) throws Exception {
        verify(parser, "InterfaceMembers");
    }

    @RecipeTest
    void classes(ReportParser parser) throws Exception {
        verify(parser, "Classes");
    }

    @RecipeTest
    void publicConstructors(ReportParser parser) throws Exception {
        verify(parser, "PublicConstructors");
    }

    @RecipeTest
    void enumsAndRecords(ReportParser parser) throws Exception {
        verify(parser, "EnumsAndRecords");
    }

    @RecipeTest
    void annotationsAndComments(ReportParser parser) throws Exception {
        verify(parser, "AnnotationsAndComments");
    }

}
