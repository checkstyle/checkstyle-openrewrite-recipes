# RedundantModifier Recipe

The `RedundantModifier` recipe fixes Checkstyle RedundantModifier violations by removing the reported modifiers. Comments and annotations next to them are kept.

For more detailed information on this rule, please refer to the official [Checkstyle RedundantModifier Documentation](https://checkstyle.org/checks/modifier/redundantmodifier.html).

## Limitations

The following violations are left for manual review:

- `public` on a constructor of a class that is `public` itself or is a member of an interface, while its enclosing type is not public. Such a class can still be used in other packages through a public subclass of the enclosing type, and a record does not compile without this modifier;
- `public` on a constructor of a class that implements `java.io.Externalizable`, because deserialization needs it;
- a modifier with an annotation right before it, for example `abstract` in `public @Deprecated abstract int size();`;
- `final` in `value instanceof final String _`.

The recipe removes `public` from other reported constructors. If such a constructor is called through reflection with `Class.getConstructor()`, suppress the violation.

Set the `jdkVersion` property of the check to the version of your project. The default value also reports `strictfp`, which still has an effect before JDK 17.

## Usage

To configure this Checkstyle rule, add the following module to your Checkstyle configuration file (`checkstyle.xml`):

```xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="RedundantModifier"/>
  </module>
</module>
```

## Example

Below is an example showing how the `RedundantModifier` recipe transforms your code.

### Input

The modifiers of the interface members and the `public` modifier of the constructor have no effect.

```java
public interface Shape {
    public static final int SIDES = 4;

    public abstract void draw(final int scale);
}

class Square {
    public Square() {
    }
}
```

### Output

After applying the recipe, the redundant modifiers are removed.

```java
public interface Shape {
    int SIDES = 4;

    void draw(int scale);
}

class Square {
    Square() {
    }
}
```

### Diff

This diff highlights the exact changes made by OpenRewrite:

```diff
--- a/Shape.java
+++ b/Shape.java
@@ -1,10 +1,10 @@
 public interface Shape {
-    public static final int SIDES = 4;
+    int SIDES = 4;
 
-    public abstract void draw(final int scale);
+    void draw(int scale);
 }
 
 class Square {
-    public Square() {
+    Square() {
     }
 }
```
