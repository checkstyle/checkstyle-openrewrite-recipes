/*xml
<module name="Checker">
  <module name="TreeWalker">
    <module name="com.puppycrawl.tools.checkstyle.checks.coding.UnnecessarySemicolonInTryWithResourcesCheck"/>
  </module>
</module>
*/

package org.checkstyle.autofix.recipe.unnecessarysemicolonintrywithresources.defaultoption;

import java.io.Closeable;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

public class InputDefaultOption {

    void oneResource() throws IOException {
        try (Reader first = new StringReader("a");) { // violation 'Unnecessary semicolon'
            first.read();
        }
    }

    void severalResources() throws IOException {
        try (Reader first = new StringReader("a");
             Reader second = new StringReader("b");) { // violation 'Unnecessary semicolon'
            first.read();
            second.read();
        }
    }

    void existingVariable(Reader first) throws IOException {
        try (first;) { // violation 'Unnecessary semicolon'
            first.read();
        }
    }

    void nestedInBody() throws IOException {
        try (Reader first = new StringReader("a")) {
            try (Reader second = new StringReader("b");) { // violation 'Unnecessary semicolon'
                second.read();
            }
            first.read();
        }
    }

    void nestedInResource() throws IOException {
        try (Closeable first = () -> {
            try (Reader second = new StringReader("b");) { // violation 'Unnecessary semicolon'
                second.read();
            }
        }) {
            System.out.println(first);
        }
    }

    void withCatchAndFinally() {
        try (Reader first = new StringReader("a");) { // violation 'Unnecessary semicolon'
            first.read();
        }
        catch (IOException exception) {
            exception.printStackTrace();
        }
        finally {
            System.out.println("done");
        }
    }

    void commentsAreKept() throws IOException {
        try (Reader first = new StringReader("a"); /* after */) { // violation 'Unnecessary semicolon'
            first.read();
        }
        try (Reader first = new StringReader("a") /* before */;) { // violation 'Unnecessary semicolon'
            first.read();
        }
    }

    void noViolation() throws IOException {
        try (Reader first = new StringReader("a")) {
            first.read();
        }
        try (Reader first = new StringReader("a");
             Reader second = new StringReader("b");
        ) {
            first.read();
            second.read();
        }
        try {
            System.out.println("no resources");
        }
        finally {
            System.out.println("done");
        }
    }
}
