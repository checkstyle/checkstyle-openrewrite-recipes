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

import static org.openrewrite.java.Assertions.java;

import org.junit.jupiter.api.Test;
import org.openrewrite.test.RecipeSpec;
import org.openrewrite.test.RewriteTest;

public class InputClassRenamerTest implements RewriteTest {

    public InputClassRenamerTest() {
    }

    @Override
    public void defaults(RecipeSpec spec) {
        spec.recipe(new InputClassRenamer());
    }

    @Test
    void alreadyRenamedAndDifferentPackageAndUnresolved() {
        final String alreadyRenamed =
                """
                package alpha;

                public class OutputAlreadyRenamed {
                    public static final int KEEP = 1;
                }
                """;
        final String plainClass =
                """
                package other;

                public class PlainClass {
                    int value() {
                        final int InputSelfDeclared = 3;
                        return InputSelfDeclared;
                    }
                }
                """;
        rewriteRun(
                java(alreadyRenamed),
                java(plainClass)
        );
    }

    @Test
    void multipleFilesInterfacesAndShadowing() {
        final String contractBefore =
                """
                package alpha;

                public interface InputContract {
                    int VALUE = 7;
                }
                """;
        final String contractAfter =
                """
                package alpha;

                public interface OutputContract {
                    int VALUE = 7;
                }
                """;
        final String targetBefore =
                """
                package alpha;

                public class InputTarget {
                    public static final int TARGET_CONST = 42;

                    public static class InnerType {
                    }

                    public InputTarget() {
                    }
                }
                """;
        final String targetAfter =
                """
                package alpha;

                public class OutputTarget {
                    public static final int TARGET_CONST = 42;

                    public static class InnerType {
                    }

                    public OutputTarget() {
                    }
                }
                """;
        final String consumerBefore =
                """
                package beta;

                import static alpha.InputTarget.TARGET_CONST;

                import alpha.InputContract;
                import alpha.InputTarget;
                import alpha.InputTarget.InnerType;

                public class InputConsumer implements InputContract {

                    private final InputTarget field = new InputTarget();

                    public InnerType build(InputTarget input) {
                        final int InputTarget = TARGET_CONST + VALUE;
                        return input == field && InputTarget > 0 ? new InnerType() : null;
                    }

                    public static class Other {
                    }
                }
                """;
        final String consumerAfter =
                """
                package beta;

                import static alpha.OutputTarget.TARGET_CONST;

                import alpha.OutputContract;
                import alpha.OutputTarget;
                import alpha.OutputTarget.InnerType;

                public class OutputConsumer implements OutputContract {

                    private final OutputTarget field = new OutputTarget();

                    public InnerType build(OutputTarget input) {
                        final int InputTarget = TARGET_CONST + VALUE;
                        return input == field && InputTarget > 0 ? new InnerType() : null;
                    }

                    public static class Other {
                    }
                }
                """;
        rewriteRun(
                java(contractBefore, contractAfter),
                java(targetBefore, targetAfter),
                java(consumerBefore, consumerAfter)
        );
    }

    @Test
    void selfDeclaredImportsAndReferences() {
        final String before =
                """
                package example;

                import static example.InputSelfDeclared.*;
                import static example.InputSelfDeclared.InnerConst.SELF_CONST;

                import example.InputSelfDeclared.InnerConst;
                import java.io.InputStream;

                // InputSelfDeclared stays untouched in comments
                public class InputSelfDeclared {

                    public static final int OUTER_CONST = 1;
                    private static final String NAME = "InputSelfDeclared";
                    private InputSelfDeclared selfField;
                    private InputStream stream;

                    public InputSelfDeclared(InputSelfDeclared other) {
                        this.selfField = other;
                    }

                    public static class InnerConst {
                        public static final int SELF_CONST = -1;
                    }

                    public static class Sub extends InputSelfDeclared.InnerConst {
                    }

                    public static class InputNested {
                    }

                    InputSelfDeclared copy(InputSelfDeclared param,
                                           java.util.List<InputSelfDeclared> items) {
                        final InputSelfDeclared local = new InputSelfDeclared(param);
                        final InputNested nested = new InputNested();
                        return local == null ? null : items.get(
                                InputSelfDeclared.OUTER_CONST
                                + SELF_CONST
                                + nested.hashCode() * 0);
                    }

                    int shadowed() {
                        final int InputSelfDeclared = 0;
                        return InputSelfDeclared;
                    }

                    String InputHelper() {
                        return NAME + InnerConst.SELF_CONST + stream;
                    }
                }
                """;
        final String after =
                """
                package example;

                import static example.OutputSelfDeclared.*;
                import static example.OutputSelfDeclared.InnerConst.SELF_CONST;

                import example.OutputSelfDeclared.InnerConst;
                import java.io.InputStream;

                // InputSelfDeclared stays untouched in comments
                public class OutputSelfDeclared {

                    public static final int OUTER_CONST = 1;
                    private static final String NAME = "InputSelfDeclared";
                    private OutputSelfDeclared selfField;
                    private InputStream stream;

                    public OutputSelfDeclared(OutputSelfDeclared other) {
                        this.selfField = other;
                    }

                    public static class InnerConst {
                        public static final int SELF_CONST = -1;
                    }

                    public static class Sub extends OutputSelfDeclared.InnerConst {
                    }

                    public static class OutputNested {
                    }

                    OutputSelfDeclared copy(OutputSelfDeclared param,
                                           java.util.List<OutputSelfDeclared> items) {
                        final OutputSelfDeclared local = new OutputSelfDeclared(param);
                        final OutputNested nested = new OutputNested();
                        return local == null ? null : items.get(
                                OutputSelfDeclared.OUTER_CONST
                                + SELF_CONST
                                + nested.hashCode() * 0);
                    }

                    int shadowed() {
                        final int InputSelfDeclared = 0;
                        return InputSelfDeclared;
                    }

                    String InputHelper() {
                        return NAME + InnerConst.SELF_CONST + stream;
                    }
                }
                """;
        rewriteRun(
                java(before, after)
        );
    }

}
