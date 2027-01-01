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

package org.checkstyle.autofix.marker;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.checkstyle.autofix.CheckFullName;
import org.checkstyle.autofix.CheckstyleCheck;
import org.checkstyle.autofix.parser.CheckstyleViolation;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openrewrite.ExecutionContext;
import org.openrewrite.InMemoryExecutionContext;
import org.openrewrite.SourceFile;
import org.openrewrite.Tree;
import org.openrewrite.java.JavaParser;
import org.openrewrite.java.JavaVisitor;
import org.openrewrite.java.tree.J;

public class ViolationMarkerRecipeTest {

    public ViolationMarkerRecipeTest() {
    }

    @Test
    public void testGetDisplayName() {
        final ViolationMarkerRecipe recipe = new ViolationMarkerRecipe(Collections.emptyList());
        final String expectedDisplayName = "Checkstyle violation marker";

        Assertions.assertEquals(expectedDisplayName, recipe.getDisplayName(),
                "Invalid display name");
    }

    @Test
    public void testGetDescription() {
        final ViolationMarkerRecipe recipe = new ViolationMarkerRecipe(Collections.emptyList());
        final String expectedDescription =
                "Marks AST nodes that correspond to Checkstyle violations.";

        Assertions.assertEquals(expectedDescription, recipe.getDescription(),
                "Invalid description");
    }

    @Test
    public void nodeThatContainsViolation() {
        final String source = "class A { int a = (1) + 2; }";

        Assertions.assertEquals(List.of("Literal 1"), findMarkedNodes(source, 1, 20),
                "Literal contains the violation");
    }

    @Test
    public void nodeThatEndsRightBeforeViolation() {
        final String source = "class A { int a = (1) + 2; }";

        Assertions.assertEquals(List.of("Parentheses (1)"), findMarkedNodes(source, 1, 21),
                "Literal ends right before the closing parenthesis");
    }

    @Test
    public void nodeThatEndsBeforeViolationOnSameLine() {
        final String source = "class A { int a = (1) + 2; }";

        Assertions.assertEquals(List.of("Binary (1) + 2"), findMarkedNodes(source, 1, 23),
                "Parentheses end before the operator");
    }

    @Test
    public void nodeThatEndsOnPreviousLine() {
        final String source = "class A {\n    int a = (1)\n        + 2;\n}";

        Assertions.assertEquals(List.of("Binary (1) + 2"), findMarkedNodes(source, 3, 9),
                "Parentheses end on the line before the operator");
    }

    @Test
    public void emptyStatement() {
        final String source = "class A { void b() { ; } }";

        Assertions.assertEquals(List.of("Empty "), findMarkedNodes(source, 1, 22),
                "Semicolon belongs to the empty statement");
        Assertions.assertEquals(List.of("Block { ; }"), findMarkedNodes(source, 1, 24),
                "Empty statement ends before the closing brace");
    }

    private static List<String> findMarkedNodes(String source, int line, int column) {
        final ExecutionContext context = new InMemoryExecutionContext();
        final SourceFile sourceFile = JavaParser.fromJavaVersion().build()
                .parse(context, source).findFirst().orElseThrow();
        final CheckstyleViolation violation = new CheckstyleViolation(line, column,
                new CheckstyleCheck(CheckFullName.ARRAY_TRAILING_COMMA, null),
                "msg", sourceFile.getSourcePath());

        final ViolationMarkerRecipe recipe = new ViolationMarkerRecipe(List.of(violation));
        final Accumulator accumulator = recipe.getInitialValue(context);
        recipe.getScanner(accumulator).visit(sourceFile, context);
        final Tree marked = recipe.getVisitor(accumulator).visit(sourceFile, context);

        final List<String> result = new ArrayList<>();
        new MarkedNodeCollector().visit(marked, result);
        return result;
    }

    private static final class MarkedNodeCollector extends JavaVisitor<List<String>> {

        private MarkedNodeCollector() {
        }

        @Override
        public J preVisit(J tree, List<String> markedNodes) {
            if (tree.getMarkers().findFirst(CheckstyleViolationMarker.class).isPresent()) {
                final String text = tree.printTrimmed(getCursor().getParentOrThrow())
                        .replaceAll("\\s+", " ");
                markedNodes.add(tree.getClass().getSimpleName() + " " + text);
            }
            return tree;
        }

    }

}
