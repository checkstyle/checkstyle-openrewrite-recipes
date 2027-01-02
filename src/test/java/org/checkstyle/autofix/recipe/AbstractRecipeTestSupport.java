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

package org.checkstyle.autofix.recipe;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.openrewrite.java.Assertions.java;

import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

import org.checkstyle.autofix.CheckstyleAutoFix;
import org.checkstyle.autofix.InputClassRenamer;
import org.checkstyle.autofix.RemoveViolationComments;
import org.checkstyle.autofix.parser.CheckstyleViolation;
import org.checkstyle.autofix.parser.ReportParser;
import org.checkstyle.autofix.parser.SarifReportParser;
import org.checkstyle.autofix.parser.XmlReportParser;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Named;
import org.junit.jupiter.params.provider.Arguments;
import org.openrewrite.ExecutionContext;
import org.openrewrite.InMemoryExecutionContext;
import org.openrewrite.Recipe;
import org.openrewrite.RecipeRun;
import org.openrewrite.Result;
import org.openrewrite.java.JavaIsoVisitor;
import org.openrewrite.java.tree.J;
import org.openrewrite.marker.Marker;
import org.openrewrite.test.RewriteTest;
import org.openrewrite.test.SourceSpecs;
import org.openrewrite.test.TypeValidation;

import com.puppycrawl.tools.checkstyle.AbstractXmlTestSupport;
import com.puppycrawl.tools.checkstyle.Checker;
import com.puppycrawl.tools.checkstyle.SarifLogger;
import com.puppycrawl.tools.checkstyle.XMLLogger;
import com.puppycrawl.tools.checkstyle.api.AuditListener;
import com.puppycrawl.tools.checkstyle.api.CheckstyleException;
import com.puppycrawl.tools.checkstyle.api.Configuration;
import com.puppycrawl.tools.checkstyle.bdd.InlineConfigParser;
import com.puppycrawl.tools.checkstyle.bdd.TestInputConfiguration;

public abstract class AbstractRecipeTestSupport extends AbstractXmlTestSupport
        implements RewriteTest {

    protected abstract String getSubpackage();

    protected List<Marker> getSourceMarkers() {
        return List.of();
    }

    @Override
    public String getPackageLocation() {
        return "org/checkstyle/autofix/recipe/" + getSubpackage();
    }

    protected static Stream<Arguments> reportParsers() {
        return Arrays.stream(ReportType.values()).map(reportType -> {
            return Arguments.of(Named.of(reportType.name(), reportType.parser()));
        });
    }

    protected void verifyNonCompilable(ReportParser parser, String... testNames)
            throws Exception {
        verifyTestCases(parser, true, testNames);
    }

    protected void verifyNonCompilable(ReportParser parser, Configuration config,
                                       String... testNames)
            throws Exception {
        verifyTestCasesWithConfig(parser, config, true, testNames);
    }

    protected void verify(ReportParser parser, String... testNames) throws Exception {
        verifyTestCases(parser, false, testNames);
    }

    protected void verify(ReportParser parser, Configuration config, String... testNames)
            throws Exception {
        verifyTestCasesWithConfig(parser, config, false, testNames);
    }

    private void verify(Configuration config, Path reportPath, List<String> inputPaths,
                        List<String> outputPaths, boolean nonCompilable)
            throws Exception {
        final Path configPath = createConfigFile(config);

        try {
            final CheckstyleAutoFix mainRecipe = new CheckstyleAutoFix(reportPath.toString(),
                    configPath.toString());
            assertEquals("Checkstyle autoFix",
                    mainRecipe.getDisplayName());
            assertEquals("Automatically fixes Checkstyle violations.",
                    mainRecipe.getDescription());
            assertEquals(reportPath.toString(),
                    mainRecipe.getViolationReportPath());
            assertEquals(configPath.toString(),
                    mainRecipe.getConfigurationPath());
            Assertions.assertNull(
                    mainRecipe.getPropertiesPath());

            final List<SourceSpecs> sources = new ArrayList<>();

            for (int index = 0; index < inputPaths.size(); index++) {
                final String inputPath = inputPaths.get(index);
                final String outputPath = outputPaths.get(index);

                final String beforeCode = Files.readString(Path.of(inputPath));
                final String expectedAfterCode = Files.readString(Path.of(outputPath));

                sources.add(java(beforeCode, expectedAfterCode,
                        spec -> {
                            spec.path(inputPath).noTrim()
                                    .markers(getSourceMarkers().toArray(Marker[]::new));
                        }));
            }

            testRecipeOnMultipleFiles(sources, nonCompilable, new InputClassRenamer(),
                    mainRecipe, new RemoveViolationComments());
        }
        finally {
            Files.deleteIfExists(configPath);
            Files.deleteIfExists(reportPath);
        }
    }

    private void verifyTestCases(ReportParser parser, boolean nonCompilable,
                                 String... testNames)
            throws Exception {
        final List<String> testCaseNames = Arrays.asList(testNames);
        final Configuration config = getCheckConfigurations(
                resolvePath(getInputFilePath(testCaseNames.get(0)), nonCompilable));

        final List<String> inputPaths = new ArrayList<>();
        final List<String> outputPaths = new ArrayList<>();

        for (String testCaseName : testCaseNames) {
            inputPaths.add(resolvePath(getInputFilePath(testCaseName), nonCompilable));
            outputPaths.add(resolvePath(getOutputFilePath(testCaseName), nonCompilable));
        }

        for (String outputPath : outputPaths) {
            verifyOutputFile(outputPath, config);
        }

        final ReportType reportType = ReportType.fromParser(parser);
        final Path reportPath = runCheckstyleOnMultipleFiles(inputPaths, config, reportType);

        final List<CheckstyleViolation> allViolations = parser.parse(reportPath);
        for (String inputPath : inputPaths) {
            final List<CheckstyleViolation> fileViolations = allViolations.stream()
                    .filter(violation -> violation.getFilePath().endsWith(inputPath))
                    .toList();
            verifyWithInlineConfigParser(inputPath,
                    convertToExpectedMessages(fileViolations));
        }

        verify(config, reportPath, inputPaths, outputPaths, nonCompilable);
    }

    private void verifyTestCasesWithConfig(ReportParser parser, Configuration config,
                                           boolean nonCompilable, String... testNames)
            throws Exception {
        final List<String> inputPaths = new ArrayList<>();
        final List<String> outputPaths = new ArrayList<>();

        for (String testCaseName : testNames) {
            inputPaths.add(resolvePath(getInputFilePath(testCaseName), nonCompilable));
            outputPaths.add(resolvePath(getOutputFilePath(testCaseName), nonCompilable));
        }

        for (String outputPath : outputPaths) {
            verifyOutputFile(outputPath, config);
        }

        final ReportType reportType = ReportType.fromParser(parser);
        final Path reportPath = runCheckstyleOnMultipleFiles(inputPaths, config, reportType);
        verify(config, reportPath, inputPaths, outputPaths, nonCompilable);
    }

    private Path runCheckstyleOnMultipleFiles(List<String> inputPaths, Configuration config,
                               ReportType reportType)
            throws Exception {

        final Checker checker = createChecker(config);
        try (ByteArrayOutputStream reportOutStream = new ByteArrayOutputStream()) {
            final AuditListener reportListener = createReportListener(reportType, reportOutStream);
            checker.addListener(reportListener);

            final List<File> filesToCheck = new ArrayList<>();
            for (String inputPath : inputPaths) {
                filesToCheck.add(new File(inputPath));
            }
            checker.process(filesToCheck);

            final Path reportPath = Files.createTempFile("checkstyle-report",
                    reportType.extension());
            Files.write(reportPath, reportOutStream.toByteArray());
            return reportPath;
        }
    }

    private AuditListener createReportListener(ReportType reportType,
                                               ByteArrayOutputStream outputStream)
            throws IOException {
        final AuditListener result;
        if (reportType == ReportType.XML) {
            result = new XMLLogger(outputStream, XMLLogger.OutputStreamOptions.CLOSE);
        }
        else if (reportType == ReportType.SARIF) {
            result = new SarifLogger(outputStream, SarifLogger.OutputStreamOptions.CLOSE);
        }
        else {
            throw new IllegalStateException("Unsupported report type: " + reportType);
        }
        return result;
    }

    private Path createConfigFile(Configuration config) throws Exception {
        final Path configPath = Files.createTempFile("checkstyle-config", ".xml");
        writeConfigurationToXml(config, configPath.toString());
        return configPath;
    }

    public static void writeConfigurationToXml(Configuration config, String filePath)
            throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
            writer.write("<!DOCTYPE module PUBLIC \"-//Checkstyle//DTD Checkstyle "
                    + "Configuration 1.3//EN\" \"configuration_1_3.dtd\">\n");
            writeModule(config, writer);
        }
    }

    private static void writeModule(Configuration config, BufferedWriter writer)
            throws IOException {

        writer.write("<module name=\"" + config.getName() + "\">\n");

        for (String propName : config.getPropertyNames()) {
            try {
                final String propValue = config.getProperty(propName);
                writer.write("  <property name=\"" + propName + "\" value=\""
                        + propValue + "\"/>\n");
            }
            catch (CheckstyleException exception) {
                throw new IOException("Failed to get property: " + propName, exception);
            }
        }
        for (Configuration child : config.getChildren()) {
            writeModule(child, writer);
        }

        writer.write("</module>\n");
    }

    private Configuration getCheckConfigurations(String inputPath) throws Exception {
        final TestInputConfiguration testInputConfiguration =
                InlineConfigParser.parse(inputPath);
        return testInputConfiguration.createConfiguration();
    }

    private String[] convertToExpectedMessages(List<CheckstyleViolation> violations) {
        return violations.stream()
                .map(violation -> {
                    String message = violation.getLine() + ":";
                    if (violation.getColumn() != -1) {
                        message += violation.getColumn() + ": ";
                    }
                    else {
                        message += " ";
                    }
                    return message + violation.getMessage();
                })
                .toArray(String[]::new);
    }

    private void testRecipeOnMultipleFiles(List<SourceSpecs> sources, boolean nonCompilable,
                                           Recipe... recipes) {

        assertDoesNotThrow(() -> {
            runMultiFileRecipe(sources, nonCompilable, recipes);
        });
    }

    private void runMultiFileRecipe(List<SourceSpecs> sources, boolean nonCompilable,
                                    Recipe... recipes) {

        rewriteRun(
                spec -> {
                    spec.recipes(recipes).afterRecipe(this::validateRecipeRun);
                    if (nonCompilable) {
                        spec.typeValidationOptions(TypeValidation.builder()
                                .erroneous(false)
                                .build());
                    }
                },
                sources.toArray(SourceSpecs[]::new));
    }

    private void validateRecipeRun(RecipeRun run) {
        run.getChangeset()
                .getAllResults()
                .forEach(this::validateResult);
    }

    private void validateResult(Result result) {
        if (result.getAfter() instanceof final J tree) {
            assertAllNodesHaveId(tree);
            assertAllMarkersHaveId(tree);
        }
    }

    private String resolvePath(String fileName, boolean nonCompilable) throws IOException {
        final String result;
        if (nonCompilable) {
            result = getNonCompilablePath(fileName);
        }
        else {
            result = getPath(fileName);
        }
        return result;
    }

    private String getInputFilePath(String testCaseName) {
        final String inputFileName = "Input" + testCaseName + ".java";
        return testCaseName.toLowerCase() + "/" + inputFileName;
    }

    private String getOutputFilePath(String testCaseName) {
        final String inputFileName = "Output" + testCaseName + ".java";
        return testCaseName.toLowerCase() + "/" + inputFileName;
    }

    private void verifyOutputFile(String outputPath, Configuration config) throws Exception {
        verify(config, outputPath);
    }

    private enum ReportType {

        XML(new XmlReportParser(), ".xml"),
        SARIF(new SarifReportParser(), ".sarif");

        private final ReportParser parser;
        private final String extension;

        ReportType(ReportParser parser, String extension) {
            this.parser = parser;
            this.extension = extension;
        }

        private ReportParser parser() {
            return parser;
        }

        private String extension() {
            return extension;
        }

        private static ReportType fromParser(ReportParser parser) {
            final ReportType result;
            if (parser instanceof XmlReportParser) {
                result = XML;
            }
            else if (parser instanceof SarifReportParser) {
                result = SARIF;
            }
            else {
                throw new IllegalArgumentException("No report type for parser: "
                        + parser.getClass());
            }
            return result;
        }

    }

    /**
     * Verifies that all J nodes in the AST have a non-null ID.
     * This helps kill mutations like removal of Tree.randomId().
     *
     * @param tree the root AST node to validate
     */
    protected void assertAllNodesHaveId(J tree) {
        tree.accept(new JavaIsoVisitor<ExecutionContext>() {

            @Override
            public J preVisit(J tree, ExecutionContext executionContext) {
                assertNotNull(
                        tree.getId(),
                        () -> {
                            return "AST node "
                                    + tree.getClass().getSimpleName()
                                    + " has null ID";
                        }
                );
                return super.preVisit(tree, executionContext);
            }

        }, new InMemoryExecutionContext(throwable -> {
            throw new IllegalStateException(throwable);
        }));
    }

    /**
     * Verifies that all Marker objects on all AST nodes have a non-null ID.
     * This helps kill mutations like getId() returning null.
     *
     * @param tree the root AST node to validate
     */
    protected void assertAllMarkersHaveId(J tree) {
        tree.accept(new JavaIsoVisitor<ExecutionContext>() {

            @Override
            public J preVisit(J tree, ExecutionContext executionContext) {
                for (Marker marker : tree.getMarkers().getMarkers()) {
                    assertNotNull(
                            marker.getId(),
                            () -> {
                                return "Marker "
                                        + marker.getClass().getSimpleName()
                                        + " has null ID on "
                                        + tree.getClass().getSimpleName();
                            }
                    );
                }
                return super.preVisit(tree, executionContext);
            }

        }, new InMemoryExecutionContext(throwable -> {
            throw new IllegalStateException(throwable);
        }));
    }

}
