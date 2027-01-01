# ArrayTypeStyle Recipe

The `ArrayTypeStyle` recipe rewrites C-style arrays, where brackets follow the variable name, into Java style, where they sit on the type.

See the [Checkstyle ArrayTypeStyle documentation](https://checkstyle.org/checks/misc/arraytypestyle.html) for details about the check itself.

## Usage

Enable the check in your `checkstyle.xml`:

```xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="ArrayTypeStyle"/>
  </module>
</module>
```

## Example

### Input

Each field below has brackets after its name.

```java
public class ExampleClass {
    int scores[];
    String names[], cities[];
    int[] grid[];
}
```

### Output

The recipe places every bracket on the type and keeps the number of dimensions unchanged. Variables that need different dimensions are split into separate declarations.

```java
public class ExampleClass {
    int[] scores;
    String[] names, cities;
    int[][] grid;
}
```

### Diff

```diff
--- a/ExampleClass.java
+++ b/ExampleClass.java
@@ -1,5 +1,5 @@
 public class ExampleClass {
-    int scores[];
-    String names[], cities[];
-    int[] grid[];
+    int[] scores;
+    String[] names, cities;
+    int[][] grid;
 }
```
