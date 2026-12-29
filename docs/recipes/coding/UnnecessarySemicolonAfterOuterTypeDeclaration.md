# UnnecessarySemicolonAfterOuterTypeDeclaration Recipe

The `UnnecessarySemicolonAfterOuterTypeDeclaration` recipe fixes Checkstyle UnnecessarySemicolonAfterOuterTypeDeclaration violations by removing the unnecessary semicolon after a top-level type declaration.

For more detailed information on this rule, please refer to the official [Checkstyle UnnecessarySemicolonAfterOuterTypeDeclaration Documentation](https://checkstyle.org/checks/coding/unnecessarysemicolonafteroutertypedeclaration.html).

## Usage

To configure this Checkstyle rule, add the following module to your Checkstyle configuration file (`checkstyle.xml`):

```xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="UnnecessarySemicolonAfterOuterTypeDeclaration"/>
  </module>
</module>
```

## Example

Below is an example showing how the `UnnecessarySemicolonAfterOuterTypeDeclaration` recipe transforms your code.

### Input

The following class and interface contain unnecessary semicolons after their declarations.

```java
public class ExampleClass {};

interface ExampleInterface {};
```

### Output

After applying the recipe, the unnecessary semicolons are removed.

```java
public class ExampleClass {}

interface ExampleInterface {}
```

### Diff

This diff highlights the exact changes made by OpenRewrite:

```diff
--- a/ExampleClass.java
+++ b/ExampleClass.java
@@ -1,3 +1,3 @@
-public class ExampleClass {};
+public class ExampleClass {}

-interface ExampleInterface {};
+interface ExampleInterface {}
```
