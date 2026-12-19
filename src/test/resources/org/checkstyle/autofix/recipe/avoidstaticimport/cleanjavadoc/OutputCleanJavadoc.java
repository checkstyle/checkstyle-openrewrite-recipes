/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.imports.AvoidStaticImportCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.avoidstaticimport.cleanjavadoc;

/**
 * Entity type of a {@link ConfigEntity}.
 *
 * @see ConfigEntity
 */
public class OutputCleanJavadoc {

    /**
     * Configuration entity descriptor.
     */
    public interface ConfigEntity {

        String entityName();

    }

}
