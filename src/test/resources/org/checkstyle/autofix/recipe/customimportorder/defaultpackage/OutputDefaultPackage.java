/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.imports.CustomImportOrderCheck">
      <property name="customImportOrderRules"
        value="SAME_PACKAGE(2), STANDARD_JAVA_PACKAGE, THIRD_PARTY_PACKAGE"/>
    </module>
  </module>
</module>
*/

import java.util.List;

import org.junit.jupiter.api.Test;

public class OutputDefaultPackage {

    private List<Test> tests;

}
