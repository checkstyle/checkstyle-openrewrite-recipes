# checkstyle-openrewrite-recipes
This OpenRewrite recipe automatically fixes Checkstyle violations in your Java project by analyzing the Checkstyle report and applying code transformations to resolve common issues.

## Prerequisites
You need a Java project that already has the Checkstyle plugin configured and running.

## Setup
First, add the OpenRewrite plugin and our autofix recipe dependency to your build configuration.

### Example:
```xml
<plugin>
  <groupId>org.openrewrite.maven</groupId>
  <artifactId>rewrite-maven-plugin</artifactId>
  <version>${rewrite.maven.plugin}</version>
  <configuration>
    <activeRecipes>
      <recipe>CheckstyleAutoFix</recipe>
    </activeRecipes>
  </configuration>
  <dependencies>
    <dependency>
      <groupId>com.puppycrawl.tools</groupId>
      <artifactId>checkstyle-openrewrite-recipes</artifactId>
      <version>1.0.0</version>
    </dependency>
  </dependencies>
</plugin>
```
## Configuration
Create a `rewrite.yml` file in your project root:

```yml
---
type: specs.openrewrite.org/v1beta/recipe
name: CheckstyleAutoFix
displayName: Checkstyle Auto Fix
description: Automatically fix Checkstyle violations
recipeList:
  - org.checkstyle.autofix.CheckstyleAutoFix:
      violationReportPath: "target/checkstyle/checkstyle-report.xml"
      configurationPath: "config/checkstyle.xml"
      propertiesPath: "config/checkstyle.properties"
```

Parameters:
- `violationReportPath`: Path to Checkstyle XML report (required)
- `configurationPath`: Path to Checkstyle configuration file (required)
- `propertiesPath`: Path to Checkstyle properties file (optional)

## How to use it
The autofix process works in two steps: first generate a Checkstyle report, then run the autofix recipe.
```
mvn checkstyle:check    # Generate the violation report
mvn rewrite:run         # Apply the fixes
```
## OpenRewrite Recipe Coverage for Checkstyle Checks

This table tracks the auto-fix support status of OpenRewrite recipes for each Checkstyle check. Organized by Checkstyle categories, it helps contributors identify which checks are:

- Fully supported via auto-fix
- Partially supported
- Not feasible to auto-fix

### Status Legend

| Status | Meaning |
|--------|---------|
| 🟢 | **Implemented** – Recipes have been created for these checks |
| 🟡 | **Partial Coverage** – Recipes exist but only cover specific violation scenarios |
| 🔵 | **Planned** – Feasible to implement, but no recipe exists yet |
| 🔴 | **Not Supported** – Cannot be implemented or not feasible to auto-fix |
| ⚪ | **Pending Review** – Automatically detected requires human review to determine feasibility |

### Annotations

| Status | Check                                                                                                                        | Coverage Notes |
|--------|------------------------------------------------------------------------------------------------------------------------------|----------------|
| 🟢     | [`AnnotationLocation`](https://github.com/checkstyle/checkstyle-openrewrite-recipes/blob/main/src/main/java/org/checkstyle/autofix/recipe/annotation/AnnotationLocation.java)       |                |
| 🟢     | [`AnnotationOnSameLine`](https://github.com/checkstyle/checkstyle-openrewrite-recipes/blob/main/src/main/java/org/checkstyle/autofix/recipe/annotation/AnnotationOnSameLine.java) |                |
| 🔴     | [`AnnotationUseStyle`](https://checkstyle.sourceforge.io/checks/annotation/annotationusestyle.html#AnnotationUseStyle)       | Standardize annotation syntax |
| 🟢     | [`MissingDeprecated`](https://github.com/checkstyle/checkstyle-openrewrite-recipes/blob/main/src/main/java/org/checkstyle/autofix/recipe/annotation/MissingDeprecated.java)         |                |
| 🟢     | [`MissingOverride`](https://github.com/checkstyle/checkstyle-openrewrite-recipes/blob/main/src/main/java/org/checkstyle/autofix/recipe/annotation/MissingOverride.java)               |                |
| 🔵     | [`MissingOverrideOnRecordAccessor`](https://checkstyle.sourceforge.io/checks/annotation/missingoverrideonrecordaccessor.html#MissingOverrideOnRecordAccessor) |                |
| 🔵     | [`OpenjdkAnnotationLocation`](https://checkstyle.sourceforge.io/checks/annotation/openjdkannotationlocation.html#OpenjdkAnnotationLocation)         |                |
| 🔵     | [`PackageAnnotation`](https://checkstyle.sourceforge.io/checks/annotation/packageannotation.html#PackageAnnotation)         |                |
| 🔴     | [`SuppressWarnings`](https://checkstyle.sourceforge.io/checks/annotation/suppresswarnings.html#SuppressWarnings)           | Remove inappropriate suppressions |
| 🔴     | [`SuppressWarningsHolder`](https://checkstyle.sourceforge.io/checks/annotation/suppresswarningsholder.html#SuppressWarningsHolder) | Infrastructural module for SuppressWarningsFilter |

### Block Checks

| Status | Check                                                                                                                        | Coverage Notes |
|--------|------------------------------------------------------------------------------------------------------------------------------|----------------|
| 🔴     | [`AvoidNestedBlocks`](https://checkstyle.sourceforge.io/checks/blocks/avoidnestedblocks.html#AvoidNestedBlocks)             | Requires code restructuring |
| 🔵     | [`EmptyBlock`](https://checkstyle.sourceforge.io/checks/blocks/emptyblock.html#EmptyBlock)                                  |                |
| 🔵     | [`EmptyCatchBlock`](https://checkstyle.sourceforge.io/checks/blocks/emptycatchblock.html#EmptyCatchBlock)                   |                |
| 🔵     | [`GoogleRightCurly`](https://checkstyle.org/checks/blocks/googlerightcurly.html#GoogleRightCurly) | |
| 🔵     | [`LeftCurly`](https://checkstyle.sourceforge.io/checks/blocks/leftcurly.html#LeftCurly)                                     |                |
| 🔵     | [`NeedBraces`](https://checkstyle.sourceforge.io/checks/blocks/needbraces.html#NeedBraces)                                  |                |
| 🔵     | [`RightCurly`](https://checkstyle.sourceforge.io/checks/blocks/rightcurly.html#RightCurly)                                  |                |


### Class Design

| Status | Check                                                                                                                        | Coverage Notes |
|--------|------------------------------------------------------------------------------------------------------------------------------|----------------|
| 🔴     | [`DesignForExtension`](https://checkstyle.sourceforge.io/checks/design/designforextension.html#DesignForExtension)         | Requires design decisions (final/abstract) |
| 🟢     | [`FinalClass`](https://github.com/checkstyle/checkstyle-openrewrite-recipes/blob/main/src/main/java/org/checkstyle/autofix/recipe/design/FinalClass.java)                                 |                |
| 🔵     | [`HideUtilityClassConstructor`](https://checkstyle.sourceforge.io/checks/design/hideutilityclassconstructor.html#HideUtilityClassConstructor) |                |
| 🔵     | [`InnerTypeLast`](https://checkstyle.sourceforge.io/checks/design/innertypelast.html#InnerTypeLast)                        |                |
| 🔴     | [`InterfaceIsType`](https://checkstyle.sourceforge.io/checks/design/interfaceistype.html#InterfaceIsType)                  | Remove non-type interface members |
| 🔴     | [`MutableException`](https://checkstyle.org/checks/design/mutableexception.html#MutableException)               | Make exception fields final |
| 🔴     | [`OneTopLevelClass`](https://checkstyle.sourceforge.io/checks/design/onetoplevelclass.html#OneTopLevelClass)               | Split into separate files |
| 🔵     | [`SealedShouldHavePermitsList`](https://checkstyle.sourceforge.io/checks/design/sealedshouldhavepermitslist.html#SealedShouldHavePermitsList) |                |
| 🔴     | [`ThrowsCount`](https://checkstyle.sourceforge.io/checks/design/throwscount.html#ThrowsCount)                              | Reduce throws declarations |
| 🔴     | [`VisibilityModifier`](https://checkstyle.sourceforge.io/checks/design/visibilitymodifier.html#VisibilityModifier)         | Change visibility modifiers |


### Coding

| Status | Check                                                                                                                        | Coverage Notes |
|--------|------------------------------------------------------------------------------------------------------------------------------|----------------|
| 🟢     | [`ArrayTrailingComma`](https://github.com/checkstyle/checkstyle-openrewrite-recipes/blob/main/src/main/java/org/checkstyle/autofix/recipe/coding/ArrayTrailingComma.java)         |                |
| 🔴     | [`AvoidDoubleBraceInitialization`](https://checkstyle.sourceforge.io/checks/coding/avoiddoublebraceinitialization.html#AvoidDoubleBraceInitialization) | Requires refactoring initialization logic |
| 🔴     | [`AvoidInlineConditionals`](https://checkstyle.sourceforge.io/checks/coding/avoidinlineconditionals.html#AvoidInlineConditionals) | Requires extracting to if-else statements |
| 🟢     | [`AvoidNoArgumentSuperConstructorCall`](https://github.com/checkstyle/checkstyle-openrewrite-recipes/blob/main/src/main/java/org/checkstyle/autofix/recipe/coding/AvoidNoArgumentSuperConstructorCall.java) |                |
| 🟢     | [`ConstructorsDeclarationGrouping`](https://github.com/checkstyle/checkstyle-openrewrite-recipes/blob/main/src/main/java/org/checkstyle/autofix/recipe/coding/ConstructorsDeclarationGrouping.java) |                |
| 🔴     | [`CovariantEquals`](https://checkstyle.sourceforge.io/checks/coding/covariantequals.html#CovariantEquals)                   | Requires implementing proper equals(Object) |
| 🔵     | [`DeclarationOrder`](https://checkstyle.sourceforge.io/checks/coding/declarationorder.html#DeclarationOrder)               |                |
| 🔵     | [`DefaultComesLast`](https://checkstyle.sourceforge.io/checks/coding/defaultcomeslast.html#DefaultComesLast)               |                |
| 🟢     | [`EmptyStatement`](https://github.com/checkstyle/checkstyle-openrewrite-recipes/blob/main/src/main/java/org/checkstyle/autofix/recipe/coding/EmptyStatement.java)                     |                |
| 🔵     | [`EqualsAvoidNull`](https://checkstyle.sourceforge.io/checks/coding/equalsavoidnull.html#EqualsAvoidNull)                 |                |
| 🔴     | [`EqualsHashCode`](https://checkstyle.sourceforge.io/checks/coding/equalshashcode.html#EqualsHashCode)                     | Implement proper equals/hashCode pair |
| 🔴     | [`ExceptionThrowShouldUseContext`](https://checkstyle.org/checks/coding/exceptionthrowshouldusecontext.html#ExceptionThrowShouldUseContext) | Requires adding contextual exception message |
| 🟡     | [`ExplicitInitialization`](https://github.com/checkstyle/checkstyle-openrewrite-recipes/blob/main/src/main/java/org/checkstyle/autofix/recipe/coding/ExplicitInitialization.java) | Fields in classes that extend another class are not changed, because a superclass constructor may set them before their initializers run. |
| 🔵     | [`ExpressionOverBlockLambda`](https://checkstyle.org/checks/coding/expressionoverblocklambda.html#ExpressionOverBlockLambda) | |
| 🔴     | [`FallThrough`](https://checkstyle.sourceforge.io/checks/coding/fallthrough.html#FallThrough)                             | Add break statements or intentional comments |
| 🟢     | [`FinalLocalVariable`](https://github.com/checkstyle/checkstyle-openrewrite-recipes/blob/main/src/main/java/org/checkstyle/autofix/recipe/coding/FinalLocalVariable.java)         |                |
| 🔵     | [`FinalPatternVariable`](https://checkstyle.org/checks/coding/finalpatternvariable.html#FinalPatternVariable) | |
| 🔴     | [`HiddenField`](https://checkstyle.sourceforge.io/checks/coding/hiddenfield.html#HiddenField)                             | Rename variables or use this. prefix |
| 🔴     | [`IllegalCatch`](https://checkstyle.sourceforge.io/checks/coding/illegalcatch.html#IllegalCatch)                           | Change catch block exception types |
| 🔴     | [`IllegalInstantiation`](https://checkstyle.sourceforge.io/checks/coding/illegalinstantiation.html#IllegalInstantiation)   | Replace with factory methods |
| 🔴     | [`IllegalSymbol`](https://checkstyle.sourceforge.io/checks/coding/illegalsymbol.html#IllegalSymbol) |                |
| 🔴     | [`IllegalThrows`](https://checkstyle.sourceforge.io/checks/coding/illegalthrows.html#IllegalThrows)                       | Change throws declarations |
| 🔴     | [`IllegalToken`](https://checkstyle.sourceforge.io/checks/coding/illegaltoken.html#IllegalToken)                         | Replace illegal tokens |
| 🔴     | [`IllegalTokenText`](https://checkstyle.sourceforge.io/checks/coding/illegaltokentext.html#IllegalTokenText)               | Change token text |
| 🔴     | [`IllegalType`](https://checkstyle.sourceforge.io/checks/coding/illegaltype.html#IllegalType)                             | Replace with allowed types |
| 🔴     | [`InnerAssignment`](https://checkstyle.sourceforge.io/checks/coding/innerassignment.html#InnerAssignment)                 | Extract assignments to separate statements |
| 🔴     | [`MagicNumber`](https://checkstyle.sourceforge.io/checks/coding/magicnumber.html#MagicNumber)                             | Extract to named constants |
| 🔴     | [`MatchXpath`](https://checkstyle.sourceforge.io/checks/coding/matchxpath.html#MatchXpath)                               | Context-dependent XPath violations |
| 🔴     | [`MissingCtor`](https://checkstyle.sourceforge.io/checks/coding/missingctor.html#MissingCtor)                             | Add explicit constructor |
| 🔵     | [`MissingNullCaseInSwitch`](https://checkstyle.sourceforge.io/checks/coding/missingnullcaseinswitch.html#MissingNullCaseInSwitch) |                |
| 🟢     | [`MissingSwitchDefault`](https://github.com/checkstyle/checkstyle-openrewrite-recipes/blob/main/src/main/java/org/checkstyle/autofix/recipe/coding/MissingSwitchDefault.java)   |                |
| 🔴     | [`ModifiedControlVariable`](https://checkstyle.sourceforge.io/checks/coding/modifiedcontrolvariable.html#ModifiedControlVariable) | Restructure loop logic |
| 🔴     | [`MultipleStringLiterals`](https://checkstyle.sourceforge.io/checks/coding/multiplestringliterals.html#MultipleStringLiterals) | Extract to constants |
| 🔵     | [`MultipleVariableDeclarations`](https://checkstyle.sourceforge.io/checks/coding/multiplevariabledeclarations.html#MultipleVariableDeclarations) |                |
| 🔴     | [`NestedForDepth`](https://checkstyle.sourceforge.io/checks/coding/nestedfordepth.html#NestedForDepth)                   | Requires loop restructuring |
| 🔴     | [`NestedIfDepth`](https://checkstyle.sourceforge.io/checks/coding/nestedifdepth.html#NestedIfDepth)                       | Requires conditional restructuring |
| 🔴     | [`NestedTryDepth`](https://checkstyle.sourceforge.io/checks/coding/nestedtrydepth.html#NestedTryDepth)                   | Requires exception handling restructuring |
| 🔵     | [`NoArrayTrailingComma`](https://checkstyle.sourceforge.io/checks/coding/noarraytrailingcomma.html#NoArrayTrailingComma) |                |
| 🔵     | [`NoCauseGetMessageInExceptionConstructor`](https://checkstyle.org/checks/coding/nocausegetmessageinexceptionconstructor.html#NoCauseGetMessageInExceptionConstructor) | Automatable only when the thrown exception has a compatible cause constructor |
| 🔴     | [`NoClone`](https://checkstyle.sourceforge.io/checks/coding/noclone.html#NoClone)                                       | Remove clone() method |
| 🔵     | [`NoEnumTrailingComma`](https://checkstyle.sourceforge.io/checks/coding/noenumtrailingcomma.html#NoEnumTrailingComma)     |                |
| 🔴     | [`NoFinalizer`](https://checkstyle.sourceforge.io/checks/coding/nofinalizer.html#NoFinalizer)                             | Remove finalize() method |
| 🔵     | [`OneStatementPerLine`](https://checkstyle.sourceforge.io/checks/coding/onestatementperline.html#OneStatementPerLine) |                |
| 🔵     | [`OverloadMethodsDeclarationOrder`](https://checkstyle.sourceforge.io/checks/coding/overloadmethodsdeclarationorder.html#OverloadMethodsDeclarationOrder) |                |
| 🔵     | [`PackageDeclaration`](https://checkstyle.sourceforge.io/checks/coding/packagedeclaration.html#PackageDeclaration) |                |
| 🔴     | [`ParameterAssignment`](https://checkstyle.sourceforge.io/checks/coding/parameterassignment.html#ParameterAssignment) |                |
| 🔴     | [`PatternVariableAssignment`](https://checkstyle.sourceforge.io/checks/coding/patternvariableassignment.html#PatternVariableAssignment) |                |
| 🔵     | [`RedundantThis`](https://checkstyle.org/checks/coding/redundantthis.html#RedundantThis) | |
| 🔵     | [`RequireThis`](https://checkstyle.sourceforge.io/checks/coding/requirethis.html#RequireThis) |                |
| 🔴     | [`ReturnCount`](https://checkstyle.sourceforge.io/checks/coding/returncount.html#ReturnCount) |                |
| 🔵     | [`SimplifyBooleanExpression`](https://checkstyle.sourceforge.io/checks/coding/simplifybooleanexpression.html#SimplifyBooleanExpression) |                |
| 🔵     | [`SimplifyBooleanReturn`](https://checkstyle.sourceforge.io/checks/coding/simplifybooleanreturn.html#SimplifyBooleanReturn) |                |
| 🔵     | [`StringLiteralEquality`](https://checkstyle.sourceforge.io/checks/coding/stringliteralequality.html#StringLiteralEquality) |                |
| 🔴     | [`SuperClone`](https://checkstyle.sourceforge.io/checks/coding/superclone.html#SuperClone) |                |
| 🔵     | [`SuperFinalize`](https://checkstyle.sourceforge.io/checks/coding/superfinalize.html#SuperFinalize) |                |
| 🔵     | [`TextBlockGoogleStyleFormatting`](https://checkstyle.sourceforge.io/checks/coding/textblockgooglestyleformatting.html#TextBlockGoogleStyleFormatting) |                |
| 🔵     | [`UnnecessaryPermitsClause`](https://checkstyle.org/checks/coding/unnecessarypermitsclause.html#UnnecessaryPermitsClause) | |
| 🔵     | [`UnnecessaryTypeArgumentsWithRecordPattern`](https://checkstyle.sourceforge.io/checks/coding/unnecessarytypeargumentswithrecordpattern.html#UnnecessaryTypeArgumentsWithRecordPattern) |                |
| 🔵     | [`UnnecessaryNullCheckWithInstanceOf`](https://checkstyle.sourceforge.io/checks/coding/unnecessarynullcheckwithinstanceof.html#UnnecessaryNullCheckWithInstanceOf) |                |
| 🟢     | [`UnnecessaryParentheses`](https://github.com/checkstyle/checkstyle-openrewrite-recipes/blob/main/src/main/java/org/checkstyle/autofix/recipe/coding/UnnecessaryParentheses.java) |                |
| 🔵     | [`UnnecessarySemicolonAfterOuterTypeDeclaration`](https://checkstyle.sourceforge.io/checks/coding/unnecessarysemicolonafteroutertypedeclaration.html#UnnecessarySemicolonAfterOuterTypeDeclaration) |                |
| 🔵     | [`UnnecessarySemicolonAfterTypeMemberDeclaration`](https://checkstyle.sourceforge.io/checks/coding/unnecessarysemicolonaftertypememberdeclaration.html#UnnecessarySemicolonAfterTypeMemberDeclaration) |                |
| 🔵     | [`UnnecessarySemicolonInEnumeration`](https://checkstyle.sourceforge.io/checks/coding/unnecessarysemicoloninenumeration.html#UnnecessarySemicolonInEnumeration) |                |
| 🔵     | [`UnnecessarySemicolonInTryWithResources`](https://checkstyle.sourceforge.io/checks/coding/unnecessarysemicolonintrywithresources.html#UnnecessarySemicolonInTryWithResources) |                |
| 🔵     | [`UnusedCatchParameterShouldBeUnnamed`](https://checkstyle.sourceforge.io/checks/coding/unusedcatchparametershouldbeunnamed.html#UnusedCatchParameterShouldBeUnnamed) |                |
| 🔵     | [`UnusedLambdaParameterShouldBeUnnamed`](https://checkstyle.sourceforge.io/checks/coding/unusedlambdaparametershouldbeunnamed.html#UnusedLambdaParameterShouldBeUnnamed) |                |
| 🟢     | [`UnusedLocalVariable`](https://github.com/checkstyle/checkstyle-openrewrite-recipes/blob/main/src/main/java/org/checkstyle/autofix/recipe/coding/UnusedLocalVariable.java)   |                |
| 🔵     | [`UnusedPrivateField`](https://checkstyle.org/checks/coding/unusedprivatefield.html#UnusedPrivateField) | |
| 🔵     | [`UnusedTryResourceShouldBeUnnamed`](https://checkstyle.sourceforge.io/checks/coding/unusedtryresourceshouldbeunnamed.html#UnusedTryResourceShouldBeUnnamed) |                |
| 🟢     | [`UseEnhancedSwitch`](https://github.com/checkstyle/checkstyle-openrewrite-recipes/blob/main/src/main/java/org/checkstyle/autofix/recipe/coding/UseEnhancedSwitch.java)           |                |
| 🔴     | [`VariableDeclarationUsageDistance`](https://checkstyle.sourceforge.io/checks/coding/variabledeclarationusagedistance.html#VariableDeclarationUsageDistance) |                |
| 🔴     | [`WhenShouldBeUsed`](https://checkstyle.sourceforge.io/checks/coding/whenshouldbeused.html#WhenShouldBeUsed) |                |

### Headers

| Status | Check                                                                           | Coverage Notes             |
|--------|---------------------------------------------------------------------------------|----------------------------|
| 🟡     | [`Header`](https://github.com/checkstyle/checkstyle-openrewrite-recipes/blob/main/src/main/java/org/checkstyle/autofix/recipe/header/Header.java) | only java files are fixed. |
| 🔴     | [`MultiFileRegexpHeader`](https://checkstyle.sourceforge.io/checks/header/multifileregexpheader.html#MultiFileRegexpHeader) | Fix header content |
| 🔴     | [`RegexpHeader`](https://checkstyle.sourceforge.io/checks/header/regexpheader.html#RegexpHeader)                           | Fix header content |


### Imports

| Status | Check                                                                                                                        | Coverage Notes |
|--------|------------------------------------------------------------------------------------------------------------------------------|----------------|
| 🔵     | [`AvoidModuleImport`](https://checkstyle.org/checks/imports/avoidmoduleimport.html#AvoidModuleImport) | |
| 🟢     | [`AvoidStarImport`](https://github.com/checkstyle/checkstyle-openrewrite-recipes/blob/main/src/main/java/org/checkstyle/autofix/recipe/imports/AvoidStarImport.java)                 |                |
| 🔵     | [`AvoidStaticImport`](https://checkstyle.sourceforge.io/checks/imports/avoidstaticimport.html#AvoidStaticImport)           |                |
| 🔵     | [`CustomImportOrder`](https://checkstyle.sourceforge.io/checks/imports/customimportorder.html#CustomImportOrder)           |                |
| 🔴     | [`IllegalImport`](https://checkstyle.sourceforge.io/checks/imports/illegalimport.html#IllegalImport)                       | Replace with allowed imports |
| 🔴     | [`ImportControl`](https://checkstyle.sourceforge.io/checks/imports/importcontrol.html#ImportControl)                       | Restructure imports per rules |
| 🔵     | [`ImportOrder`](https://checkstyle.sourceforge.io/checks/imports/importorder.html#ImportOrder)                             |                |
| 🔵     | [`ModuleImportOrder`](https://checkstyle.org/checks/imports/moduleimportorder.html#ModuleImportOrder) | |
| 🟢     | [`RedundantImport`](https://github.com/checkstyle/checkstyle-openrewrite-recipes/blob/main/src/main/java/org/checkstyle/autofix/recipe/imports/RedundantImport.java)                 |                |
| 🔵     | [`UnnecessaryFullyQualifiedType`](https://checkstyle.org/checks/imports/unnecessaryfullyqualifiedtype.html#UnnecessaryFullyQualifiedType) | |
| 🟢     | [`UnusedImports`](https://github.com/checkstyle/checkstyle-openrewrite-recipes/blob/main/src/main/java/org/checkstyle/autofix/recipe/imports/UnusedImports.java)                       |                |


### Javadoc Comments

| Status | Check                                                                                                                        | Coverage Notes |
|--------|------------------------------------------------------------------------------------------------------------------------------|----------------|
| 🔵     | [`AtclauseOrder`](https://checkstyle.sourceforge.io/checks/javadoc/atclauseorder.html#AtclauseOrder)                       |                |
| 🔵     | [`BlockCommentEndPosition`](https://checkstyle.org/checks/javadoc/blockcommentendposition.html#BlockCommentEndPosition) | |
| 🔵     | [`IllegalBlockTag`](https://checkstyle.sourceforge.io/checks/javadoc/illegalblocktag.html#IllegalBlockTag)                 |                |
| 🔴     | [`InappropriateJavadocBlockTagsOnField`](https://checkstyle.org/checks/javadoc/inappropriatejavadocblocktagsonfield.html#InappropriateJavadocBlockTagsOnField) | Remove or relocate invalid Javadoc tags |
| 🔴     | [`InappropriateJavadocBlockTagsOnPackage`](https://checkstyle.org/checks/javadoc/inappropriatejavadocblocktagsonpackage.html#InappropriateJavadocBlockTagsOnPackage) | Remove or relocate invalid Javadoc tags |
| 🔴     | [`InappropriateJavadocBlockTagsOnType`](https://checkstyle.org/checks/javadoc/inappropriatejavadocblocktagsontype.html#InappropriateJavadocBlockTagsOnType) | Remove or relocate invalid Javadoc tags |
| 🔵     | [`InvalidJavadocPosition`](https://checkstyle.sourceforge.io/checks/javadoc/invalidjavadocposition.html#InvalidJavadocPosition) |                |
| 🔵     | [`JavadocBlockTagLocation`](https://checkstyle.sourceforge.io/checks/javadoc/javadocblocktaglocation.html#JavadocBlockTagLocation) |                |
| 🔵     | [`JavadocContentLocation`](https://checkstyle.sourceforge.io/checks/javadoc/javadoccontentlocation.html#JavadocContentLocation) |                |
| 🔵     | [`JavadocEndCommentDelimiter`](https://checkstyle.org/checks/javadoc/javadocendcommentdelimiter.html#JavadocEndCommentDelimiter) | |
| 🟢     | [`JavadocLeadingAsteriskAlign`](https://github.com/checkstyle/checkstyle-openrewrite-recipes/blob/main/src/main/java/org/checkstyle/autofix/recipe/javadoc/JavadocLeadingAsteriskAlign.java) |                |
| 🔵     | [`JavadocLinkFirstOccurrence`](https://checkstyle.org/checks/javadoc/javadoclinkfirstoccurrence.html#JavadocLinkFirstOccurrence) | |
| 🔵     | [`JavadocLinkWellKnownApi`](https://checkstyle.org/checks/javadoc/javadoclinkwellknownapi.html#JavadocLinkWellKnownApi) | |
| 🔴     | [`JavadocMethod`](https://checkstyle.sourceforge.io/checks/javadoc/javadocmethod.html#JavadocMethod)                       | Add/fix method documentation |
| 🔵     | [`JavadocMissingLeadingAsterisk`](https://checkstyle.sourceforge.io/checks/javadoc/javadocmissingleadingasterisk.html#JavadocMissingLeadingAsterisk) |                |
| 🔵     | [`JavadocMissingWhitespaceAfterAsterisk`](https://checkstyle.sourceforge.io/checks/javadoc/javadocmissingwhitespaceafterasterisk.html#JavadocMissingWhitespaceAfterAsterisk) |                |
| 🔴     | [`JavadocNoErrorInThrowsTag`](https://checkstyle.org/checks/javadoc/javadocnoerrorinthrowstag.html#JavadocNoErrorInThrowsTag) | Review whether error documentation is needed |
| 🔴     | [`JavadocPackage`](https://checkstyle.sourceforge.io/checks/javadoc/javadocpackage.html#JavadocPackage)                   | Create package-info.java |
| 🔵     | [`JavadocParagraph`](https://checkstyle.sourceforge.io/checks/javadoc/javadocparagraph.html#JavadocParagraph)             |                |
| 🔵     | [`JavadocParamOrder`](https://checkstyle.org/checks/javadoc/javadocparamorder.html#JavadocParamOrder) | |
| 🔴     | [`JavadocRegexp`](https://checkstyle.sourceforge.io/checks/javadoc/javadocregexp.html#JavadocRegexp)                       | Context-dependent pattern matching |
| 🔵     | [`JavadocSeeTagOrder`](https://checkstyle.org/checks/javadoc/javadocseetagorder.html#JavadocSeeTagOrder) | |
| 🔵     | [`JavadocTagContinuationIndentation`](https://checkstyle.sourceforge.io/checks/javadoc/javadoctagcontinuationindentation.html#JavadocTagContinuationIndentation) |                |
| 🔵     | [`JavadocThrowsOrder`](https://checkstyle.org/checks/javadoc/javadocthrowsorder.html#JavadocThrowsOrder) | |
| 🔴     | [`JavadocType`](https://checkstyle.sourceforge.io/checks/javadoc/javadoctype.html#JavadocType)                           | Add/fix type documentation |
| 🔵     | [`JavadocUtilizingTrailingSpace`](https://checkstyle.org/checks/javadoc/javadocutilizingtrailingspace.html#JavadocUtilizingTrailingSpace) | |
| 🔴     | [`JavadocVariable`](https://checkstyle.sourceforge.io/checks/javadoc/javadocvariable.html#JavadocVariable)                 | Add variable documentation |
| 🔴     | [`MissingJavadocMethod`](https://checkstyle.sourceforge.io/checks/javadoc/missingjavadocmethod.html#MissingJavadocMethod)   | Add method documentation |
| 🔴     | [`MissingJavadocPackage`](https://checkstyle.sourceforge.io/checks/javadoc/missingjavadocpackage.html#MissingJavadocPackage) | Add package documentation |
| 🔴     | [`MissingJavadocType`](https://checkstyle.sourceforge.io/checks/javadoc/missingjavadoctype.html#MissingJavadocType)         | Add type documentation |
| 🔴     | [`NonEmptyAtclauseDescription`](https://checkstyle.sourceforge.io/checks/javadoc/nonemptyatclausedescription.html#NonEmptyAtclauseDescription) | Add tag descriptions |
| 🔵     | [`PreferCodeOrSnippetJavadocInlineTag`](https://checkstyle.org/checks/javadoc/prefercodeorsnippetjavadocinlinetag.html#PreferCodeOrSnippetJavadocInlineTag) | |
| 🔵     | [`PreferLiteralJavadocInlineTag`](https://checkstyle.sourceforge.io/checks/javadoc/preferliteraljavadocinlinetag.html#PreferLiteralJavadocInlineTag) |                |
| 🔵     | [`RequireEmptyLineBeforeBlockTagGroup`](https://checkstyle.sourceforge.io/checks/javadoc/requireemptylinebeforeblocktaggroup.html#RequireEmptyLineBeforeBlockTagGroup) |                |
| 🔵     | [`SingleLineJavadoc`](https://checkstyle.sourceforge.io/checks/javadoc/singlelinejavadoc.html#SingleLineJavadoc)           |                |
| 🔴     | [`SummaryJavadoc`](https://checkstyle.sourceforge.io/checks/javadoc/summaryjavadoc.html#SummaryJavadoc)                   | Rewrite summary sentences |
| 🔴     | [`WriteTag`](https://checkstyle.sourceforge.io/checks/javadoc/writetag.html#WriteTag)                                     | Add/fix custom Javadoc tags |


### Metrics

| Status | Check                                                                                                                        | Coverage Notes |
|--------|------------------------------------------------------------------------------------------------------------------------------|----------------|
| 🔴     | [`BooleanExpressionComplexity`](https://checkstyle.sourceforge.io/checks/metrics/booleanexpressioncomplexity.html#BooleanExpressionComplexity) | Requires breaking down complex expressions |
| 🔴     | [`ClassDataAbstractionCoupling`](https://checkstyle.sourceforge.io/checks/metrics/classdataabstractioncoupling.html#ClassDataAbstractionCoupling) | Requires architectural changes |
| 🔴     | [`ClassFanOutComplexity`](https://checkstyle.sourceforge.io/checks/metrics/classfanoutcomplexity.html#ClassFanOutComplexity) | Requires architectural refactoring |
| 🔴     | [`CyclomaticComplexity`](https://checkstyle.sourceforge.io/checks/metrics/cyclomaticcomplexity.html#CyclomaticComplexity)   | Requires method decomposition |
| 🔴     | [`JavaNCSS`](https://checkstyle.sourceforge.io/checks/metrics/javancss.html#JavaNCSS)                                     | Requires code simplification |
| 🔴     | [`NPathComplexity`](https://checkstyle.sourceforge.io/checks/metrics/npathcomplexity.html#NPathComplexity)                 | Requires method decomposition |

### Miscellaneous

| Status | Check                                                                                                          | Coverage Notes |
|--------|----------------------------------------------------------------------------------------------------------------|----------------|
| 🔵     | [`ArrayTypeStyle`](https://checkstyle.sourceforge.io/checks/misc/arraytypestyle.html#ArrayTypeStyle)         |                |
| 🔴     | [`AvoidEscapedUnicodeCharacters`](https://checkstyle.sourceforge.io/checks/misc/avoidescapedunicodecharacters.html#AvoidEscapedUnicodeCharacters) | Need to determine appropriate replacements |
| 🔵     | [`ClassHeaderWrapOpenjdk`](https://checkstyle.org/checks/misc/classheaderwrapopenjdk.html#ClassHeaderWrapOpenjdk) | |
| 🔵     | [`CommentsIndentation`](https://checkstyle.sourceforge.io/checks/misc/commentsindentation.html#CommentsIndentation) |                |
| 🔵     | [`ModuleDirectiveOrder`](https://checkstyle.org/checks/modules/moduledirectiveorder.html#ModuleDirectiveOrder) | |
| 🔵     | [`MultilineCommentLeadingAsteriskPresence`](https://checkstyle.sourceforge.io/checks/misc/multilinecommentleadingasteriskpresence.html#MultilineCommentLeadingAsteriskPresence) | |
| 🔴     | [`DescendantToken`](https://checkstyle.sourceforge.io/checks/misc/descendanttoken.html#DescendantToken)       | Context-dependent token restrictions |
| 🔵     | [`FinalParameters`](https://checkstyle.sourceforge.io/checks/misc/finalparameters.html#FinalParameters)       |                |
| 🟢     | [`HexLiteralCase`](https://github.com/checkstyle/checkstyle-openrewrite-recipes/blob/main/src/main/java/org/checkstyle/autofix/recipe/misc/HexLiteralCase.java)                                       |                |
| 🔵     | [`Indentation`](https://checkstyle.sourceforge.io/checks/misc/indentation.html#Indentation)                 |                |
| 🔵     | [`LineEnding`](https://checkstyle.sourceforge.io/checks/misc/lineending.html#LineEnding) |                |
| 🟢     | [`NewlineAtEndOfFile`](https://github.com/checkstyle/checkstyle-openrewrite-recipes/blob/main/src/main/java/org/checkstyle/autofix/recipe/misc/NewlineAtEndOfFile.java) |                |
| 🔴     | [`NoCodeInFile`](https://checkstyle.sourceforge.io/checks/misc/nocodeinfile.html#NoCodeInFile)             | Add code or remove file |
| 🟢     | [`NumericalPrefixesInfixesSuffixesCharacterCase`](https://github.com/checkstyle/checkstyle-openrewrite-recipes/blob/main/src/main/java/org/checkstyle/autofix/recipe/misc/NumericalPrefixesInfixesSuffixesCharacterCase.java)                         |                |
| 🔵     | [`OpenjdkMethodThrowsAlignment`](https://checkstyle.org/checks/misc/openjdkmethodthrowsalignment.html#OpenjdkMethodThrowsAlignment) | |
| 🔴     | [`OrderedProperties`](https://checkstyle.sourceforge.io/checks/misc/orderedproperties.html#OrderedProperties) | Reorder properties |
| 🔴     | [`OuterTypeFilename`](https://checkstyle.sourceforge.io/checks/misc/outertypefilename.html#OuterTypeFilename) | Rename file or class |
| 🔴     | [`TodoComment`](https://checkstyle.sourceforge.io/checks/misc/todocomment.html#TodoComment)                 | Resolve TODO comments |
| 🔵     | [`TrailingComment`](https://checkstyle.sourceforge.io/checks/misc/trailingcomment.html#TrailingComment)       |                |
| 🔴     | [`Translation`](https://checkstyle.sourceforge.io/checks/misc/translation.html#Translation)                 | Fix property file translations |
| 🔵     | [`UncommentedMain`](https://checkstyle.sourceforge.io/checks/misc/uncommentedmain.html#UncommentedMain)     |                |
| 🔴     | [`UniqueProperties`](https://checkstyle.sourceforge.io/checks/misc/uniqueproperties.html#UniqueProperties)   | Remove duplicate properties |
| 🟢     | [`UpperEll`](https://github.com/checkstyle/checkstyle-openrewrite-recipes/blob/main/src/main/java/org/checkstyle/autofix/recipe/misc/UpperEll.java)                         |                |

### Modifiers

| Status | Check                                                                                                                        | Coverage Notes |
|--------|------------------------------------------------------------------------------------------------------------------------------|----------------|
| 🔵     | [`AnnotatedDeclarationVisibility`](https://checkstyle.sourceforge.io/checks/modifier/annotateddeclarationvisibility.html#AnnotatedDeclarationVisibility)       |                |
| 🔵     | [`ClassMemberImpliedModifier`](https://checkstyle.sourceforge.io/checks/modifier/classmemberimpliedmodifier.html#ClassMemberImpliedModifier) |                |
| 🔵     | [`InterfaceMemberImpliedModifier`](https://checkstyle.sourceforge.io/checks/modifier/interfacememberimpliedmodifier.html#InterfaceMemberImpliedModifier) |                |
| 🔵     | [`ModifierOrder`](https://checkstyle.sourceforge.io/checks/modifier/modifierorder.html#ModifierOrder)                       |                |
| 🔵     | [`RedundantModifier`](https://checkstyle.sourceforge.io/checks/modifier/redundantmodifier.html#RedundantModifier)           |                |
| 🔵     | [`RedundantModifierCompactSource`](https://checkstyle.org/checks/modifier/redundantmodifiercompactsource.html#RedundantModifierCompactSource) | |

### Naming Conventions

| Status | Check                                                                                                                        | Coverage Notes |
|--------|------------------------------------------------------------------------------------------------------------------------------|----------------|
| 🔴     | [`AbbreviationAsWordInName`](https://checkstyle.sourceforge.io/checks/naming/abbreviationaswordinname.html#AbbreviationAsWordInName) | Requires semantic understanding of abbreviations and context |
| 🟡     | [`AbstractClassName`](https://checkstyle.sourceforge.io/checks/naming/abstractclassname.html#AbstractClassName)             | Partially covered by renaming abstract class names to match the configured pattern. |
| 🔵     | [`CatchParameterName`](https://checkstyle.sourceforge.io/checks/naming/catchparametername.html#CatchParameterName)           |                |
| 🔵     | [`ClassTypeParameterName`](https://checkstyle.sourceforge.io/checks/naming/classtypeparametername.html#ClassTypeParameterName) |                |
| 🔵     | [`ConstantName`](https://checkstyle.sourceforge.io/checks/naming/constantname.html#ConstantName)                           |                |
| 🔴     | [`GoogleMethodName`](https://checkstyle.sourceforge.io/checks/naming/googlemethodname.html#GoogleMethodName)               | Requires manual renaming |
| 🔴     | [`GoogleNonConstantFieldName`](https://checkstyle.sourceforge.io/checks/naming/googlenonconstantfieldname.html#GoogleNonConstantFieldName) |                |
| 🔴     | [`IllegalIdentifierName`](https://checkstyle.sourceforge.io/checks/naming/illegalidentifiername.html#IllegalIdentifierName) | Rename identifiers |
| 🔵     | [`InterfaceTypeParameterName`](https://checkstyle.sourceforge.io/checks/naming/interfacetypeparametername.html#InterfaceTypeParameterName) |                |
| 🔵     | [`LambdaParameterName`](https://checkstyle.sourceforge.io/checks/naming/lambdaparametername.html#LambdaParameterName)       |                |
| 🔵     | [`LocalFinalVariableName`](https://checkstyle.sourceforge.io/checks/naming/localfinalvariablename.html#LocalFinalVariableName) |                |
| 🔵     | [`LocalVariableName`](https://checkstyle.sourceforge.io/checks/naming/localvariablename.html#LocalVariableName)             |                |
| 🔵     | [`MemberName`](https://checkstyle.sourceforge.io/checks/naming/membername.html#MemberName)                                 |                |
| 🔵     | [`MethodName`](https://checkstyle.sourceforge.io/checks/naming/methodname.html#MethodName)                                 |                |
| 🔵     | [`MethodTypeParameterName`](https://checkstyle.sourceforge.io/checks/naming/methodtypeparametername.html#MethodTypeParameterName) |                |
| 🔴     | [`PackageName`](https://checkstyle.sourceforge.io/checks/naming/packagename.html#PackageName)                             | Rename package |
| 🔵     | [`ParameterName`](https://checkstyle.sourceforge.io/checks/naming/parametername.html#ParameterName)                       |                |
| 🔵     | [`PatternVariableName`](https://checkstyle.sourceforge.io/checks/naming/patternvariablename.html#PatternVariableName)       |                |
| 🔵     | [`RecordComponentName`](https://checkstyle.sourceforge.io/checks/naming/recordcomponentname.html#RecordComponentName)       |                |
| 🔵     | [`RecordTypeParameterName`](https://checkstyle.sourceforge.io/checks/naming/recordtypeparametername.html#RecordTypeParameterName) |                |
| 🔵     | [`StaticVariableName`](https://checkstyle.sourceforge.io/checks/naming/staticvariablename.html#StaticVariableName)         |                |
| 🔵     | [`TypeName`](https://checkstyle.sourceforge.io/checks/naming/typename.html#TypeName)                                       |                |

### Regexp

| Status | Check                                                                                                                        | Coverage Notes |
|--------|------------------------------------------------------------------------------------------------------------------------------|----------------|
| 🔴     | [`Regexp`](https://checkstyle.sourceforge.io/checks/regexp/regexp.html#Regexp)                                             | Context-dependent pattern matching |
| 🔴     | [`RegexpMultiline`](https://checkstyle.sourceforge.io/checks/regexp/regexpmultiline.html#RegexpMultiline)                 | Context-dependent pattern fixes |
| 🔴     | [`RegexpOnFilename`](https://checkstyle.sourceforge.io/checks/regexp/regexponfilename.html#RegexpOnFilename)               | Rename files |
| 🔴     | [`RegexpSingleline`](https://checkstyle.sourceforge.io/checks/regexp/regexpsingleline.html#RegexpSingleline)             | Context-dependent line fixes |
| 🔴     | [`RegexpSinglelineJava`](https://checkstyle.sourceforge.io/checks/regexp/regexpsinglelinejava.html#RegexpSinglelineJava) | Context-dependent Java line fixes |

### Size Violations

| Status | Check                                                                                                                        | Coverage Notes |
|--------|------------------------------------------------------------------------------------------------------------------------------|----------------|
| 🔴     | [`AnonInnerLength`](https://checkstyle.sourceforge.io/checks/sizes/anoninnerlength.html#AnonInnerLength)                   | Requires refactoring to named classes |
| 🔴     | [`ExecutableStatementCount`](https://checkstyle.sourceforge.io/checks/sizes/executablestatementcount.html#ExecutableStatementCount) | Requires method decomposition |
| 🔴     | [`FileLength`](https://checkstyle.sourceforge.io/checks/sizes/filelength.html#FileLength)                                 | Requires file splitting |
| 🔴     | [`LambdaBodyLength`](https://checkstyle.sourceforge.io/checks/sizes/lambdabodylength.html#LambdaBodyLength)               | Extract lambda to method |
| 🔴     | [`LineLength`](https://checkstyle.sourceforge.io/checks/sizes/linelength.html#LineLength)                                 | Requires line breaking decisions |
| 🔴     | [`MethodCount`](https://checkstyle.sourceforge.io/checks/sizes/methodcount.html#MethodCount)                             | Requires class decomposition |
| 🔴     | [`MethodLength`](https://checkstyle.sourceforge.io/checks/sizes/methodlength.html#MethodLength)                           | Requires method decomposition |
| 🔴     | [`OuterTypeNumber`](https://checkstyle.sourceforge.io/checks/sizes/outertypenumber.html#OuterTypeNumber)                 | Split types into separate files |
| 🔴     | [`ParameterNumber`](https://checkstyle.sourceforge.io/checks/sizes/parameternumber.html#ParameterNumber)                 | Reduce parameter count |
| 🔴     | [`RecordComponentNumber`](https://checkstyle.sourceforge.io/checks/sizes/recordcomponentnumber.html#RecordComponentNumber) | Reduce record components |

### Whitespace

| Status | Check                                                                                                                        | Coverage Notes |
|--------|------------------------------------------------------------------------------------------------------------------------------|----------------|
| 🔵     | [`ArrayBracketNoWhitespace`](https://checkstyle.sourceforge.io/checks/whitespace/arraybracketnowhitespace.html#ArrayBracketNoWhitespace) |                |
| 🟢     | [`EmptyForInitializerPad`](https://github.com/checkstyle/checkstyle-openrewrite-recipes/blob/main/src/main/java/org/checkstyle/autofix/recipe/whitespace/EmptyForInitializerPad.java) |                |
| 🟢     | [`EmptyForIteratorPad`](https://github.com/checkstyle/checkstyle-openrewrite-recipes/blob/main/src/main/java/org/checkstyle/autofix/recipe/whitespace/EmptyForIteratorPad.java) |                |
| 🔵     | [`EmptyLineSeparator`](https://checkstyle.sourceforge.io/checks/whitespace/emptylineseparator.html#EmptyLineSeparator)     |                |
| 🔵     | [`EmptyLineWrappingInBlock`](https://checkstyle.org/checks/whitespace/emptylinewrappinginblock.html#EmptyLineWrappingInBlock) | |
| 🔵     | [`FileTabCharacter`](https://checkstyle.sourceforge.io/checks/whitespace/filetabcharacter.html#FileTabCharacter)           |                |
| 🔵     | [`GenericWhitespace`](https://checkstyle.sourceforge.io/checks/whitespace/genericwhitespace.html#GenericWhitespace)       |                |
| 🔵     | [`MethodParamPad`](https://checkstyle.sourceforge.io/checks/whitespace/methodparampad.html#MethodParamPad)                 |                |
| 🔴     | [`NoLineWrap`](https://checkstyle.sourceforge.io/checks/whitespace/nolinewrap.html#NoLineWrap)                           | Requires line unwrapping decisions |
| 🟢     | [`NoWhitespaceAfter`](https://github.com/checkstyle/checkstyle-openrewrite-recipes/blob/main/src/main/java/org/checkstyle/autofix/recipe/whitespace/NoWhitespaceAfter.java)       |                |
| 🔵     | [`NoWhitespaceBefore`](https://checkstyle.sourceforge.io/checks/whitespace/nowhitespacebefore.html#NoWhitespaceBefore)         |                |
| 🔵     | [`NoWhitespaceBeforeCaseDefaultColon`](https://checkstyle.sourceforge.io/checks/whitespace/nowhitespacebeforecasedefaultcolon.html#NoWhitespaceBeforeCaseDefaultColon) |                |
| 🔵     | [`OpenjdkMethodParameterAlignment`](https://checkstyle.org/checks/whitespace/openjdkmethodparameteralignment.html#OpenjdkMethodParameterAlignment) | |
| 🔵     | [`OperatorWrap`](https://checkstyle.sourceforge.io/checks/whitespace/operatorwrap.html#OperatorWrap)                     |                |
| 🔵     | [`ParenPad`](https://checkstyle.sourceforge.io/checks/whitespace/parenpad.html#ParenPad)                                 |                |
| 🔵     | [`SeparatorWrap`](https://checkstyle.sourceforge.io/checks/whitespace/separatorwrap.html#SeparatorWrap)                   |                |
| 🔵     | [`SingleSpaceSeparator`](https://checkstyle.sourceforge.io/checks/whitespace/singlespaceseparator.html#SingleSpaceSeparator) |                |
| 🔵     | [`TypeBodyPadding`](https://checkstyle.sourceforge.io/checks/whitespace/typebodypadding.html#TypeBodyPadding)                 |                |
| 🔵     | [`TypecastParenPad`](https://checkstyle.sourceforge.io/checks/whitespace/typecastparenpad.html#TypecastParenPad)         |                |
| 🔵     | [`WhitespaceAfter`](https://checkstyle.sourceforge.io/checks/whitespace/whitespaceafter.html#WhitespaceAfter)             |                |
| 🔵     | [`WhitespaceAround`](https://checkstyle.sourceforge.io/checks/whitespace/whitespacearound.html#WhitespaceAround)           |                |
| 🔵     | [`WhitespaceBeforeEmptyBody`](https://checkstyle.sourceforge.io/checks/whitespace/whitespacebeforeemptybody.html#WhitespaceBeforeEmptyBody)                 |                |
