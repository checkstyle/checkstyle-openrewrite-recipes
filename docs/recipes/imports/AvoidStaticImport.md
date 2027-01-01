# AvoidStaticImport Recipe

The `AvoidStaticImport` recipe fixes Checkstyle `AvoidStaticImport` violations by removing flagged static imports and qualifying their references with the declaring type name.

For more detailed information on this rule, please refer to the official [Checkstyle AvoidStaticImport Documentation](https://checkstyle.org/checks/imports/avoidstaticimport.html).

## Usage

To configure this Checkstyle rule, add the following module to your Checkstyle configuration file (`checkstyle.xml`):

```xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="AvoidStaticImport"/>
  </module>
</module>
```

## Example

Below is an example showing how the `AvoidStaticImport` recipe transforms your code.

### Input

The following class imports static members from `java.lang.Math` and `java.util.Collections`, which violates the rule.

```java
import static java.lang.Math.PI;
import static java.util.Collections.emptyList;

import java.util.List;

public class ExampleClass {
    double circumference(double radius) {
        final List<String> empty = emptyList();
        return 2 * PI * radius + empty.size();
    }
}
```

### Output

After applying the recipe, the static imports are replaced with qualified references and a regular import for `java.util.Collections`.

```java
import java.util.Collections;
import java.util.List;

public class ExampleClass {
    double circumference(double radius) {
        final List<String> empty = Collections.emptyList();
        return 2 * Math.PI * radius + empty.size();
    }
}
```

### Diff

This diff highlights the exact changes made by OpenRewrite:

```diff
--- a/ExampleClass.java
+++ b/ExampleClass.java
@@ -1,9 +1,9 @@
-import static java.lang.Math.PI;
-import static java.util.Collections.emptyList;
-
+import java.util.Collections;
 import java.util.List;
 
 public class ExampleClass {
     double circumference(double radius) {
-        final List<String> empty = emptyList();
-        return 2 * PI * radius + empty.size();
+        final List<String> empty = Collections.emptyList();
+        return 2 * Math.PI * radius + empty.size();
     }
 }
```
