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

public class UnnecessarySemicolonAfterOuterTypeDeclarationTest
    extends AbstractRecipeTestSupport {

    public UnnecessarySemicolonAfterOuterTypeDeclarationTest() {
    }

    @Override
    protected String getSubpackage() {
        return "unnecessarysemicolonafteroutertypedeclaration";
    }

    @Override
    protected boolean allowNonWhitespaceInWhitespace() {
        return true;
    }

    @Test
    public void checkDescription() {
        final UnnecessarySemicolonAfterOuterTypeDeclaration recipe =
            new UnnecessarySemicolonAfterOuterTypeDeclaration();

        final String expectedDescription =
            "Remove unnecessary semicolons after outer type declarations.";

        Assertions.assertEquals(expectedDescription, recipe.getDescription(),
            "Invalid description");
    }

    @Test
    public void checkDisplayName() {
        final UnnecessarySemicolonAfterOuterTypeDeclaration recipe =
            new UnnecessarySemicolonAfterOuterTypeDeclaration();

        final String expectedDisplayName =
            "UnnecessarySemicolonAfterOuterTypeDeclaration recipe";

        Assertions.assertEquals(expectedDisplayName, recipe.getDisplayName(),
            "Invalid display name");
    }

    @RecipeTest
    void killMutations(ReportParser parser) throws Exception {
        verify(parser, "KillMutations");
    }

    @RecipeTest
    void simpleSemicolon(ReportParser parser) throws Exception {
        verify(parser, "SimpleSemicolon");
    }

    @RecipeTest
    void allTypes(ReportParser parser) throws Exception {
        verify(parser, "AllTypes");
    }

    @RecipeTest
    void commentPreserved(ReportParser parser) throws Exception {
        verify(parser, "CommentPreserved");
    }

    @RecipeTest
    void nestedType(ReportParser parser) throws Exception {
        verify(parser, "NestedType");
    }

    @RecipeTest
    void noViolation(ReportParser parser) throws Exception {
        verify(parser, "NoViolation");
    }

    @RecipeTest
    void suppressed(ReportParser parser) throws Exception {
        verify(parser, "Suppressed");
    }

    @RecipeTest
    void mixedSuppressed(ReportParser parser) throws Exception {
        verify(parser, "MixedSuppressed");
    }

    @RecipeTest
    void reverseMixedSuppressed(ReportParser parser) throws Exception {
        verify(parser, "ReverseMixedSuppressed");
    }

}
