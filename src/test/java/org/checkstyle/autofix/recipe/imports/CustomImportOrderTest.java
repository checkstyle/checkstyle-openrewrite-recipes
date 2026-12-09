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

package org.checkstyle.autofix.recipe.imports;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Map;

import org.checkstyle.autofix.CheckFullName;
import org.checkstyle.autofix.parser.CheckConfiguration;
import org.checkstyle.autofix.parser.ReportParser;
import org.checkstyle.autofix.recipe.AbstractRecipeTestSupport;
import org.checkstyle.autofix.recipe.RecipeTest;
import org.junit.jupiter.api.Test;

public class CustomImportOrderTest extends AbstractRecipeTestSupport {

    public CustomImportOrderTest() {
    }

    @Override
    protected String getSubpackage() {
        return "customimportorder";
    }

    @Test
    public void checkDescription() {
        final CustomImportOrder recipe = new CustomImportOrder(null);
        final String expectedDescription =
                "Orders and groups import declarations according to CustomImportOrder rules.";

        assertEquals(expectedDescription, recipe.getDescription(), "Invalid description");
    }

    @Test
    public void checkDisplayName() {
        final CustomImportOrder recipe = new CustomImportOrder(null);
        final String expectedDisplayName = "CustomImportOrder recipe";

        assertEquals(expectedDisplayName, recipe.getDisplayName(), "Invalid display name");
    }

    @Test
    public void checkInvalidRuleThrowsException() {
        final CheckConfiguration config = new CheckConfiguration(
                CheckFullName.CUSTOM_IMPORT_ORDER,
                Map.of(),
                Map.of("customImportOrderRules", "INVALID_RULE"));
        final CustomImportOrder recipe = new CustomImportOrder(config);

        final IllegalStateException exception = assertThrows(IllegalStateException.class,
                recipe::getVisitor);

        assertTrue(exception.getMessage().contains("INVALID_RULE"),
                "Unexpected exception message");
    }

    @RecipeTest
    void defaultConfig(ReportParser parser) throws Exception {
        verify(parser, "DefaultConfig");
    }

    @RecipeTest
    void standardGroups(ReportParser parser) throws Exception {
        verify(parser, "StandardGroups");
    }

    @RecipeTest
    void samePackage(ReportParser parser) throws Exception {
        verify(parser, "SamePackage");
    }

    @RecipeTest
    void samePackageOverflow(ReportParser parser) throws Exception {
        verify(parser, "SamePackageOverflow");
    }

    @RecipeTest
    void samePackagePrefix(ReportParser parser) throws Exception {
        verify(parser, "SamePackagePrefix");
    }

    @RecipeTest
    void separateLineFalse(ReportParser parser) throws Exception {
        verify(parser, "SeparateLineFalse");
    }

    @RecipeTest
    void bestMatchAndNonGroup(ReportParser parser) throws Exception {
        verify(parser, "BestMatchAndNonGroup");
    }

    @RecipeTest
    void killMutation(ReportParser parser) throws Exception {
        verify(parser, "KillMutation");
    }

    @RecipeTest
    void defaultPackage(ReportParser parser) throws Exception {
        verify(parser, "DefaultPackage");
    }

    @RecipeTest
    void noViolation(ReportParser parser) throws Exception {
        verify(parser, "NoViolation");
    }

    @RecipeTest
    void multiRegexMatch(ReportParser parser) throws Exception {
        verify(parser, "MultiRegexMatch");
    }

    @RecipeTest
    void leadingComment(ReportParser parser) throws Exception {
        verify(parser, "LeadingComment");
    }

    @RecipeTest
    void firstImportComment(ReportParser parser) throws Exception {
        verify(parser, "FirstImportComment");
    }

}
