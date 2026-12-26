# StringLiteralEquality Recipe

The `StringLiteralEquality` recipe fixes Checkstyle StringLiteralEquality violations by replacing `==` and `!=` comparisons involving string literals with `equals()`.

For more detailed information on this rule, please refer to the official [Checkstyle StringLiteralEquality Documentation](https://checkstyle.org/checks/coding/stringliteralequality.html).

## Usage

To configure this Checkstyle rule, add the following module to your Checkstyle configuration file (`checkstyle.xml`):

```xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="StringLiteralEquality"/>
  </module>
</module>
```

## Example

Below is an example showing how the `StringLiteralEquality` recipe transforms your code.

### Input

The following comparisons use `==` and `!=` with a string literal, which violates the rule.

```java
if (name == "a") {
    return true;
}
if (name != "a") {
    return false;
}
```

### Output

After applying the recipe, the comparisons use `equals()`.

```java
if ("a".equals(name)) {
    return true;
}
if (!"a".equals(name)) {
    return false;
}
```

### Diff

This diff highlights the exact changes made by OpenRewrite:

```diff
--- a/ExampleClass.java
+++ b/ExampleClass.java
@@ -1,6 +1,6 @@
-if (name == "a") {
+if ("a".equals(name)) {
     return true;
 }
-if (name != "a") {
+if (!"a".equals(name)) {
     return false;
 }
```
