# CustomImportOrder Recipe

The `CustomImportOrder` recipe fixes Checkstyle CustomImportOrder violations by grouping, sorting, and separating import declarations according to the configured Checkstyle rules.

For more detailed information on this rule, please refer to the official [Checkstyle CustomImportOrder Documentation](https://checkstyle.org/checks/imports/customimportorder.html).

## Usage

To configure this Checkstyle rule, add the following module to your Checkstyle configuration file (`checkstyle.xml`):

```xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="CustomImportOrder">
      <property name="customImportOrderRules"
                value="STATIC, STANDARD_JAVA_PACKAGE, THIRD_PARTY_PACKAGE"/>
    </module>
  </module>
</module>
```

## Example

Below is an example showing how the `CustomImportOrder` recipe transforms your code.

### Input

The following class has out-of-order import groups without blank-line group separation.

```java
package com.example;

import java.util.List;
import static java.util.Collections.emptyList;
import org.example.Helper;

public class ExampleClass {
}
```

### Output

After applying the recipe, imports are grouped and separated cleanly.

```java
package com.example;

import static java.util.Collections.emptyList;

import java.util.List;

import org.example.Helper;

public class ExampleClass {
}
```

### Diff

This diff highlights the exact changes made by OpenRewrite:

```diff
--- a/ExampleClass.java
+++ b/ExampleClass.java
@@ -3,3 +3,5 @@
-import java.util.List;
 import static java.util.Collections.emptyList;
+
+import java.util.List;
+
 import org.example.Helper;
```
