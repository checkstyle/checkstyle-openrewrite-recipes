# ExplicitInitialization Recipe

The `ExplicitInitialization` recipe fixes Checkstyle ExplicitInitialization violations by removing the initializer from fields that are explicitly set to the default value of their type. Java already sets such fields to `0`, `false` or `null` when an object is created, so the initializer is redundant.

Comments inside a removed initializer are kept: `int count = /* reason */ 0;` becomes `int count /* reason */;`.

Fields in classes that extend another class are not changed. A superclass constructor can call an overridden method that sets the field, and the field initializer then resets it. Removing the initializer would change the behavior of the code.

For more detailed information on this rule, please refer to the official [Checkstyle ExplicitInitialization Documentation](https://checkstyle.org/checks/coding/explicitinitialization.html).

## Usage

To configure this Checkstyle rule, add the following module to your Checkstyle configuration file (`checkstyle.xml`):

```xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="ExplicitInitialization"/>
  </module>
</module>
```

## Example

Below is an example showing how the `ExplicitInitialization` recipe transforms your code.

### Input

The fields `count`, `ready` and `name` are explicitly initialized to the values that Java would give them by default.

```java
public class ExampleClass {
    private int count = 0;
    private boolean ready = false;
    private String name = null;
    private int start = 1;
    private final int limit = 0;
}
```

### Output

After applying the recipe, the redundant initializers are removed. The field `start` is unchanged because `1` is not a default value, and `limit` is unchanged because a `final` field must be initialized explicitly.

```java
public class ExampleClass {
    private int count;
    private boolean ready;
    private String name;
    private int start = 1;
    private final int limit = 0;
}
```

### Diff

This diff highlights the exact changes made by OpenRewrite:

```diff
--- a/ExampleClass.java
+++ b/ExampleClass.java
@@ -1,7 +1,7 @@
 public class ExampleClass {
-    private int count = 0;
-    private boolean ready = false;
-    private String name = null;
+    private int count;
+    private boolean ready;
+    private String name;
     private int start = 1;
     private final int limit = 0;
 }
```
