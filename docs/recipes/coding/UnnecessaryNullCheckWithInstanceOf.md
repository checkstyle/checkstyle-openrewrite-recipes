# UnnecessaryNullCheckWithInstanceOf Recipe

The `UnnecessaryNullCheckWithInstanceOf` recipe removes a null check that is unnecessary because of an `instanceof` with the same variable. The `instanceof` operator is already false for null.

For more detailed information on this rule, please refer to the official [Checkstyle UnnecessaryNullCheckWithInstanceOf Documentation](https://checkstyle.org/checks/coding/unnecessarynullcheckwithinstanceof.html).

## Usage

To configure this Checkstyle rule, add the following module to your Checkstyle configuration file (`checkstyle.xml`):

```xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="UnnecessaryNullCheckWithInstanceOf"/>
  </module>
</module>
```

## Example

Below is an example showing how the `UnnecessaryNullCheckWithInstanceOf` recipe transforms your code.

### Input

The following condition has a null check that is not needed.

```java
if (obj != null && obj instanceof String) {
    System.out.println(obj);
}
```

### Output

After applying the recipe, only the `instanceof` is left.

```java
if (obj instanceof String) {
    System.out.println(obj);
}
```

### Diff

This diff highlights the exact changes made by OpenRewrite:

```diff
--- a/ExampleClass.java
+++ b/ExampleClass.java
@@ -1,3 +1,3 @@
-if (obj != null && obj instanceof String) {
+if (obj instanceof String) {
     System.out.println(obj);
 }
```

## Violations That Are Not Fixed

The null check stays if the condition could behave differently without it:

- the `instanceof` is inside `||`, for example `obj != null && (flag || obj instanceof String)`;
- the variable is used between the null check and the `instanceof`, for example `value != null && value && value instanceof Boolean`;
- there is a method call or another operation that can fail or have side effects between them.

The null check also stays if it is not the first operand and there is a comment next to it.
