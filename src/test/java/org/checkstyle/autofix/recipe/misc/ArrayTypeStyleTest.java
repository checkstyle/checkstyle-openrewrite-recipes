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

package org.checkstyle.autofix.recipe.misc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.checkstyle.autofix.parser.ReportParser;
import org.checkstyle.autofix.recipe.AbstractRecipeTestSupport;
import org.checkstyle.autofix.recipe.RecipeTest;
import org.junit.jupiter.api.Test;
import org.openrewrite.ExecutionContext;
import org.openrewrite.InMemoryExecutionContext;
import org.openrewrite.java.JavaIsoVisitor;
import org.openrewrite.java.tree.J;
import org.openrewrite.java.tree.JavaType;
import org.openrewrite.test.RecipeSpec;

public class ArrayTypeStyleTest extends AbstractRecipeTestSupport {

    public ArrayTypeStyleTest() {
    }

    @Override
    public void defaults(RecipeSpec spec) {
        spec.afterRecipe(run -> {
            run.getChangeset().getAllResults().forEach(result -> {
                new ResultVerifier().visit(result.getAfter(), new InMemoryExecutionContext());
            });
        });
    }

    @Override
    protected String getSubpackage() {
        return "arraytypestyle";
    }

    @Test
    public void checkDescription() {
        final ArrayTypeStyle recipe = new ArrayTypeStyle();

        final String expectedDescription =
                "Moves array brackets next to the element type, so int a[] becomes int[] a.";

        assertEquals(expectedDescription, recipe.getDescription(),
                "Invalid description");
    }

    @Test
    public void checkDisplayName() {
        final ArrayTypeStyle recipe = new ArrayTypeStyle();

        final String expectedDisplayName = "ArrayTypeStyle recipe";

        assertEquals(expectedDisplayName, recipe.getDisplayName(),
                "Invalid display name");
    }

    @RecipeTest
    void simple(ReportParser parser) throws Exception {
        verify(parser, "Simple");
    }

    @RecipeTest
    void multiDimensional(ReportParser parser) throws Exception {
        verify(parser, "MultiDimensional");
    }

    @RecipeTest
    void multipleVariables(ReportParser parser) throws Exception {
        verify(parser, "MultipleVariables");
    }

    @RecipeTest
    void mixedDimensions(ReportParser parser) throws Exception {
        verify(parser, "MixedDimensions");
    }

    @RecipeTest
    void nested(ReportParser parser) throws Exception {
        verify(parser, "Nested");
    }

    private static final class ResultVerifier extends JavaIsoVisitor<ExecutionContext> {

        private ResultVerifier() {
        }

        @Override
        public J.Block visitBlock(J.Block block, ExecutionContext executionContext) {
            final long uniqueIds = block.getStatements().stream()
                    .map(J::getId)
                    .distinct()
                    .count();
            assertEquals(block.getStatements().size(), uniqueIds,
                    "Statements in a block must have unique ids");
            return super.visitBlock(block, executionContext);
        }

        @Override
        public J.ArrayType visitArrayType(J.ArrayType arrayType,
                                          ExecutionContext executionContext) {
            final JavaType.Array type = (JavaType.Array) arrayType.getType();
            assertNotEquals(JavaType.Unknown.getInstance(), type.getElemType(),
                    "Array element type must be known");
            return super.visitArrayType(arrayType, executionContext);
        }

    }

}
