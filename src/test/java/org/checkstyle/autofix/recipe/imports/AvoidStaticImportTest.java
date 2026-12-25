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
import static org.openrewrite.java.Assertions.java;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import org.checkstyle.autofix.CheckstyleAutoFix;
import org.checkstyle.autofix.parser.ReportParser;
import org.checkstyle.autofix.recipe.AbstractRecipeTestSupport;
import org.checkstyle.autofix.recipe.RecipeTest;
import org.junit.jupiter.api.Test;

import com.puppycrawl.tools.checkstyle.Checker;
import com.puppycrawl.tools.checkstyle.DefaultConfiguration;
import com.puppycrawl.tools.checkstyle.XMLLogger;
import com.puppycrawl.tools.checkstyle.api.AuditListener;
import com.puppycrawl.tools.checkstyle.checks.imports.AvoidStaticImportCheck;

public class AvoidStaticImportTest extends AbstractRecipeTestSupport {

    public AvoidStaticImportTest() {
    }

    @Override
    protected String getSubpackage() {
        return "avoidstaticimport";
    }

    @Test
    public void checkDescription() {
        final AvoidStaticImport recipe = new AvoidStaticImport();

        final String expectedDescription =
                "Replaces static imports with qualified member references "
                        + "to satisfy AvoidStaticImport.";

        assertEquals(expectedDescription, recipe.getDescription(), "Invalid description");
    }

    @Test
    public void checkDisplayName() {
        final AvoidStaticImport recipe = new AvoidStaticImport();

        final String expectedDisplayName = "Avoid Static Import recipe";

        assertEquals(expectedDisplayName, recipe.getDisplayName(), "Invalid display name");
    }

    @RecipeTest
    void explicitStaticImport(ReportParser parser) throws Exception {
        verify(parser, "ExplicitStaticImport");
    }

    @RecipeTest
    void staticStarImport(ReportParser parser) throws Exception {
        verify(parser, "StaticStarImport");
    }

    @RecipeTest
    void excludedAndUnaffected(ReportParser parser) throws Exception {
        verify(parser, "ExcludedAndUnaffected");
    }

    @RecipeTest
    void unaffectedOnly(ReportParser parser) throws Exception {
        verify(parser, "UnaffectedOnly");
    }

    @RecipeTest
    void enumSwitchCase(ReportParser parser) throws Exception {
        verify(parser, "EnumSwitchCase");
    }

    @RecipeTest
    void nestedMemberAndMultiFile(ReportParser parser) throws Exception {
        verify(parser, "NestedMember", "NestedSupport", "CleanSubclass");
    }

    @RecipeTest
    void allImportsRemoved(ReportParser parser) throws Exception {
        verify(parser, "AllRemoved");
    }

    @RecipeTest
    void staticStarSubclass(ReportParser parser) throws Exception {
        verify(parser, "StaticStarSubclass", "NestedSupport");
    }

    @RecipeTest
    void javadocReferences(ReportParser parser) throws Exception {
        verify(parser, "JavadocReferences", "NestedSupport", "CleanJavadoc");
    }

    @RecipeTest
    void simpleNameCollision(ReportParser parser) throws Exception {
        verify(parser, "SimpleNameCollision", "NestedSupport", "CollisionSupport");
    }

    @Test
    public void selfDeclaredConstantAndEnum() throws Exception {
        final String before =
                """
                package example;

                import static example.SelfHolder.*;
                import static example.SelfHolder.InnerConst.SELF_CONST;
                import static example.SelfHolder.InnerState.READY;

                public class SelfHolder {

                    public static final int OUTER_CONST = 1;

                    public static class InnerConst {

                        public static final int SELF_CONST = -1;

                    }

                    public static class ExtendedConst extends InnerConst {
                    }

                    public enum InnerState {
                        READY,
                        BUSY
                    }

                    int evaluate() {
                        final int copy = SELF_CONST;
                        return copy + OUTER_CONST + READY.ordinal();
                    }

                }
                """;
        final String after =
                """
                package example;

                import example.SelfHolder.InnerConst;
                import example.SelfHolder.InnerState;

                public class SelfHolder {

                    public static final int OUTER_CONST = 1;

                    public static class InnerConst {

                        public static final int SELF_CONST = -1;

                    }

                    public static class ExtendedConst extends SelfHolder.InnerConst {
                    }

                    public enum InnerState {
                        READY,
                        BUSY
                    }

                    int evaluate() {
                        final int copy = InnerConst.SELF_CONST;
                        return copy + SelfHolder.OUTER_CONST + InnerState.READY.ordinal();
                    }

                }
                """;
        final Path tempDir = Files.createTempDirectory("avoid-static-self");
        final Path sourceFile = tempDir.resolve("SelfHolder.java");
        final Path configPath = tempDir.resolve("checkstyle-config.xml");
        final Path reportPath = tempDir.resolve("checkstyle-report.xml");
        try {
            Files.writeString(sourceFile, before);
            final DefaultConfiguration config = new DefaultConfiguration("Checker");
            final DefaultConfiguration treeWalker = new DefaultConfiguration("TreeWalker");
            treeWalker.addChild(new DefaultConfiguration(
                    AvoidStaticImportCheck.class.getName()));
            config.addChild(treeWalker);
            writeConfigurationToXml(config, configPath.toString());
            final Checker checker = createChecker(config);
            try (ByteArrayOutputStream reportStream = new ByteArrayOutputStream()) {
                final AuditListener listener = new XMLLogger(
                        reportStream, XMLLogger.OutputStreamOptions.CLOSE);
                checker.addListener(listener);
                checker.process(List.of(new File(sourceFile.toString())));
                Files.write(reportPath, reportStream.toByteArray());
            }
            rewriteRun(
                    spec -> {
                        spec.recipes(new CheckstyleAutoFix(
                                reportPath.toString(), configPath.toString()));
                    },
                    java(before, after, spec -> {
                        spec.path(sourceFile).noTrim();
                    })
            );
        }
        finally {
            Files.deleteIfExists(reportPath);
            Files.deleteIfExists(configPath);
            Files.deleteIfExists(sourceFile);
            Files.deleteIfExists(tempDir);
        }
    }

}
