# RequireThis Recipe

The `RequireThis` recipe fixes Checkstyle RequireThis violations by qualifying references to instance fields and methods with `this`, or with `Outer.this` when the member belongs to an enclosing class.

For more detailed information on this rule, please refer to the official [Checkstyle RequireThis Documentation](https://checkstyle.org/checks/coding/requirethis.html).

## Limitations

The recipe changes a reference only if it already refers to the instance member, so that the behavior of the code stays the same. The following violations are left for manual review:

- the name refers to a local variable or parameter that hides the field, for example `size = size + 1;` with a parameter `size`. These are the only violations reported when `validateOnlyOverlapping` is `true`, which is the default;
- the field is final and has an initializer that can be a constant expression. `this.MAX` is not a constant expression, so it cannot be used in places like `case MAX:`;
- the member belongs to an enclosing anonymous class, which has no name.

## Usage

To configure this Checkstyle rule, add the following module to your Checkstyle configuration file (`checkstyle.xml`):

```xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="RequireThis">
      <property name="validateOnlyOverlapping" value="false"/>
    </module>
  </module>
</module>
```

## Example

Below is an example showing how the `RequireThis` recipe transforms your code.

### Input

The following method refers to the field `count` and the method `log` without `this`.

```java
public class ExampleClass {
    private int count;

    public void increment() {
        count++;
        log();
    }

    private void log() {
        System.out.println(this.count);
    }
}
```

### Output

After applying the recipe, both references are qualified with `this`.

```java
public class ExampleClass {
    private int count;

    public void increment() {
        this.count++;
        this.log();
    }

    private void log() {
        System.out.println(this.count);
    }
}
```

### Diff

This diff highlights the exact changes made by OpenRewrite:

```diff
--- a/ExampleClass.java
+++ b/ExampleClass.java
@@ -2,6 +2,6 @@
     private int count;
 
     public void increment() {
-        count++;
-        log();
+        this.count++;
+        this.log();
     }
```
