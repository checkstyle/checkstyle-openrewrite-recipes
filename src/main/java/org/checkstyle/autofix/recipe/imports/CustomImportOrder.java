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

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.checkstyle.autofix.marker.checks.CustomImportOrderMarker;
import org.checkstyle.autofix.parser.CheckConfiguration;
import org.openrewrite.ExecutionContext;
import org.openrewrite.Recipe;
import org.openrewrite.TreeVisitor;
import org.openrewrite.java.JavaIsoVisitor;
import org.openrewrite.java.tree.J;
import org.openrewrite.java.tree.JRightPadded;
import org.openrewrite.java.tree.Space;

/**
 * Fixes Checkstyle CustomImportOrder violations by grouping, ordering,
 * and separating import declarations according to the check configuration.
 */
public class CustomImportOrder extends Recipe {

    private static final String CUSTOM_IMPORT_ORDER_RULES_PROPERTY = "customImportOrderRules";
    private static final String SEPARATE_LINE_BETWEEN_GROUPS_PROPERTY =
            "separateLineBetweenGroups";
    private static final String SORT_IMPORTS_IN_GROUP_ALPHABETICALLY_PROPERTY =
            "sortImportsInGroupAlphabetically";
    private static final String STANDARD_PACKAGE_REGEXP_PROPERTY = "standardPackageRegExp";
    private static final String THIRD_PARTY_PACKAGE_REGEXP_PROPERTY = "thirdPartyPackageRegExp";
    private static final String SPECIAL_IMPORTS_REGEXP_PROPERTY = "specialImportsRegExp";

    private static final String STATIC_RULE_GROUP = "STATIC";
    private static final String SAME_PACKAGE_RULE_GROUP = "SAME_PACKAGE";
    private static final String THIRD_PARTY_PACKAGE_RULE_GROUP = "THIRD_PARTY_PACKAGE";
    private static final String STANDARD_JAVA_PACKAGE_RULE_GROUP = "STANDARD_JAVA_PACKAGE";
    private static final String SPECIAL_IMPORTS_RULE_GROUP = "SPECIAL_IMPORTS";
    private static final String NON_GROUP_RULE_GROUP = "NON_GROUP";

    private static final String DEFAULT_STANDARD_PACKAGE_REGEXP = "^(java|javax)\\.";
    private static final String DEFAULT_THIRD_PARTY_PACKAGE_REGEXP = ".*";
    private static final String DEFAULT_SPECIAL_IMPORTS_REGEXP = "^$";

    private static final String RULE_SPLITTER_REGEX = ",|###";
    private static final int NO_SAME_PACKAGE = -1;

    private final CheckConfiguration config;

    public CustomImportOrder(CheckConfiguration config) {
        this.config = config;
    }

    @Override
    public String getDisplayName() {
        return "CustomImportOrder recipe";
    }

    @Override
    public String getDescription() {
        return "Orders and groups import declarations according to CustomImportOrder rules.";
    }

    @Override
    public TreeVisitor<?, ExecutionContext> getVisitor() {
        final String rulesProperty = config.getPropertyOrDefault(
                CUSTOM_IMPORT_ORDER_RULES_PROPERTY, "");
        final boolean separateLineBetweenGroups = Boolean.parseBoolean(config.getPropertyOrDefault(
                SEPARATE_LINE_BETWEEN_GROUPS_PROPERTY, "true"));
        final boolean sortAlphabetically = Boolean.parseBoolean(config.getPropertyOrDefault(
                SORT_IMPORTS_IN_GROUP_ALPHABETICALLY_PROPERTY, "false"));
        final Pattern standardPackageRegExp = Pattern.compile(config.getPropertyOrDefault(
                STANDARD_PACKAGE_REGEXP_PROPERTY, DEFAULT_STANDARD_PACKAGE_REGEXP));
        final Pattern thirdPartyPackageRegExp = Pattern.compile(config.getPropertyOrDefault(
                THIRD_PARTY_PACKAGE_REGEXP_PROPERTY, DEFAULT_THIRD_PARTY_PACKAGE_REGEXP));
        final Pattern specialImportsRegExp = Pattern.compile(config.getPropertyOrDefault(
                SPECIAL_IMPORTS_REGEXP_PROPERTY, DEFAULT_SPECIAL_IMPORTS_REGEXP));

        final List<String> rulesOrder = new ArrayList<>();
        int samePackageDomainsNumber = NO_SAME_PACKAGE;
        if (!rulesProperty.isBlank()) {
            for (final String rawRule : rulesProperty.split(RULE_SPLITTER_REGEX)) {
                final String rule = rawRule.trim();
                if (rule.startsWith(SAME_PACKAGE_RULE_GROUP)) {
                    final String domainCountText = rule.substring(
                            rule.indexOf('(') + 1, rule.indexOf(')'));
                    samePackageDomainsNumber = Integer.parseInt(domainCountText);
                    rulesOrder.add(SAME_PACKAGE_RULE_GROUP);
                }
                else {
                    rulesOrder.add(parseGroupRule(rule));
                }
            }
        }

        return new CustomImportOrderVisitor(rulesOrder, samePackageDomainsNumber,
                separateLineBetweenGroups, sortAlphabetically,
                standardPackageRegExp, thirdPartyPackageRegExp, specialImportsRegExp);
    }

    private static String parseGroupRule(String rule) {
        return switch (rule) {
            case STATIC_RULE_GROUP,
                 STANDARD_JAVA_PACKAGE_RULE_GROUP,
                 SPECIAL_IMPORTS_RULE_GROUP,
                 THIRD_PARTY_PACKAGE_RULE_GROUP -> rule;
            default -> throw new IllegalStateException(
                    "Unexpected rule in customImportOrderRules: " + rule);
        };
    }

    private static final class CustomImportOrderVisitor
            extends JavaIsoVisitor<ExecutionContext> {

        private static final String SINGLE_NEWLINE = "\n";
        private static final String DOUBLE_NEWLINE = "\n\n";
        private static final String DOMAIN_DELIMITER = ".";
        private static final String DOT_SPLIT_REGEX = "\\.";

        private final List<String> rulesOrder;
        private final int samePackageDomainsNumber;
        private final boolean separateLineBetweenGroups;
        private final boolean sortAlphabetically;
        private final Pattern standardPackageRegExp;
        private final Pattern thirdPartyPackageRegExp;
        private final Pattern specialImportsRegExp;

        private CustomImportOrderVisitor(List<String> rulesOrder,
                                         int samePackageDomainsNumber,
                                         boolean separateLineBetweenGroups,
                                         boolean sortAlphabetically,
                                         Pattern standardPackageRegExp,
                                         Pattern thirdPartyPackageRegExp,
                                         Pattern specialImportsRegExp) {
            this.rulesOrder = rulesOrder;
            this.samePackageDomainsNumber = samePackageDomainsNumber;
            this.separateLineBetweenGroups = separateLineBetweenGroups;
            this.sortAlphabetically = sortAlphabetically;
            this.standardPackageRegExp = standardPackageRegExp;
            this.thirdPartyPackageRegExp = thirdPartyPackageRegExp;
            this.specialImportsRegExp = specialImportsRegExp;
        }

        @Override
        public J.CompilationUnit visitCompilationUnit(J.CompilationUnit compUnit,
                                                      ExecutionContext executionContext) {
            J.CompilationUnit result = compUnit;

            final boolean hasViolationMarker = result.getMarkers()
                    .findFirst(CustomImportOrderMarker.class)
                    .isPresent();

            if (hasViolationMarker) {
                final List<JRightPadded<J.Import>> originalImports =
                        result.getPadding().getImports();
                final List<JRightPadded<J.Import>> reorderedImports =
                        buildOrderedImports(result, originalImports);
                result = result.getPadding().withImports(reorderedImports)
                        .withMarkers(result.getMarkers()
                                .removeByType(CustomImportOrderMarker.class));
            }

            return result;
        }

        private List<JRightPadded<J.Import>> buildOrderedImports(
                J.CompilationUnit compUnit, List<JRightPadded<J.Import>> originalImports) {
            final Map<String, List<JRightPadded<J.Import>>> groupedImports = new LinkedHashMap<>();
            for (final String rule : rulesOrder) {
                groupedImports.put(rule, new ArrayList<>());
            }
            groupedImports.put(NON_GROUP_RULE_GROUP, new ArrayList<>());

            final String samePackagePrefix = buildSamePackagePrefix(compUnit);
            for (final JRightPadded<J.Import> paddedImport : originalImports) {
                final String group = getImportGroup(paddedImport.getElement(), samePackagePrefix);
                groupedImports.get(group).add(paddedImport);
            }

            if (sortAlphabetically) {
                final Comparator<JRightPadded<J.Import>> comparator = (first, second) -> {
                    return compareImports(
                            first.getElement().getQualid().printTrimmed(getCursor()),
                            second.getElement().getQualid().printTrimmed(getCursor()));
                };
                for (final List<JRightPadded<J.Import>> groupImports : groupedImports.values()) {
                    groupImports.sort(comparator);
                }
            }

            final String firstWhitespace =
                    originalImports.get(0).getElement().getPrefix().getWhitespace();
            final List<JRightPadded<J.Import>> fixedImports = new ArrayList<>();
            boolean isFirstImport = true;
            for (final List<JRightPadded<J.Import>> groupImports : groupedImports.values()) {
                for (int index = 0; index < groupImports.size(); index++) {
                    final JRightPadded<J.Import> paddedImport = groupImports.get(index);
                    final String whitespace;
                    if (isFirstImport) {
                        whitespace = firstWhitespace;
                        isFirstImport = false;
                    }
                    else if (index == 0 && separateLineBetweenGroups) {
                        whitespace = DOUBLE_NEWLINE;
                    }
                    else {
                        whitespace = SINGLE_NEWLINE;
                    }
                    final J.Import imp = paddedImport.getElement();
                    final Space prefix = Space.build(whitespace, imp.getPrefix().getComments());
                    fixedImports.add(paddedImport.withElement(imp.withPrefix(prefix)));
                }
            }

            return fixedImports;
        }

        private String buildSamePackagePrefix(J.CompilationUnit compUnit) {
            String prefix = "";
            final J.Package packageDecl = compUnit.getPackageDeclaration();
            if (packageDecl != null && samePackageDomainsNumber != NO_SAME_PACKAGE) {
                final String[] domains = packageDecl.getPackageName().split(DOT_SPLIT_REGEX);
                if (domains.length >= samePackageDomainsNumber) {
                    prefix = String.join(DOMAIN_DELIMITER,
                            Arrays.asList(domains).subList(0, samePackageDomainsNumber))
                            + DOMAIN_DELIMITER;
                }
            }
            return prefix;
        }

        private String getImportGroup(J.Import imp, String samePackagePrefix) {
            final String importPath = imp.getQualid().printTrimmed(getCursor());
            final String bestMatch = findBetterPatternMatch(importPath);
            final String group;
            if (imp.isStatic() && rulesOrder.contains(STATIC_RULE_GROUP)) {
                group = STATIC_RULE_GROUP;
            }
            else if (!samePackagePrefix.isEmpty() && importPath.startsWith(samePackagePrefix)) {
                group = SAME_PACKAGE_RULE_GROUP;
            }
            else if (!bestMatch.isEmpty()) {
                group = bestMatch;
            }
            else if (rulesOrder.contains(THIRD_PARTY_PACKAGE_RULE_GROUP)
                    && thirdPartyPackageRegExp.matcher(importPath).find()) {
                group = THIRD_PARTY_PACKAGE_RULE_GROUP;
            }
            else {
                group = NON_GROUP_RULE_GROUP;
            }
            return group;
        }

        private String findBetterPatternMatch(String importPath) {
            String bestMatchGroup = "";
            int bestMatchLength = 0;
            int bestMatchStart = 0;
            for (final String group : rulesOrder) {
                final Pattern pattern;
                if (STANDARD_JAVA_PACKAGE_RULE_GROUP.equals(group)) {
                    pattern = standardPackageRegExp;
                }
                else if (SPECIAL_IMPORTS_RULE_GROUP.equals(group)) {
                    pattern = specialImportsRegExp;
                }
                else {
                    continue;
                }
                final Matcher matcher = pattern.matcher(importPath);
                while (matcher.find()) {
                    final int matchLength = matcher.end() - matcher.start();
                    final int matchStart = matcher.start();
                    if (matchLength > bestMatchLength
                            || matchLength == bestMatchLength && matchStart < bestMatchStart) {
                        bestMatchGroup = group;
                        bestMatchLength = matchLength;
                        bestMatchStart = matchStart;
                    }
                }
            }
            return bestMatchGroup;
        }

        private static int compareImports(String import1, String import2) {
            final String[] tokens1 = import1.split(DOT_SPLIT_REGEX);
            final String[] tokens2 = import2.split(DOT_SPLIT_REGEX);
            final int minLength = Math.min(tokens1.length, tokens2.length);
            int result = 0;
            for (int index = 0; index < minLength; index++) {
                result = tokens1[index].compareTo(tokens2[index]);
                if (result != 0) {
                    break;
                }
            }
            if (result == 0) {
                result = Integer.compare(tokens1.length, tokens2.length);
            }
            return result;
        }

    }

}
