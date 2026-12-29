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

package org.checkstyle.autofix;

import java.util.Arrays;
import java.util.Optional;

public enum CheckFullName {

    ARRAY_TRAILING_COMMA(
        "com.puppycrawl.tools.checkstyle.checks.coding.ArrayTrailingCommaCheck"),

    AVOID_NO_ARGUMENT_SUPER_CONSTRUCTOR_CALL(
      "com.puppycrawl.tools.checkstyle.checks.coding.AvoidNoArgumentSuperConstructorCallCheck"),
    AVOID_STAR_IMPORT("com.puppycrawl.tools.checkstyle.checks.imports.AvoidStarImportCheck"),
    EMPTY_STATEMENT("com.puppycrawl.tools.checkstyle.checks.coding.EmptyStatementCheck"),
    ANNOTATION_LOCATION(
        "com.puppycrawl.tools.checkstyle.checks.annotation.AnnotationLocationCheck"),
    ANNOTATION_ON_SAME_LINE(
      "com.puppycrawl.tools.checkstyle.checks.annotation.AnnotationOnSameLineCheck"),
    FINAL_CLASS("com.puppycrawl.tools.checkstyle.checks.design.FinalClassCheck"),
    FINAL_LOCAL_VARIABLE("com.puppycrawl.tools.checkstyle.checks.coding.FinalLocalVariableCheck"),
    HEADER("com.puppycrawl.tools.checkstyle.checks.header.HeaderCheck"),
    NEWLINE_AT_END_OF_FILE("com.puppycrawl.tools.checkstyle.checks.NewlineAtEndOfFileCheck"),
    UPPER_ELL("com.puppycrawl.tools.checkstyle.checks.UpperEllCheck"),
    HEX_LITERAL_CASE("com.puppycrawl.tools.checkstyle.checks.HexLiteralCaseCheck"),
    NUMERICAL_PREFIXES_INF_SUF_CASE(
      "com.puppycrawl.tools.checkstyle.checks.NumericalPrefixesInfixesSuffixesCharacterCaseCheck"),
    NO_WHITESPACE_AFTER("com.puppycrawl.tools.checkstyle.checks.whitespace.NoWhitespaceAfterCheck"),
    UNUSED_LOCAL_VARIABLE(
        "com.puppycrawl.tools.checkstyle.checks.coding.UnusedLocalVariableCheck"),
    REDUNDANT_IMPORT("com.puppycrawl.tools.checkstyle.checks.imports.RedundantImportCheck"),
    USE_ENHANCED_SWITCH("com.puppycrawl.tools.checkstyle.checks.coding.UseEnhancedSwitchCheck"),
    MISSING_OVERRIDE("com.puppycrawl.tools.checkstyle.checks.annotation.MissingOverrideCheck"),
    MISSING_DEPRECATED("com.puppycrawl.tools.checkstyle.checks.annotation.MissingDeprecatedCheck"),
    CONSTRUCTORS_DECLARATION_GROUPING(
        "com.puppycrawl.tools.checkstyle.checks.coding.ConstructorsDeclarationGroupingCheck"),
    EMPTY_FOR_ITERATOR_PAD(
        "com.puppycrawl.tools.checkstyle.checks.whitespace.EmptyForIteratorPadCheck"),
    EMPTY_FOR_INITIALIZER_PAD(
        "com.puppycrawl.tools.checkstyle.checks.whitespace.EmptyForInitializerPadCheck"),
    UNUSED_IMPORT("com.puppycrawl.tools.checkstyle.checks.imports.UnusedImportsCheck"),
    MISSING_SWITCH_DEFAULT(
        "com.puppycrawl.tools.checkstyle.checks.coding.MissingSwitchDefaultCheck"),
    UNNECESSARY_PARENTHESES(
        "com.puppycrawl.tools.checkstyle.checks.coding.UnnecessaryParenthesesCheck"),
    JAVADOC_LEADING_ASTERISK_ALIGN(
        "com.puppycrawl.tools.checkstyle.checks.javadoc.JavadocLeadingAsteriskAlignCheck"),
    UNNECESSARY_SEMICOLON_AFTER_OUTER_TYPE_DECLARATION(
        "com.puppycrawl.tools.checkstyle.checks.coding."
            + "UnnecessarySemicolonAfterOuterTypeDeclarationCheck");

    private final String id;

    CheckFullName(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public static Optional<CheckFullName> fromSource(String source) {
        return Arrays.stream(values())
                .filter(check -> check.getId().contains(source.split("#")[0]))
                .findFirst();
    }

}
