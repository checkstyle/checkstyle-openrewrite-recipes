# SimplifyBooleanReturn Recipe

The `SimplifyBooleanReturn` recipe fixes Checkstyle SimplifyBooleanReturn violations by replacing `if-else` statements that only return (or yield) `true` and `false` with a single statement that returns the condition. The condition is negated when the `if` branch returns `false`.

For more detailed information on this rule, please refer to the official [Checkstyle SimplifyBooleanReturn Documentation](https://checkstyle.org/checks/coding/simplifybooleanreturn.html).

The recipe leaves the statement unchanged when:

- both branches return the same value, because the condition may have side effects;
- the condition could be `null` and the enclosing method does not return a primitive `boolean`, because `null` would be returned instead of a `NullPointerException` being thrown;
- a comment inside the statement would be lost;
- a branch is not a plain `return` or `yield`, for example a loop that contains one.

## Usage

To configure this Checkstyle rule, add the following module to your Checkstyle configuration file (`checkstyle.xml`):

```xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="SimplifyBooleanReturn"/>
  </module>
</module>
```

## Example

Below is an example showing how the `SimplifyBooleanReturn` recipe transforms your code.

### Input

Both methods use an `if-else` statement only to return a boolean literal.

```java
public class ExampleClass {
    public boolean isAdult(int age) {
        if (age >= 18) {
            return true;
        }
        else {
            return false;
        }
    }

    public boolean isOutside(int value, int min, int max) {
        if (value >= min && value <= max) {
            return false;
        }
        else {
            return true;
        }
    }
}
```

### Output

After applying the recipe, the condition is returned directly.

```java
public class ExampleClass {
    public boolean isAdult(int age) {
        return age >= 18;
    }

    public boolean isOutside(int value, int min, int max) {
        return !(value >= min && value <= max);
    }
}
```

### Diff

This diff highlights the exact changes made by OpenRewrite:

```diff
--- a/ExampleClass.java
+++ b/ExampleClass.java
@@ -1,19 +1,9 @@
 public class ExampleClass {
     public boolean isAdult(int age) {
-        if (age >= 18) {
-            return true;
-        }
-        else {
-            return false;
-        }
+        return age >= 18;
     }
 
     public boolean isOutside(int value, int min, int max) {
-        if (value >= min && value <= max) {
-            return false;
-        }
-        else {
-            return true;
-        }
+        return !(value >= min && value <= max);
     }
 }
```
