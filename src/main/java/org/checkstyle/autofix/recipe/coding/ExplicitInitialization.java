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

import org.checkstyle.autofix.marker.checks.ExplicitInitializationMarker;
import org.openrewrite.ExecutionContext;
import org.openrewrite.Recipe;
import org.openrewrite.TreeVisitor;
import org.openrewrite.java.JavaIsoVisitor;
import org.openrewrite.java.tree.J;

public class ExplicitInitialization extends Recipe {

    public ExplicitInitialization() {
    }

    @Override
    public String getDescription() {
        return "Removes explicit initialization of fields to their default values.";
    }

    @Override
    public String getDisplayName() {
        return "ExplicitInitialization recipe";
    }

    @Override
    public TreeVisitor<?, ExecutionContext> getVisitor() {
        return new ExplicitInitializationVisitor();
    }

    private final class ExplicitInitializationVisitor extends JavaIsoVisitor<ExecutionContext> {

        private ExplicitInitializationVisitor() {
        }

        @Override
        public J.VariableDeclarations.NamedVariable visitVariable(
                J.VariableDeclarations.NamedVariable variable,
                ExecutionContext executionContext) {
            J.VariableDeclarations.NamedVariable result =
                    super.visitVariable(variable, executionContext);
            if (isViolationMarked(result)) {
                result = result.withInitializer(null);
            }
            return result;
        }

        private boolean isViolationMarked(J.VariableDeclarations.NamedVariable variable) {
            return variable.getMarkers().findFirst(ExplicitInitializationMarker.class).isPresent();
        }

    }

}
