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

import org.checkstyle.autofix.marker.checks.UnnecessarySemicolonInTryWithResourcesMarker;
import org.openrewrite.ExecutionContext;
import org.openrewrite.Recipe;
import org.openrewrite.TreeVisitor;
import org.openrewrite.java.JavaIsoVisitor;
import org.openrewrite.java.tree.J;

/**
 * Fixes Checkstyle UnnecessarySemicolonInTryWithResources violations by removing
 * the semicolon after the last resource of a try-with-resources statement.
 */
public class UnnecessarySemicolonInTryWithResources extends Recipe {

    public UnnecessarySemicolonInTryWithResources() {
    }

    @Override
    public String getDisplayName() {
        return "UnnecessarySemicolonInTryWithResources recipe";
    }

    @Override
    public String getDescription() {
        return "Remove the unnecessary semicolon after the last resource "
                + "of a try-with-resources statement.";
    }

    @Override
    public TreeVisitor<?, ExecutionContext> getVisitor() {
        return new UnnecessarySemicolonInTryWithResourcesVisitor();
    }

    private final class UnnecessarySemicolonInTryWithResourcesVisitor
            extends JavaIsoVisitor<ExecutionContext> {

        private UnnecessarySemicolonInTryWithResourcesVisitor() {
        }

        @Override
        public J.Try.Resource visitTryResource(J.Try.Resource resource,
                                               ExecutionContext executionContext) {
            J.Try.Resource result = super.visitTryResource(resource, executionContext);
            final J.Try tryStatement = getCursor().firstEnclosingOrThrow(J.Try.class);

            if (isAtViolationLocation(tryStatement) && isLastResource(tryStatement, resource)) {
                result = result.withTerminatedWithSemicolon(false);
            }
            return result;
        }

        private boolean isAtViolationLocation(J.Try tryStatement) {
            return tryStatement.getMarkers()
                    .findFirst(UnnecessarySemicolonInTryWithResourcesMarker.class)
                    .isPresent();
        }

        private boolean isLastResource(J.Try tryStatement, J.Try.Resource resource) {
            return tryStatement.getResources().getLast().isScope(resource);
        }

    }

}
