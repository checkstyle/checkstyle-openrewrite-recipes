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
import org.openrewrite.ExecutionContext;
import org.openrewrite.InMemoryExecutionContext;
import org.openrewrite.SourceFile;
import org.openrewrite.Tree;
import org.openrewrite.java.JavaParser;
import org.openrewrite.java.JavaVisitor;
import org.openrewrite.java.tree.J;
import org.openrewrite.java.tree.Space;

public class UnnecessaryParenthesesTest extends AbstractRecipeTestSupport {

    public UnnecessaryParenthesesTest() {
    }

    @Override
    protected String getSubpackage() {
        return "unnecessaryparentheses";
    }

    @RecipeTest
    public void checkDescription(ReportParser parser) {
        final UnnecessaryParentheses recipe = new UnnecessaryParentheses();
        final String expectedDescription =
            "Removes unnecessary parentheses at Checkstyle violation locations.";
        Assertions.assertEquals(expectedDescription,
                recipe.getDescription(), "Invalid description");
    }

    @RecipeTest
    public void checkDisplayName(ReportParser parser) {
        final UnnecessaryParentheses recipe = new UnnecessaryParentheses();
        final String expectedDisplayName = "UnnecessaryParentheses Recipe";
        Assertions.assertEquals(expectedDisplayName,
                recipe.getDisplayName(), "Invalid display name");
    }

    @RecipeTest
    void simpleUnnecessaryParentheses(ReportParser parser) throws Exception {
        verify(parser, "SimpleUnnecessaryParentheses");
    }

    @RecipeTest
    void parenthesesAfterKeyword(ReportParser parser) throws Exception {
        verify(parser, "ParenthesesAfterKeyword");
    }

    @RecipeTest
    void multiFile(ReportParser parser) throws Exception {
        verify(parser, "MultiFile1", "MultiFile2");
    }

    /**
     * In Groovy the last expression of a block is a return without the keyword, so there is
     * no space before it. The same tree is created here by removing the spaces.
     */
    @Test
    public void unchangedExpressionWithoutSpace() {
        final String source =
                """
                class A {
                    int method(Object value, boolean flag, RuntimeException exception) {
                        assert flag;
                        if (flag) {
                            throw exception;
                        }
                        int result = switch (value) {
                            case Integer i when flag: yield i;
                            default: yield 0;
                        };
                        return result;
                    }
                }
                """;
        final ExecutionContext context = new InMemoryExecutionContext();
        final SourceFile sourceFile = JavaParser.fromJavaVersion().build()
                .parse(context, source).findFirst().orElseThrow();
        final Tree joined = new IdentifierSpaceRemover().visit(sourceFile, context);

        Assertions.assertSame(joined,
                new UnnecessaryParentheses().getVisitor().visit(joined, context),
                "Unchanged expressions should not be separated");
    }

    private static final class IdentifierSpaceRemover extends JavaVisitor<ExecutionContext> {

        private IdentifierSpaceRemover() {
        }

        @Override
        public J visitIdentifier(J.Identifier identifier, ExecutionContext executionContext) {
            return identifier.withPrefix(Space.EMPTY);
        }

    }

}
