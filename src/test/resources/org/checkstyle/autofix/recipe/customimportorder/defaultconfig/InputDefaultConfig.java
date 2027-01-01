/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.imports.CustomImportOrderCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.customimportorder.defaultconfig;

import java.util.List;

import java.io.File; // violation 'Extra separation in import group'
import org.junit.jupiter.api.Test;

import java.util.Map; // violation 'Extra separation in import group'

public class InputDefaultConfig {

    private List<File> files;
    private Map<String, Test> tests;

}
