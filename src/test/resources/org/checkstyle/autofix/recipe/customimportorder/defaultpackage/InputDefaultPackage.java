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

import org.junit.jupiter.api.Test;
import java.util.List; // violation 'wrong order'

public class InputDefaultPackage {

    private List<Test> tests;

}
