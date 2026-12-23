# UnnecessarySemicolonInTryWithResources Recipe

The `UnnecessarySemicolonInTryWithResources` recipe removes the unnecessary semicolon after the last resource of a try-with-resources statement.

For more detailed information on this rule, please refer to the official [Checkstyle UnnecessarySemicolonInTryWithResources Documentation](https://checkstyle.org/checks/coding/unnecessarysemicolonintrywithresources.html).

## Usage

To configure this Checkstyle rule, add the following module to your Checkstyle configuration file (`checkstyle.xml`):

```xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="UnnecessarySemicolonInTryWithResources"/>
  </module>
</module>
```

## Example

Below is an example showing how the `UnnecessarySemicolonInTryWithResources` recipe transforms your code.

### Input

The following resource list ends with a semicolon that is not needed.

```java
try (Reader reader = new StringReader("a");) {
    reader.read();
}
```

### Output

After applying the recipe, the semicolon after the last resource is removed.

```java
try (Reader reader = new StringReader("a")) {
    reader.read();
}
```

### Diff

This diff highlights the exact changes made by OpenRewrite:

```diff
--- a/ExampleClass.java
+++ b/ExampleClass.java
@@ -1,3 +1,3 @@
-try (Reader reader = new StringReader("a");) {
+try (Reader reader = new StringReader("a")) {
     reader.read();
 }
```
