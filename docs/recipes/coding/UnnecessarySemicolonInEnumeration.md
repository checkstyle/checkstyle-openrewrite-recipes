# UnnecessarySemicolonInEnumeration Recipe

The `UnnecessarySemicolonInEnumeration` recipe removes semicolons that are not needed in the body of an enum.

For more detailed information on this rule, please refer to the official [Checkstyle UnnecessarySemicolonInEnumeration Documentation](https://checkstyle.org/checks/coding/unnecessarysemicoloninenumeration.html).

## Usage

To configure this Checkstyle rule, add the following module to your Checkstyle configuration file (`checkstyle.xml`):

```xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="UnnecessarySemicolonInEnumeration"/>
  </module>
</module>
```

## Example

Below is an example showing how the `UnnecessarySemicolonInEnumeration` recipe transforms your code.

### Input

The following enum contains only constants, so the semicolon after them is not needed.

```java
enum Color {
    RED,
    BLUE;
}
```

### Output

After applying the recipe, the semicolon is removed.

```java
enum Color {
    RED,
    BLUE
}
```

### Diff

This diff highlights the exact changes made by OpenRewrite:

```diff
--- a/ExampleClass.java
+++ b/ExampleClass.java
@@ -1,4 +1,4 @@
 enum Color {
     RED,
-    BLUE;
+    BLUE
 }
```
