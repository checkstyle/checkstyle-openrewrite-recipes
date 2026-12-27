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

package org.checkstyle.autofix.recipe.misc;

import org.checkstyle.autofix.parser.ReportParser;
import org.checkstyle.autofix.recipe.AbstractRecipeTestSupport;
import org.checkstyle.autofix.recipe.RecipeTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NumericalPrefixesInfixesSuffixesCharacterCaseTest extends AbstractRecipeTestSupport {

    public NumericalPrefixesInfixesSuffixesCharacterCaseTest() {
    }

    @Override
    protected String getSubpackage() {
        return "numericalprefixesinfixessuffixescharactercase";
    }

    @Test
    public void checkDescription() {
        final NumericalPrefixesInfixesSuffixesCharacterCase recipe =
            new NumericalPrefixesInfixesSuffixesCharacterCase();
        final String expectedDescription = "Replace Uppercase numerical prefixes, infixes "
                + "and suffixes with lowercase literals to improve readability.";
        Assertions.assertEquals(expectedDescription,
                recipe.getDescription(), "Invalid description");
    }

    @Test
    public void checkDisplayName() {
        final NumericalPrefixesInfixesSuffixesCharacterCase recipe =
            new NumericalPrefixesInfixesSuffixesCharacterCase();
        final String expectedDisplayName = "NumericalPrefixesInfixesSuffixesCharacterCase Recipe";
        Assertions.assertEquals(expectedDisplayName,
                recipe.getDisplayName(), "Invalid display name");
    }

    @RecipeTest
    void numericalPrefixesInfixesSuffixesCharacterCase(ReportParser parser) throws Exception {
        verify(parser, "NumericalCharacterCase");
    }

    @RecipeTest
    void numericalPrefixesInfixesSuffixesCharacterCaseTwo(ReportParser parser) throws Exception {
        verify(parser, "NumericalCharacterCaseTwo");
    }

    @RecipeTest
    void numericalPrefixesInfixesSuffixesCharacterCaseThree(ReportParser parser) throws Exception {
        verify(parser, "NumericalCharacterCaseThree");
    }

    @RecipeTest
    void numericalPrefixesInfixesSuffixesCharacterCaseFour(ReportParser parser) throws Exception {
        verify(parser, "NumericalCharacterCase", "NumericalCharacterCaseFour");
    }

    @RecipeTest
    void killMutation(ReportParser parser) throws Exception {
        verify(parser, "KillMutation");
    }

}
