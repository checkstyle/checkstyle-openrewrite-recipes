# TypecastParenPad Recipe

The `TypecastParenPad` recipe fixes Checkstyle TypecastParenPad violations by correcting padding inside type cast parentheses.

For more detailed information on this rule, please refer to the official [Checkstyle TypecastParenPad Documentation](https://checkstyle.org/checks/whitespace/typecastparenpad.html).

## Usage

To configure this Checkstyle rule, add the following module to your Checkstyle configuration file (`checkstyle.xml`):

```xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="TypecastParenPad"/>
  </module>
</module>
```

### Options

| Property | Type | Default | Description |
| :--- | :--- | :--- | :--- |
| `option` | `string` | `"nospace"` | Policy on how to pad type cast parentheses. Supported values are: `nospace` (no space is allowed after the opening parenthesis or before the closing parenthesis) and `space` (a space is required after the opening parenthesis and before the closing parenthesis). |

```xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="TypecastParenPad">
      <property name="option" value="space"/>
    </module>
  </module>
</module>
```

## Examples

Below are examples showing how the `TypecastParenPad` recipe transforms your code.

### Using the `nospace` Option (Default)

#### Input

In the following cast, there are spaces inside the parentheses.

```java
public class ExampleClass {
    public void test(double total) {
        int rounded = ( int ) total;
    }
}
```

#### Output

After applying the recipe, the spaces are removed.

```java
public class ExampleClass {
    public void test(double total) {
        int rounded = (int) total;
    }
}
```

#### Diff

This diff highlights the exact changes made by OpenRewrite:

```diff
@@ -2,3 +2,3 @@
     public void test(double total) {
-        int rounded = ( int ) total;
+        int rounded = (int) total;
     }
```

### Using the `space` Option

#### Input

In the following cast, there are no spaces inside the parentheses.

```java
public class ExampleClass {
    public void test(double total) {
        int rounded = (int) total;
    }
}
```

#### Output

After applying the recipe, the spaces are added.

```java
public class ExampleClass {
    public void test(double total) {
        int rounded = ( int ) total;
    }
}
```

#### Diff

This diff highlights the exact changes made by OpenRewrite:

```diff
@@ -2,3 +2,3 @@
     public void test(double total) {
-        int rounded = (int) total;
+        int rounded = ( int ) total;
     }
```
