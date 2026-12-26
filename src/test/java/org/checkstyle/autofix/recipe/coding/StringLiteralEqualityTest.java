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

import java.nio.file.Path;
import java.util.List;
import java.util.UUID;

import org.checkstyle.autofix.CheckFullName;
import org.checkstyle.autofix.CheckstyleCheck;
import org.checkstyle.autofix.marker.checks.StringLiteralEqualityMarker;
import org.checkstyle.autofix.parser.CheckstyleViolation;
import org.checkstyle.autofix.parser.ReportParser;
import org.checkstyle.autofix.recipe.AbstractRecipeTestSupport;
import org.checkstyle.autofix.recipe.RecipeTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openrewrite.ExecutionContext;
import org.openrewrite.InMemoryExecutionContext;
import org.openrewrite.Tree;
import org.openrewrite.java.JavaIsoVisitor;
import org.openrewrite.java.JavaParser;
import org.openrewrite.java.tree.Flag;
import org.openrewrite.java.tree.J;
import org.openrewrite.java.tree.JavaType;

public class StringLiteralEqualityTest extends AbstractRecipeTestSupport {

    public StringLiteralEqualityTest() {
    }

    @Override
    protected String getSubpackage() {
        return "stringliteralequality";
    }

    @Test
    public void description() {
        final StringLiteralEquality recipe = new StringLiteralEquality();

        final String expectedDescription =
                "Replaces == and != with equals() when Checkstyle reports "
                        + "StringLiteralEquality violations.";

        Assertions.assertEquals(expectedDescription, recipe.getDescription(),
                "Invalid description");
    }

    @Test
    public void displayName() {
        final StringLiteralEquality recipe = new StringLiteralEquality();

        final String expectedDisplayName = "StringLiteralEquality recipe";

        Assertions.assertEquals(expectedDisplayName, recipe.getDisplayName(),
                "Invalid display name");
    }

    @RecipeTest
    void basic(ReportParser parser) throws Exception {
        verify(parser, "Basic");
    }

    @RecipeTest
    void textBlock(ReportParser parser) throws Exception {
        verify(parser, "TextBlock");
    }

    @RecipeTest
    void concatenation(ReportParser parser) throws Exception {
        verify(parser, "Concatenation");
    }

    @RecipeTest
    void expressions(ReportParser parser) throws Exception {
        verify(parser, "Expressions");
    }

    @RecipeTest
    void comments(ReportParser parser) throws Exception {
        verify(parser, "Comments");
    }

    @RecipeTest
    void noViolation(ReportParser parser) throws Exception {
        verify(parser, "NoViolation");
    }

    @RecipeTest
    void suppressed(ReportParser parser) throws Exception {
        verify(parser, "Suppressed");
    }

    @Test
    void equalsMethodType() {
        final String source = "class Sample { boolean f(String s) { return s == \"a\"; } }";
        final J.CompilationUnit unit = markAllBinaries(parseJava(source));
        final J.CompilationUnit after = (J.CompilationUnit) new StringLiteralEquality()
                .getVisitor()
                .visit(unit, new InMemoryExecutionContext());
        Assertions.assertNotNull(after, "Expected transformed compilation unit");

        final J.Return returnStmt = (J.Return) after.getClasses().getFirst()
                .getBody().getStatements().stream()
                .filter(J.MethodDeclaration.class::isInstance)
                .map(J.MethodDeclaration.class::cast)
                .findFirst().orElseThrow()
                .getBody().getStatements().getFirst();
        final J.MethodInvocation invocation = (J.MethodInvocation) returnStmt.getExpression();
        Assertions.assertNotNull(invocation, "Expected equals invocation");
        Assertions.assertEquals(List.of(), invocation.getName().getAnnotations(),
                "Expected no annotations on method identifier");
        final JavaType.Method methodType = invocation.getMethodType();
        Assertions.assertNotNull(methodType, "Expected method type");
        Assertions.assertTrue(methodType.hasFlags(Flag.Public), "Expected public flag");
        Assertions.assertEquals("java.lang.String",
                methodType.getDeclaringType().getFullyQualifiedName(), "Invalid declaring type");
        Assertions.assertEquals("equals", methodType.getName(), "Invalid method name");
        Assertions.assertEquals(JavaType.Primitive.Boolean, methodType.getReturnType(),
                "Invalid return type");
        Assertions.assertEquals(List.of("anObject"), methodType.getParameterNames(),
                "Invalid parameter names");
        Assertions.assertEquals(List.of(JavaType.buildType("java.lang.Object")),
                methodType.getParameterTypes(), "Invalid parameter types");
    }

    @Test
    void unchangedWhenMarkerOnNonMatchingBinary() {
        final String source =
                """
                class Sample {
                    String concat(String a) { return a + "b"; }
                    boolean vars(String a, String b) { return a == b; }
                    boolean intAdd(int a, int b) { return a == b + 1; }
                    boolean addWithParen(int a, int b) { return a == 1 + (b - 1); }
                    boolean parenSub(int a, int b) { return a == (b - 1); }
                }
                """;
        final J.CompilationUnit unit = markAllBinaries(parseJava(source));
        final J.CompilationUnit after = (J.CompilationUnit) new StringLiteralEquality()
                .getVisitor()
                .visit(unit, new InMemoryExecutionContext());
        Assertions.assertEquals(source, after.printAll(),
                "Non-matching binary nodes must stay unchanged");
    }

    @Test
    void unchangedWhenParenthesizedEqualityRight() {
        final String source =
                "class Sample { boolean f(boolean flag, String s)"
                        + " { return flag == (s == \"x\"); } }";
        final J.CompilationUnit unit = markOuterBinaryOnly(parseJava(source));
        final J.CompilationUnit after = (J.CompilationUnit) new StringLiteralEquality()
                .getVisitor()
                .visit(unit, new InMemoryExecutionContext());
        Assertions.assertEquals(source, after.printAll(),
                "Parenthesized equality is not a string concatenation");
    }

    @Test
    void concatenationOnLeft() {
        final String source =
                """
                class Sample {
                    boolean plain(String s, String name) { return s + "b" == name; }
                    boolean parens(String name) { return ("a" + "b") == name; }
                    boolean notEqual(String s, String name) { return s + "b" != name; }
                    boolean literalRight(String s) { return s + "b" == "c"; }
                }
                """;
        final String expected =
                """
                class Sample {
                    boolean plain(String s, String name) { return (s + "b").equals(name); }
                    boolean parens(String name) { return ("a" + "b").equals(name); }
                    boolean notEqual(String s, String name) { return !(s + "b").equals(name); }
                    boolean literalRight(String s) { return "c".equals(s + "b"); }
                }
                """;
        final J.CompilationUnit unit = markOuterBinaryOnly(parseJava(source));
        final J.CompilationUnit after = (J.CompilationUnit) new StringLiteralEquality()
                .getVisitor()
                .visit(unit, new InMemoryExecutionContext());
        Assertions.assertEquals(expected, after.printAll(),
                "Left-side string concatenation should be rewritten to equals()");
    }

    private J.CompilationUnit markOuterBinaryOnly(J.CompilationUnit unit) {
        final CheckstyleViolation violation = new CheckstyleViolation(
                1, 1,
                new CheckstyleCheck(CheckFullName.STRING_LITERAL_EQUALITY, null),
                "Literal Strings should be compared using equals(), not '=='.",
                Path.of("Sample.java"));
        return new JavaIsoVisitor<ExecutionContext>() {
            @Override
            public J.Binary visitBinary(J.Binary binary, ExecutionContext executionContext) {
                final UUID id = Tree.randomId();
                return binary.withMarkers(binary.getMarkers()
                        .add(new StringLiteralEqualityMarker(id, violation)));
            }
        }.visitCompilationUnit(unit, new InMemoryExecutionContext());
    }

    private J.CompilationUnit parseJava(String source) {
        return JavaParser.fromJavaVersion().build()
                .parse(source)
                .map(J.CompilationUnit.class::cast)
                .findFirst()
                .orElseThrow();
    }

    private J.CompilationUnit markAllBinaries(J.CompilationUnit unit) {
        final CheckstyleViolation violation = new CheckstyleViolation(
                1, 1,
                new CheckstyleCheck(CheckFullName.STRING_LITERAL_EQUALITY, null),
                "Literal Strings should be compared using equals(), not '=='.",
                Path.of("Sample.java"));
        return new JavaIsoVisitor<ExecutionContext>() {
            @Override
            public J.Binary visitBinary(J.Binary binary, ExecutionContext executionContext) {
                final J.Binary visited = super.visitBinary(binary, executionContext);
                final UUID id = Tree.randomId();
                return visited.withMarkers(visited.getMarkers()
                        .add(new StringLiteralEqualityMarker(id, violation)));
            }
        }.visitCompilationUnit(unit, new InMemoryExecutionContext());
    }

}
