# NoArrayTrailingComma Recipe

The `NoArrayTrailingComma` recipe fixes Checkstyle NoArrayTrailingComma violations by removing the trailing comma after the last element of array initializers. Comments before and after the comma are kept.

For more detailed information on this rule, please refer to the official [Checkstyle NoArrayTrailingComma Documentation](https://checkstyle.org/checks/coding/noarraytrailingcomma.html).

## Usage

To configure this Checkstyle rule, add the following module to your Checkstyle configuration file (`checkstyle.xml`):

```xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="NoArrayTrailingComma"/>
  </module>
</module>
```

## Example

Below is an example showing how the `NoArrayTrailingComma` recipe transforms your code.

### Input

The following array initializer ends with a trailing comma, which violates the rule.

```java
int[] numbers = new int[] {
    1,
    2,
    3,
};
```

### Output

After applying the recipe, the trailing comma is removed.

```java
int[] numbers = new int[] {
    1,
    2,
    3
};
```

### Diff

This diff highlights the exact changes made by OpenRewrite:

```diff
--- a/ExampleClass.java
+++ b/ExampleClass.java
@@ -1,5 +1,5 @@
 int[] numbers = new int[] {
     1,
     2,
-    3,
+    3
 };
```
