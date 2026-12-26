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

package org.checkstyle.autofix.recipe.annotation;

import org.checkstyle.autofix.parser.ReportParser;
import org.checkstyle.autofix.recipe.AbstractRecipeTestSupport;
import org.checkstyle.autofix.recipe.RecipeTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MissingOverrideTest extends AbstractRecipeTestSupport {

    public MissingOverrideTest() {
    }

    @Override
    protected String getSubpackage() {
        return "missingoverride";
    }

    @Test
    public void checkDescription() {
        final MissingOverride recipe = new MissingOverride();
        final String expectedDescription = "Add @Override annotation to methods "
                + "that override a method from a superclass or interface.";
        Assertions.assertEquals(expectedDescription,
                recipe.getDescription(), "Invalid description");
    }

    @Test
    public void checkDisplayName() {
        final MissingOverride recipe = new MissingOverride();
        final String expectedDisplayName = "Missing Override annotation";
        Assertions.assertEquals(expectedDisplayName,
                recipe.getDisplayName(), "Invalid display name");
    }

    @RecipeTest
    void testMissingOverrideCaseOne(ReportParser parser) throws Exception {
        verify(parser, "OverrideCase");
    }

    @RecipeTest
    void testMissingOverrideCaseTwo(ReportParser parser) throws Exception {
        verify(parser, "OverrideCaseTwo");
    }

    @RecipeTest
    void testMissingOverrideCaseThree(ReportParser parser) throws Exception {
        verify(parser, "OverrideCaseThree");
    }

    @RecipeTest
    void testMissingOverrideCaseFour(ReportParser parser) throws Exception {
        verify(parser, "OverrideCaseFour", "OverrideCaseFive");
    }

    @RecipeTest
    void testCommentsBeforeMethodHeader(ReportParser parser) throws Exception {
        verify(parser, "OverrideCaseSix");
    }

    @RecipeTest
    void testKillMutation(ReportParser parser) throws Exception {
        verify(parser, "KillMutation");
    }

    @RecipeTest
    void testTypeParameters(ReportParser parser) throws Exception {
        verify(parser, "OverrideTypeParameters");
    }

}
