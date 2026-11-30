package de.dhbw.setup;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Run this test class before session 1 (setup guide, step 5).
 * If all tests are green, Java, IntelliJ, Maven and JUnit work together.
 */
@DisplayName("Setup check")
class SetupCheckTest {

    @Test
    @DisplayName("The project runs with Java 25 or newer")
    void javaVersionIs25OrNewer() {
        int version = Runtime.version().feature();
        assertTrue(version >= 25,
                "The project runs with Java " + version + ", but the course needs Java 25. "
                        + "Fix: File > Project Structure > Project > SDK = 25 (setup guide, step 4).");
    }

    @Test
    @DisplayName("Source files are read as UTF-8")
    void sourceFilesAreUtf8() {
        String station = "Köln Hbf";
        assertEquals(8, station.length(),
                "Special characters are not read correctly. Check that the project encoding is UTF-8.");
    }

    @Test
    @DisplayName("JUnit runs your tests")
    void junitWorks() {
        assertEquals(4, 2 + 2);
    }
}
