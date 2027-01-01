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

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.checkstyle.autofix.marker.checks.ArrayTypeStyleMarker;
import org.openrewrite.ExecutionContext;
import org.openrewrite.Recipe;
import org.openrewrite.Tree;
import org.openrewrite.TreeVisitor;
import org.openrewrite.java.JavaIsoVisitor;
import org.openrewrite.java.tree.J;
import org.openrewrite.java.tree.JLeftPadded;
import org.openrewrite.java.tree.JavaType;
import org.openrewrite.java.tree.Space;
import org.openrewrite.java.tree.Statement;
import org.openrewrite.java.tree.TypeTree;
import org.openrewrite.marker.Markers;

/**
 * Fixes Checkstyle ArrayTypeStyle violations by placing array brackets on the type.
 */
public class ArrayTypeStyle extends Recipe {

    public ArrayTypeStyle() {
    }

    @Override
    public String getDisplayName() {
        return "ArrayTypeStyle recipe";
    }

    @Override
    public String getDescription() {
        return "Moves array brackets next to the element type, so int a[] becomes int[] a.";
    }

    @Override
    public TreeVisitor<?, ExecutionContext> getVisitor() {
        return new ArrayTypeStyleVisitor();
    }

    private final class ArrayTypeStyleVisitor extends JavaIsoVisitor<ExecutionContext> {

        private ArrayTypeStyleVisitor() {
        }

        @Override
        public J.VariableDeclarations visitVariableDeclarations(
                J.VariableDeclarations declarations, ExecutionContext executionContext) {
            J.VariableDeclarations result =
                    super.visitVariableDeclarations(declarations, executionContext);

            if (isAtViolationLocation(result) && haveSameDimensions(result)) {
                result = moveBrackets(result);
            }

            return result;
        }

        @Override
        public J.Block visitBlock(J.Block block, ExecutionContext executionContext) {
            final J.Block visited = super.visitBlock(block, executionContext);
            final List<Statement> statements = new ArrayList<>();
            for (Statement statement : visited.getStatements()) {
                if (statement instanceof final J.VariableDeclarations declarations
                        && isAtViolationLocation(declarations)) {
                    statements.addAll(splitDeclaration(declarations));
                }
                else {
                    statements.add(statement);
                }
            }
            return visited.withStatements(statements);
        }

        private List<Statement> splitDeclaration(J.VariableDeclarations declarations) {
            final List<Statement> result = new ArrayList<>();
            Space prefix = declarations.getPrefix();
            for (J.VariableDeclarations.NamedVariable variable : declarations.getVariables()) {
                final J.VariableDeclarations single = declarations
                        .withId(Tree.randomId())
                        .withPrefix(prefix)
                        .withVariables(List.of(variable.withPrefix(
                                variable.getPrefix().withWhitespace(" "))));
                result.add(moveBrackets(single));
                prefix = Space.format("\n" + declarations.getPrefix().getIndent());
            }
            return result;
        }

        private J.VariableDeclarations moveBrackets(J.VariableDeclarations declarations) {
            final J.VariableDeclarations.NamedVariable variable =
                    declarations.getVariables().getFirst();
            final TypeTree originalType = declarations.getTypeExpression();

            TypeTree type = originalType.withPrefix(Space.EMPTY);
            for (JLeftPadded<Space> dimension : variable.getDimensionsAfterName()) {
                type = new J.ArrayType(Tree.randomId(), Space.EMPTY, Markers.EMPTY,
                        type, null, dimension,
                        new JavaType.Array(null, type.getType(), null));
            }
            type = type.withPrefix(originalType.getPrefix());

            return declarations
                    .withMarkers(declarations.getMarkers()
                            .removeByType(ArrayTypeStyleMarker.class))
                    .withTypeExpression(type)
                    .withVariables(declarations.getVariables().stream()
                            .map(named -> named.withDimensionsAfterName(Collections.emptyList()))
                            .toList());
        }

        private boolean haveSameDimensions(J.VariableDeclarations declarations) {
            final int expected = declarations.getVariables().getFirst()
                    .getDimensionsAfterName().size();
            return declarations.getVariables().stream()
                    .allMatch(variable -> variable.getDimensionsAfterName().size() == expected);
        }

        private boolean isAtViolationLocation(J.VariableDeclarations declarations) {
            return declarations.getMarkers()
                    .findFirst(ArrayTypeStyleMarker.class).isPresent();
        }

    }

}
