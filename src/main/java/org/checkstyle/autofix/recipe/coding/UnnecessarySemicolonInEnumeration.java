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

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.checkstyle.autofix.marker.checks.UnnecessarySemicolonInEnumerationMarker;
import org.openrewrite.ExecutionContext;
import org.openrewrite.Recipe;
import org.openrewrite.TreeVisitor;
import org.openrewrite.java.JavaIsoVisitor;
import org.openrewrite.java.marker.TrailingComma;
import org.openrewrite.java.tree.Comment;
import org.openrewrite.java.tree.J;
import org.openrewrite.java.tree.JRightPadded;
import org.openrewrite.java.tree.Space;
import org.openrewrite.java.tree.Statement;

/**
 * Fixes Checkstyle UnnecessarySemicolonInEnumeration violations by removing
 * semicolons that are not needed in the body of an enum.
 */
public class UnnecessarySemicolonInEnumeration extends Recipe {

    private static final String LINE_BREAK = "\n";

    public UnnecessarySemicolonInEnumeration() {
    }

    @Override
    public String getDisplayName() {
        return "UnnecessarySemicolonInEnumeration recipe";
    }

    @Override
    public String getDescription() {
        return "Remove unnecessary semicolons from enum definitions.";
    }

    @Override
    public TreeVisitor<?, ExecutionContext> getVisitor() {
        return new UnnecessarySemicolonInEnumerationVisitor();
    }

    private final class UnnecessarySemicolonInEnumerationVisitor
            extends JavaIsoVisitor<ExecutionContext> {

        private UnnecessarySemicolonInEnumerationVisitor() {
        }

        @Override
        public J.Block visitBlock(J.Block block, ExecutionContext executionContext) {
            return removeSemicolons(super.visitBlock(block, executionContext));
        }

        private J.Block removeSemicolons(J.Block body) {
            final List<Statement> kept = new ArrayList<>();
            // Space of the removed semicolons, it moves to the next element that is kept.
            Space pending = Space.EMPTY;

            for (Statement statement : body.getStatements()) {
                if (!isReportedSemicolon(statement)) {
                    kept.add(statement.withPrefix(join(pending, statement.getPrefix())));
                    pending = Space.EMPTY;
                }
                else if (statement instanceof final J.EnumValueSet constants
                        && !constants.getEnums().isEmpty()) {
                    pending = getSpaceBeforeSemicolon(constants);
                    kept.add(withoutSemicolon(constants));
                }
                else {
                    pending = join(pending, statement.getPrefix());
                }
            }
            return body.withStatements(kept).withEnd(join(pending, body.getEnd()));
        }

        private boolean isReportedSemicolon(Statement statement) {
            final boolean semicolon;
            if (statement instanceof final J.EnumValueSet constants) {
                semicolon = constants.isTerminatedWithSemicolon();
            }
            else {
                semicolon = statement instanceof J.Empty;
            }
            return semicolon && isAtViolationLocation(statement);
        }

        private boolean isAtViolationLocation(Statement statement) {
            return statement.getMarkers()
                    .findFirst(UnnecessarySemicolonInEnumerationMarker.class)
                    .isPresent();
        }

        private Space getSpaceBeforeSemicolon(J.EnumValueSet constants) {
            final JRightPadded<J.EnumValue> last = constants.getPadding().getEnums().getLast();
            return last.getMarkers().findFirst(TrailingComma.class)
                    .map(TrailingComma::getSuffix)
                    .orElse(last.getAfter());
        }

        private J.EnumValueSet withoutSemicolon(J.EnumValueSet constants) {
            final List<JRightPadded<J.EnumValue>> enums =
                    new ArrayList<>(constants.getPadding().getEnums());
            enums.add(withoutTrailingSpace(enums.removeLast()));
            return constants.withTerminatedWithSemicolon(false).getPadding().withEnums(enums);
        }

        private JRightPadded<J.EnumValue> withoutTrailingSpace(JRightPadded<J.EnumValue> last) {
            final Optional<TrailingComma> comma =
                    last.getMarkers().findFirst(TrailingComma.class);
            final JRightPadded<J.EnumValue> result;
            if (comma.isPresent()) {
                result = last.withMarkers(last.getMarkers()
                        .setByType(comma.get().withSuffix(Space.EMPTY)));
            }
            else {
                result = last.withAfter(Space.EMPTY);
            }
            return result;
        }

        private Space join(Space first, Space second) {
            final List<Comment> comments = new ArrayList<>(first.getComments());
            final Space result;
            if (comments.isEmpty()) {
                result = second;
            }
            else {
                final Comment last = comments.removeLast();
                comments.add(last.withSuffix(
                        joinWhitespace(last.getSuffix(), second.getWhitespace())));
                comments.addAll(second.getComments());
                result = first.withComments(comments);
            }
            return result;
        }

        private String joinWhitespace(String first, String second) {
            final String result;
            // A line break must stay, it can be the end of a line comment.
            if (first.contains(LINE_BREAK) && !second.contains(LINE_BREAK)) {
                result = first;
            }
            else {
                result = second;
            }
            return result;
        }

    }

}
