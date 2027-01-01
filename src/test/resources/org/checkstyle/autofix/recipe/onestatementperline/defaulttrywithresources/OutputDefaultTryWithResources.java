/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.OneStatementPerLineCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.onestatementperline.defaulttrywithresources;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

public class OutputDefaultTryWithResources {

    void test() throws Exception {
        try (InputStream in1 = new ByteArrayInputStream(new byte[0]); InputStream in2 = new ByteArrayInputStream(new byte[0])) {
        }
    }
}
