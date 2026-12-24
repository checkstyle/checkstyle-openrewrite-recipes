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

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.checkstyle.autofix.marker.checks.RequireThisMarker;
import org.checkstyle.autofix.parser.ReportParser;
import org.checkstyle.autofix.recipe.AbstractRecipeTestSupport;
import org.checkstyle.autofix.recipe.RecipeTest;
import org.junit.jupiter.api.Test;
import org.openrewrite.ExecutionContext;
import org.openrewrite.InMemoryExecutionContext;
import org.openrewrite.Tree;
import org.openrewrite.java.JavaIsoVisitor;
import org.openrewrite.java.JavaParser;
import org.openrewrite.java.tree.J;

public class RequireThisTest extends AbstractRecipeTestSupport {

    public RequireThisTest() {
    }

    @Override
    protected String getSubpackage() {
        return "requirethis";
    }

    @Test
    public void checkDescription() {
        final RequireThis recipe = new RequireThis();

        final String expectedDescription =
                "Qualifies references to instance fields and methods with `this`.";

        assertEquals(expectedDescription, recipe.getDescription(),
                "Invalid description");
    }

    @Test
    public void checkDisplayName() {
        final RequireThis recipe = new RequireThis();

        final String expectedDisplayName =
                "RequireThis recipe";

        assertEquals(expectedDisplayName, recipe.getDisplayName(),
                "Invalid display name");
    }

    @RecipeTest
    void fields(ReportParser parser) throws Exception {
        verify(parser, "Fields");
    }

    @RecipeTest
    void methods(ReportParser parser) throws Exception {
        verify(parser, "Methods");
    }

    @RecipeTest
    void enclosingTypes(ReportParser parser) throws Exception {
        verify(parser, "EnclosingTypes");
    }

    @RecipeTest
    void constants(ReportParser parser) throws Exception {
        verify(parser, "Constants");
    }

    @RecipeTest
    void overlapping(ReportParser parser) throws Exception {
        verify(parser, "Overlapping");
    }

    @RecipeTest
    void inheritedMembers(ReportParser parser) throws Exception {
        verify(parser, "InheritedMembers");
    }

    @RecipeTest
    void tabIndentation(ReportParser parser) throws Exception {
        verify(parser, "TabIndentation");
    }

    @Test
    public void typesOfCreatedExpressions() {
        final ExecutionContext executionContext = new InMemoryExecutionContext();
        final String source = "class Outer { int count;"
                + " class Inner { int get() { return count; } } }";
        final J parsed = (J) JavaParser.fromJavaVersion().build()
                .parse(source)
                .findFirst()
                .orElseThrow();
        final J marked = new JavaIsoVisitor<ExecutionContext>() {
            @Override
            public J.Identifier visitIdentifier(J.Identifier identifier,
                                                ExecutionContext context) {
                return identifier.withMarkers(identifier.getMarkers()
                        .add(new RequireThisMarker(Tree.randomId(), null)));
            }
        }.visitNonNull(parsed, executionContext);

        final List<String> types = new ArrayList<>();
        new JavaIsoVisitor<List<String>>() {
            @Override
            public J.FieldAccess visitFieldAccess(J.FieldAccess fieldAccess,
                                                  List<String> result) {
                result.add(fieldAccess + ": " + fieldAccess.getType());
                result.add(fieldAccess.getTarget() + ": " + fieldAccess.getTarget().getType());
                return super.visitFieldAccess(fieldAccess, result);
            }
        }.visit(new RequireThis().getVisitor().visit(marked, executionContext), types);

        assertEquals(List.of("Outer.this.count: int", "Outer.this: Outer",
                        "Outer.this: Outer", "Outer: Outer"), types,
                "Invalid types of the created expressions");
    }

}
