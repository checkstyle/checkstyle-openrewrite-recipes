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

import static com.google.common.truth.Truth.assertWithMessage;

import org.checkstyle.autofix.parser.ReportParser;
import org.checkstyle.autofix.recipe.AbstractRecipeTestSupport;
import org.checkstyle.autofix.recipe.RecipeTest;
import org.junit.jupiter.api.Test;

public class FinalLocalVariableTest extends AbstractRecipeTestSupport {

    public FinalLocalVariableTest() {
    }

    @Test
    public void checkDisplayName() {
        final FinalLocalVariable recipe = new FinalLocalVariable();

        final String expectedDisplayName =
                "FinalLocalVariable recipe";

        assertWithMessage("Invalid display name")
                .that(recipe.getDisplayName())
                .isEqualTo(expectedDisplayName);
    }

    @Test
    public void checkDescription() {
        final FinalLocalVariable recipe = new FinalLocalVariable();

        final String expectedDescription =
                "Adds 'final' modifier to local variables that never have their values changed.";

        assertWithMessage("Invalid description")
                .that(recipe.getDescription())
                .isEqualTo(expectedDescription);
    }

    @Override
    protected String getSubpackage() {
        return "finallocalvariable";
    }

    @RecipeTest
    void dependentInitializer(ReportParser parser) throws Exception {
        verify(parser, "DependentInitializer");
    }

    @RecipeTest
    void singleLocalTest(ReportParser parser) throws Exception {
        verify(parser, "SingleLocalTest");
    }

    @RecipeTest
    void classFieldTest(ReportParser parser) throws Exception {
        verify(parser, "ClassFieldTest");
    }

    @RecipeTest
    void edgeCaseTest(ReportParser parser) throws Exception {
        verify(parser, "EdgeCaseTest");
    }

    @RecipeTest
    void enhancedForLoop(ReportParser parser) throws Exception {
        verify(parser, "EnhancedForLoop");
    }

    @RecipeTest
    void annotationDeclaration(ReportParser parser) throws Exception {
        verify(parser, "AnnotationDeclaration");
    }

    @RecipeTest
    void multiple(ReportParser parser) throws Exception {
        verify(parser, "MultipleVariable");
    }

    @RecipeTest
    void localVariable(ReportParser parser) throws Exception {
        verify(parser, "LocalVariableOne");
    }

    @RecipeTest
    void localVariableTwo(ReportParser parser) throws Exception {
        verify(parser, "LocalVariableTwo");
    }

    @RecipeTest
    void localVariableThree(ReportParser parser) throws Exception {
        verify(parser, "LocalVariableThree");
    }

    @RecipeTest
    void localVariableFour(ReportParser parser) throws Exception {
        verify(parser, "LocalVariableFour");
    }

    @RecipeTest
    void localVariableFive(ReportParser parser) throws Exception {
        verify(parser, "LocalVariableFive");
    }

    @RecipeTest
    void localVariableCheckRecord(ReportParser parser) throws Exception {
        verify(parser, "LocalVariableCheckRecord");
    }

    @RecipeTest
    void finalLocalVariable2One(ReportParser parser) throws Exception {
        verify(parser, "FinalLocalVariable2One");
    }

    @RecipeTest
    void finalLocalForLoop(ReportParser parser) throws Exception {
        verify(parser, "VariableEnhancedForLoopVariable");
    }

    @RecipeTest
    void finalLocalForLoop2(ReportParser parser) throws Exception {
        verify(parser, "VariableEnhancedForLoopVariable2");
    }

    @RecipeTest
    void localVariableAssignedMultipleTimesPart1(ReportParser parser) throws Exception {
        verify(parser, "LocalVariableAssignedMultipleTimesPart1");
    }

    @RecipeTest
    void localVariableAssignedMultipleTimesPart2(ReportParser parser) throws Exception {
        verify(parser, "LocalVariableAssignedMultipleTimesPart2");
    }

    @RecipeTest
    void localVariableAssignedMultipleTimesPart3(ReportParser parser) throws Exception {
        verify(parser, "LocalVariableAssignedMultipleTimesPart3");
    }

    @RecipeTest
    void localVariableAssignedMultipleTimesPart4(ReportParser parser) throws Exception {
        verify(parser, "LocalVariableAssignedMultipleTimesPart4");
    }

    @RecipeTest
    void localVariableAssignedMultipleTimesPart5(ReportParser parser) throws Exception {
        verify(parser, "LocalVariableAssignedMultipleTimesPart5");
    }

    @RecipeTest
    void localVariableAssignedMultipleTimesPart6(ReportParser parser) throws Exception {
        verify(parser, "LocalVariableAssignedMultipleTimesPart6");
    }

    @RecipeTest
    void localVariableCheckSwitchExpressions(ReportParser parser) throws Exception {
        verify(parser, "LocalVariableCheckSwitchExpressions");
    }

    @RecipeTest
    void localVariableCheckSwitchExpressionsPart2(ReportParser parser) throws Exception {
        verify(parser, "LocalVariableCheckSwitchExpressionsPart2");
    }

    @RecipeTest
    void localVariableCheckSwitchExpressionsPart3(ReportParser parser) throws Exception {
        verify(parser, "LocalVariableCheckSwitchExpressionsPart3");
    }

    @RecipeTest
    void localVariableCheckSwitchAssignment(ReportParser parser) throws Exception {
        verify(parser, "LocalVariableCheckSwitchAssignment");
    }

    @RecipeTest
    void shifting(ReportParser parser) throws Exception {
        verify(parser, "Shifting");
    }

    @RecipeTest
    void multiVarNoViolation(ReportParser parser) throws Exception {
        verify(parser, "MultiVarNoVio");
    }

    @RecipeTest
    void multiFileTest(ReportParser parser) throws Exception {
        verify(parser, "MultiFileA", "MultiFileB");
    }

}
