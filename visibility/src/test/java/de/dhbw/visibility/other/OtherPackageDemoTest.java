package de.dhbw.visibility.other;

import de.dhbw.visibility.demo.AccessExample;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Demo for session 3: this test is in ANOTHER package than AccessExample.
 */
class OtherPackageDemoTest {

    @Test
    @DisplayName("Demo 3: other package - only public is visible")
    void otherPackage() {
        AccessExample example = new AccessExample();
        System.out.println(example.publicField);
        // System.out.println(example.protectedField); // compiler error: not a subclass, other package
        // System.out.println(example.packageField);   // compiler error: other package
    }

    /** A subclass in another package sees protected members - through inheritance. */
    static class SpecialExample extends AccessExample {
        String readProtected() {
            return protectedField;                     // allowed: inherited protected field
        }
    }

    @Test
    @DisplayName("Demo 4: a subclass in another package sees protected")
    void subclass() {
        System.out.println(new SpecialExample().readProtected());
    }
}
