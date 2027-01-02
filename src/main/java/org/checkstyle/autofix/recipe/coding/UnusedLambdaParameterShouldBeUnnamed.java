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

import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

import org.checkstyle.autofix.marker.checks.UnusedLambdaParameterShouldBeUnnamedMarker;
import org.openrewrite.ExecutionContext;
import org.openrewrite.Preconditions;
import org.openrewrite.Recipe;
import org.openrewrite.TreeVisitor;
import org.openrewrite.java.JavaIsoVisitor;
import org.openrewrite.java.search.UsesJavaVersion;
import org.openrewrite.java.tree.J;
import org.openrewrite.java.tree.JavaType;

/**
 * Renames unused lambda parameters to the unnamed variable {@code _}.
 *
 * <p>Only sources targeting Java 22 or newer are changed, because older versions
 * do not support unnamed variables without preview features.</p>
 *
 * <p>Limitation: files containing a lambda whose first of several untyped
 * parameters is already {@code _}, such as {@code (_, y)}, are not supported,
 * because the Java 21 parser cannot print them back unchanged.</p>
 */
public class UnusedLambdaParameterShouldBeUnnamed extends Recipe {

    private static final String UNNAMED = "_";

    private static final int MIN_JAVA_VERSION = 22;

    public UnusedLambdaParameterShouldBeUnnamed() {
    }

    @Override
    public String getDisplayName() {
        return "UnusedLambdaParameterShouldBeUnnamed recipe";
    }

    @Override
    public String getDescription() {
        return "Renames unused lambda parameters to an unnamed variable.";
    }

    @Override
    public TreeVisitor<?, ExecutionContext> getVisitor() {
        return Preconditions.check(new UsesJavaVersion<>(MIN_JAVA_VERSION),
                new UnusedLambdaParameterVisitor());
    }

    private static final class UnusedLambdaParameterVisitor
            extends JavaIsoVisitor<ExecutionContext> {

        private static final String QUOTE = "'";

        private UnusedLambdaParameterVisitor() {
        }

        @Override
        public J.Lambda visitLambda(J.Lambda lambda, ExecutionContext executionContext) {
            final J.Lambda visited = super.visitLambda(lambda, executionContext);
            final J.Lambda.Parameters parameters = visited.getParameters();

            return visited.withParameters(parameters.withParameters(
                    parameters.getParameters().stream()
                            .map(parameter -> renameParameter(visited, parameter))
                            .toList()));
        }

        private static J renameParameter(J.Lambda lambda, J parameter) {
            J result = parameter;
            if (parameter instanceof final J.VariableDeclarations declarations) {
                result = declarations.withVariables(declarations.getVariables().stream()
                        .map(variable -> rename(lambda, variable))
                        .toList());
            }
            return result;
        }

        private static J.VariableDeclarations.NamedVariable rename(J.Lambda lambda,
                J.VariableDeclarations.NamedVariable variable) {
            final String name = variable.getSimpleName();
            J.VariableDeclarations.NamedVariable result = variable;
            // "_[]" and "_ = value" do not compile, so such parameters are left as they are
            if (isReported(lambda, name)
                    && variable.getDimensionsAfterName().isEmpty()
                    && !isAssigned(lambda, name)) {
                final JavaType.Variable type = variable.getVariableType();
                J.Identifier identifier = variable.getName().withSimpleName(UNNAMED);
                JavaType.Variable renamedType = null;
                if (type != null) {
                    renamedType = type.withName(UNNAMED);
                    identifier = identifier.withFieldType(renamedType);
                }
                result = variable.withName(identifier).withVariableType(renamedType);
            }
            return result;
        }

        private static boolean isReported(J.Lambda lambda, String name) {
            final List<UnusedLambdaParameterShouldBeUnnamedMarker> markers = lambda.getMarkers()
                    .findAll(UnusedLambdaParameterShouldBeUnnamedMarker.class);
            return markers.stream().anyMatch(marker -> {
                return marker.violation().getMessage().contains(QUOTE + name + QUOTE);
            });
        }

        private static boolean isAssigned(J.Lambda lambda, String name) {
            final AtomicBoolean assigned = new AtomicBoolean();
            new JavaIsoVisitor<AtomicBoolean>() {
                @Override
                public J.Assignment visitAssignment(J.Assignment assignment,
                        AtomicBoolean found) {
                    if (assignment.getVariable() instanceof final J.Identifier identifier
                            && identifier.getSimpleName().equals(name)) {
                        found.set(true);
                    }
                    return super.visitAssignment(assignment, found);
                }
            }.visit(lambda.getBody(), assigned);
            return assigned.get();
        }

    }

}
