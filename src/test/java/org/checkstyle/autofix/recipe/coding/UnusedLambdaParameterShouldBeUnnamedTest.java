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

import static org.openrewrite.java.Assertions.javaVersion;

import java.util.List;

import org.checkstyle.autofix.parser.ReportParser;
import org.checkstyle.autofix.recipe.AbstractRecipeTestSupport;
import org.checkstyle.autofix.recipe.RecipeTest;
import org.junit.jupiter.api.Assertions;
import org.openrewrite.marker.Marker;

public class UnusedLambdaParameterShouldBeUnnamedTest extends AbstractRecipeTestSupport {

    public UnusedLambdaParameterShouldBeUnnamedTest() {
    }

    @Override
    protected String getSubpackage() {
        return "unusedlambdaparametershouldbeunnamed";
    }

    @Override
    protected List<Marker> getSourceMarkers() {
        return List.of(javaVersion(22));
    }

    @RecipeTest
    public void checkDescription(ReportParser parser) {
        final UnusedLambdaParameterShouldBeUnnamed recipe =
            new UnusedLambdaParameterShouldBeUnnamed();
        final String expectedDescription =
            "Renames unused lambda parameters to an unnamed variable.";
        Assertions.assertEquals(expectedDescription,
                recipe.getDescription(), "Invalid description");
    }

    @RecipeTest
    public void checkDisplayName(ReportParser parser) {
        final UnusedLambdaParameterShouldBeUnnamed recipe =
            new UnusedLambdaParameterShouldBeUnnamed();
        final String expectedDisplayName = "UnusedLambdaParameterShouldBeUnnamed recipe";
        Assertions.assertEquals(expectedDisplayName,
                recipe.getDisplayName(), "Invalid display name");
    }

    @RecipeTest
    void simpleLambdaParameter(ReportParser parser) throws Exception {
        verifyNonCompilable(parser, "SimpleLambdaParameter");
    }

    @RecipeTest
    void unnamedMultipleParameters(ReportParser parser) throws Exception {
        verifyNonCompilable(parser, "UnnamedMultipleParameters");
    }

    @RecipeTest
    void unnamedNested(ReportParser parser) throws Exception {
        verifyNonCompilable(parser, "UnnamedNested");
    }

}
