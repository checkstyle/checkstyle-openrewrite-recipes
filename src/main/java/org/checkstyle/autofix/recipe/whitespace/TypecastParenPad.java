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

package org.checkstyle.autofix.recipe.whitespace;

import java.util.ArrayList;
import java.util.List;

import org.checkstyle.autofix.marker.checks.TypecastParenPadMarker;
import org.checkstyle.autofix.parser.CheckConfiguration;
import org.openrewrite.ExecutionContext;
import org.openrewrite.Recipe;
import org.openrewrite.TreeVisitor;
import org.openrewrite.java.JavaIsoVisitor;
import org.openrewrite.java.tree.Comment;
import org.openrewrite.java.tree.J;
import org.openrewrite.java.tree.JRightPadded;
import org.openrewrite.java.tree.Space;
import org.openrewrite.java.tree.TypeTree;

/**
 * Fixes Checkstyle TypecastParenPad violations by correcting the padding
 * inside type cast parentheses.
 */
public class TypecastParenPad extends Recipe {

    private static final String OPTION_PROPERTY = "option";
    private static final String OPTION_SPACE = "space";
    private static final String OPTION_NOSPACE = "nospace";

    private final CheckConfiguration config;

    public TypecastParenPad(CheckConfiguration config) {
        this.config = config;
    }

    @Override
    public String getDisplayName() {
        return "TypecastParenPad recipe";
    }

    @Override
    public String getDescription() {
        return "Fixes padding inside type cast parentheses.";
    }

    @Override
    public TreeVisitor<?, ExecutionContext> getVisitor() {
        return new TypecastParenPadVisitor();
    }

    private final class TypecastParenPadVisitor extends JavaIsoVisitor<ExecutionContext> {

        private TypecastParenPadVisitor() {
        }

        @Override
        public J.TypeCast visitTypeCast(J.TypeCast typeCast, ExecutionContext executionContext) {
            J.TypeCast result = super.visitTypeCast(typeCast, executionContext);
            if (result.getMarkers().findFirst(TypecastParenPadMarker.class).isPresent()) {
                result = result.withClazz(fixPadding(result.getClazz()));
            }
            return result;
        }

        private J.ControlParentheses<TypeTree> fixPadding(
                J.ControlParentheses<TypeTree> parentheses) {
            final String padding = getDesiredPadding();
            final JRightPadded<TypeTree> paddedType = parentheses.getPadding().getTree();
            final TypeTree type = paddedType.getElement();
            final Space afterLeftParen = type.getPrefix();
            final TypeTree fixedType = type.withPrefix(afterLeftParen.withWhitespace(
                    replaceSpaces(afterLeftParen.getWhitespace(), padding)));

            return parentheses.getPadding().withTree(paddedType
                    .withElement(fixedType)
                    .withAfter(fixBeforeRightParen(paddedType.getAfter(), padding)));
        }

        private Space fixBeforeRightParen(Space space, String padding) {
            final String whitespace = space.getLastWhitespace();
            final String fixedWhitespace = replaceSpaces(whitespace, padding);
            Space result = space;
            if (!fixedWhitespace.equals(whitespace)) {
                result = withLastWhitespace(space, fixedWhitespace);
            }
            return result;
        }

        private Space withLastWhitespace(Space space, String whitespace) {
            final Space result;
            if (space.getComments().isEmpty()) {
                result = space.withWhitespace(whitespace);
            }
            else {
                final List<Comment> comments = new ArrayList<>(space.getComments());
                final Comment lastComment = comments.removeLast();
                comments.add(lastComment.withSuffix(whitespace));
                result = space.withComments(comments);
            }
            return result;
        }

        // Line breaks are kept: joining lines could move ')' into a single-line comment.
        private String replaceSpaces(String whitespace, String padding) {
            final String result;
            if (whitespace.contains("\n")) {
                result = whitespace;
            }
            else {
                result = padding;
            }
            return result;
        }

        private String getDesiredPadding() {
            final String option = config.getPropertyOrDefault(OPTION_PROPERTY, OPTION_NOSPACE);
            final String result;
            if (OPTION_SPACE.equalsIgnoreCase(option.trim())) {
                result = " ";
            }
            else {
                result = "";
            }
            return result;
        }

    }

}
