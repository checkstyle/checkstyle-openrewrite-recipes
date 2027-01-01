# EqualsAvoidNull Recipe

The `EqualsAvoidNull` recipe fixes Checkstyle EqualsAvoidNull violations by moving the string literal to the left side of `equals` and `equalsIgnoreCase` calls. A string literal is never `null`, so the comparison no longer throws a `NullPointerException` when the variable is `null`.

If the literal is part of a larger expression, the expression is wrapped in parentheses: `name.equals(prefix + "Connector")` becomes `(prefix + "Connector").equals(name)`.

**Note:** this recipe changes what happens when the variable is `null`. Before the fix, `name.equals("admin")` throws a `NullPointerException`. After the fix, `"admin".equals(name)` returns `false`, and `!"admin".equals(name)` returns `true`, so the program continues. If the variable should never be `null`, check it explicitly, for example with `Objects.requireNonNull(name)`, so that the problem is not hidden.

For more detailed information on this rule, please refer to the official [Checkstyle EqualsAvoidNull Documentation](https://checkstyle.org/checks/coding/equalsavoidnull.html).

## Usage

To configure this Checkstyle rule, add the following module to your Checkstyle configuration file (`checkstyle.xml`):

```xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="EqualsAvoidNull"/>
  </module>
</module>
```

## Example

Below is an example showing how the `EqualsAvoidNull` recipe transforms your code.

### Input

The first three comparisons call a method on `name`, which may be `null`.

```java
public class ExampleClass {
    private static final String ADMIN = "admin";

    public void example(String name, String prefix) {
        boolean isAdmin = name.equals("admin");
        boolean isNotGuest = !name.equalsIgnoreCase("guest");
        boolean isConnector = name.equals(prefix + "Connector");
        boolean isConstant = name.equals(ADMIN);
    }
}
```

### Output

After applying the recipe, the string literals are on the left side. The last comparison is unchanged because Checkstyle does not report it: its argument is a constant, not a string literal.

```java
public class ExampleClass {
    private static final String ADMIN = "admin";

    public void example(String name, String prefix) {
        boolean isAdmin = "admin".equals(name);
        boolean isNotGuest = !"guest".equalsIgnoreCase(name);
        boolean isConnector = (prefix + "Connector").equals(name);
        boolean isConstant = name.equals(ADMIN);
    }
}
```

### Diff

This diff highlights the exact changes made by OpenRewrite:

```diff
--- a/ExampleClass.java
+++ b/ExampleClass.java
@@ -2,9 +2,9 @@
     private static final String ADMIN = "admin";
 
     public void example(String name, String prefix) {
-        boolean isAdmin = name.equals("admin");
-        boolean isNotGuest = !name.equalsIgnoreCase("guest");
-        boolean isConnector = name.equals(prefix + "Connector");
+        boolean isAdmin = "admin".equals(name);
+        boolean isNotGuest = !"guest".equalsIgnoreCase(name);
+        boolean isConnector = (prefix + "Connector").equals(name);
         boolean isConstant = name.equals(ADMIN);
     }
 }
```
