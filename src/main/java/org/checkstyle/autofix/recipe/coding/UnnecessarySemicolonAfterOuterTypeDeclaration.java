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

import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

import org.checkstyle.autofix.marker.checks.UnnecessarySemicolonAfterOuterTypeDeclarationMarker;
import org.openrewrite.ExecutionContext;
import org.openrewrite.Recipe;
import org.openrewrite.TreeVisitor;
import org.openrewrite.java.JavaIsoVisitor;
import org.openrewrite.java.tree.J;
import org.openrewrite.java.tree.Space;

/**
 * Fixes Checkstyle UnnecessarySemicolonAfterOuterTypeDeclaration violations
 * by removing the unnecessary semicolon after a top-level type declaration.
 */
public class UnnecessarySemicolonAfterOuterTypeDeclaration extends Recipe {

    public UnnecessarySemicolonAfterOuterTypeDeclaration() {
    }

    @Override
    public String getDisplayName() {
        return "UnnecessarySemicolonAfterOuterTypeDeclaration recipe";
    }

    @Override
    public String getDescription() {
        return "Remove unnecessary semicolons after outer type declarations.";
    }

    @Override
    public TreeVisitor<?, ExecutionContext> getVisitor() {
        return new UnnecessarySemicolonAfterOuterTypeDeclarationVisitor();
    }

    private final class UnnecessarySemicolonAfterOuterTypeDeclarationVisitor
        extends JavaIsoVisitor<ExecutionContext> {

        private final Map<Space, Integer> spacesToClean = new IdentityHashMap<>();

        private UnnecessarySemicolonAfterOuterTypeDeclarationVisitor() {
        }

        @Override
        public J.CompilationUnit visitCompilationUnit(J.CompilationUnit compilationUnit,
                                                      ExecutionContext executionContext) {
            final String source = compilationUnit.printAll();
            for (J.ClassDeclaration clazz : compilationUnit.getClasses()) {
                final List<UnnecessarySemicolonAfterOuterTypeDeclarationMarker> markers =
                    clazz.getMarkers()
                        .findAll(UnnecessarySemicolonAfterOuterTypeDeclarationMarker.class);
                int kindSemicolons = 0;
                int eofSemicolons = 0;
                for (UnnecessarySemicolonAfterOuterTypeDeclarationMarker marker : markers) {
                    if (marker.violation().getLine() < findClassLine(clazz, source)) {
                        kindSemicolons = kindSemicolons + 1;
                    }
                    else {
                        eofSemicolons = eofSemicolons + 1;
                    }
                }
                spacesToClean.put(clazz.getPadding().getKind().getPrefix(),
                    kindSemicolons);
                spacesToClean.put(compilationUnit.getEof(), eofSemicolons);
            }
            return super.visitCompilationUnit(compilationUnit, executionContext);
        }

        @Override
        public Space visitSpace(Space space, Space.Location loc,
                                ExecutionContext executionContext) {
            Space result = space;
            final int count = spacesToClean.getOrDefault(space, 0);
            if (space.getWhitespace().contains(";")) {
                result = removeSemicolons(space, count);
            }
            return result;
        }

        private int findClassLine(J.ClassDeclaration clazz, String source) {
            final int classIndex = source.lastIndexOf(clazz.getSimpleName());
            return source.substring(0, classIndex).split("\n").length;
        }

        private Space removeSemicolons(Space space, int count) {
            String whitespace = space.getWhitespace();
            for (int index = 0; index < count; index = index + 1) {
                final int semicolonIndex = whitespace.indexOf(';');
                whitespace = whitespace.substring(0, semicolonIndex)
                    + whitespace.substring(semicolonIndex + 1);
            }
            return space.withWhitespace(whitespace);
        }

    }

}
