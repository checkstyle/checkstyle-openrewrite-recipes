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

package org.checkstyle.autofix;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import org.checkstyle.autofix.marker.ViolationMarkerRecipe;
import org.checkstyle.autofix.parser.CheckConfiguration;
import org.checkstyle.autofix.parser.CheckstyleViolation;
import org.checkstyle.autofix.recipe.annotation.AnnotationLocation;
import org.checkstyle.autofix.recipe.annotation.AnnotationOnSameLine;
import org.checkstyle.autofix.recipe.annotation.MissingDeprecated;
import org.checkstyle.autofix.recipe.annotation.MissingOverride;
import org.checkstyle.autofix.recipe.coding.ArrayTrailingComma;
import org.checkstyle.autofix.recipe.coding.AvoidNoArgumentSuperConstructorCall;
import org.checkstyle.autofix.recipe.coding.ConstructorsDeclarationGrouping;
import org.checkstyle.autofix.recipe.coding.EmptyStatement;
import org.checkstyle.autofix.recipe.coding.FinalLocalVariable;
import org.checkstyle.autofix.recipe.coding.MissingSwitchDefault;
import org.checkstyle.autofix.recipe.coding.UnnecessaryParentheses;
import org.checkstyle.autofix.recipe.coding.UnnecessarySemicolonAfterOuterTypeDeclaration;
import org.checkstyle.autofix.recipe.coding.UnusedLocalVariable;
import org.checkstyle.autofix.recipe.coding.UseEnhancedSwitch;
import org.checkstyle.autofix.recipe.design.FinalClass;
import org.checkstyle.autofix.recipe.header.Header;
import org.checkstyle.autofix.recipe.imports.AvoidStarImport;
import org.checkstyle.autofix.recipe.imports.RedundantImport;
import org.checkstyle.autofix.recipe.imports.UnusedImports;
import org.checkstyle.autofix.recipe.javadoc.JavadocLeadingAsteriskAlign;
import org.checkstyle.autofix.recipe.misc.HexLiteralCase;
import org.checkstyle.autofix.recipe.misc.NewlineAtEndOfFile;
import org.checkstyle.autofix.recipe.misc.NumericalPrefixesInfixesSuffixesCharacterCase;
import org.checkstyle.autofix.recipe.misc.UpperEll;
import org.checkstyle.autofix.recipe.whitespace.EmptyForInitializerPad;
import org.checkstyle.autofix.recipe.whitespace.EmptyForIteratorPad;
import org.checkstyle.autofix.recipe.whitespace.NoWhitespaceAfter;
import org.openrewrite.Recipe;

public final class CheckstyleRecipeRegistry {

    private static final EnumMap<CheckFullName, Function<CheckConfiguration, Recipe>>
            RECIPE_MAP_WITH_CONFIG = new EnumMap<>(CheckFullName.class);

    private static final EnumMap<CheckFullName, Supplier<Recipe>>
            RECIPE_MAP = new EnumMap<>(CheckFullName.class);

    static {
        RECIPE_MAP_WITH_CONFIG.put(CheckFullName.NEWLINE_AT_END_OF_FILE, NewlineAtEndOfFile::new);
        RECIPE_MAP_WITH_CONFIG.put(CheckFullName.HEADER, Header::new);
        RECIPE_MAP.put(CheckFullName.ANNOTATION_LOCATION, AnnotationLocation::new);
        RECIPE_MAP.put(CheckFullName.AVOID_NO_ARGUMENT_SUPER_CONSTRUCTOR_CALL,
                AvoidNoArgumentSuperConstructorCall::new);
        RECIPE_MAP.put(CheckFullName.USE_ENHANCED_SWITCH, UseEnhancedSwitch::new);
        RECIPE_MAP.put(CheckFullName.ARRAY_TRAILING_COMMA, ArrayTrailingComma::new);
        RECIPE_MAP.put(CheckFullName.ANNOTATION_ON_SAME_LINE, AnnotationOnSameLine::new);
        RECIPE_MAP.put(CheckFullName.UNUSED_IMPORT, UnusedImports::new);
        RECIPE_MAP.put(CheckFullName.FINAL_CLASS, FinalClass::new);
        RECIPE_MAP.put(CheckFullName.AVOID_STAR_IMPORT, AvoidStarImport::new);
        RECIPE_MAP.put(CheckFullName.FINAL_LOCAL_VARIABLE, FinalLocalVariable::new);
        RECIPE_MAP.put(CheckFullName.UNUSED_LOCAL_VARIABLE, UnusedLocalVariable::new);
        RECIPE_MAP.put(CheckFullName.EMPTY_STATEMENT, EmptyStatement::new);
        RECIPE_MAP.put(CheckFullName.HEX_LITERAL_CASE, HexLiteralCase::new);
        RECIPE_MAP.put(CheckFullName.NUMERICAL_PREFIXES_INF_SUF_CASE,
            NumericalPrefixesInfixesSuffixesCharacterCase::new);
        RECIPE_MAP.put(CheckFullName.MISSING_DEPRECATED, MissingDeprecated::new);
        RECIPE_MAP.put(CheckFullName.MISSING_OVERRIDE, MissingOverride::new);
        RECIPE_MAP.put(CheckFullName.MISSING_SWITCH_DEFAULT, MissingSwitchDefault::new);
        RECIPE_MAP.put(CheckFullName.REDUNDANT_IMPORT, RedundantImport::new);
        RECIPE_MAP.put(CheckFullName.UPPER_ELL, UpperEll::new);
        RECIPE_MAP.put(CheckFullName.EMPTY_FOR_INITIALIZER_PAD, EmptyForInitializerPad::new);
        RECIPE_MAP.put(CheckFullName.NO_WHITESPACE_AFTER, NoWhitespaceAfter::new);
        RECIPE_MAP_WITH_CONFIG.put(CheckFullName.CONSTRUCTORS_DECLARATION_GROUPING,
            ConstructorsDeclarationGrouping::new);
        RECIPE_MAP.put(CheckFullName.UNNECESSARY_PARENTHESES, UnnecessaryParentheses::new);
        RECIPE_MAP_WITH_CONFIG.put(CheckFullName.EMPTY_FOR_ITERATOR_PAD,
            EmptyForIteratorPad::new);
        RECIPE_MAP_WITH_CONFIG.put(CheckFullName.JAVADOC_LEADING_ASTERISK_ALIGN,
            JavadocLeadingAsteriskAlign::new);
        RECIPE_MAP.put(CheckFullName.UNNECESSARY_SEMICOLON_AFTER_OUTER_TYPE_DECLARATION,
            UnnecessarySemicolonAfterOuterTypeDeclaration::new);
    }

    private CheckstyleRecipeRegistry() {
        // utility class
    }

    /**
     * Returns a list of Recipe objects based on the given list of Checkstyle violations.
     * The method groups violations by their check name, finds the matching recipe factory
     * using the simple name of the check, and applies the factory to generate Recipe instances.
     *
     * @param violations the list of Checkstyle violations
     * @param config the checkstyle configuration
     * @return a list of generated Recipe objects
     */
    public static List<Recipe> getRecipes(List<CheckstyleViolation> violations,
                                          Map<CheckstyleCheck, CheckConfiguration> config) {
        final List<Recipe> recipes = new ArrayList<>();

        recipes.add(new ViolationMarkerRecipe(violations));

        violations.stream()
                .map(CheckstyleViolation::getSource)
                .collect(Collectors.toCollection(LinkedHashSet::new))
                .forEach(check -> {
                    Optional.ofNullable(config.get(check))
                            .ifPresent(checkConfig -> addRecipe(recipes, checkConfig));
                });

        return recipes;
    }

    private static void addRecipe(List<Recipe> recipes, CheckConfiguration checkConfig) {
        final CheckFullName checkName = checkConfig.getCheckName();

        Optional.ofNullable(RECIPE_MAP.get(checkName))
                .ifPresent(factory -> recipes.add(factory.get()));

        Optional.ofNullable(RECIPE_MAP_WITH_CONFIG.get(checkName))
                .ifPresent(factory -> recipes.add(factory.apply(checkConfig)));
    }

}
