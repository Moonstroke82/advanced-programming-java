package de.dhbw.records.exercise;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Exercises for session 8 (records). All tests are red at the start.
 * Implement Connection and Itinerary in src/main/java/de/dhbw/records/exercise. Do not change the tests.
 */
class RecordsExerciseTest {

    private final Connection maHd = new Connection("Mannheim Hbf", "Heidelberg Hbf", 12);
    private final Connection hdS = new Connection("Heidelberg Hbf", "Stuttgart Hbf", 41);

    @Test
    @DisplayName("Exercise 3a: validation in the compact constructor")
    void validation() {
        assertThrows(IllegalArgumentException.class, () -> new Connection("A", "B", 0));
        assertThrows(IllegalArgumentException.class, () -> new Connection("A", "A", 5));
    }

    @Test
    @DisplayName("Exercise 3b/c: reversed and withDelay create new records")
    void newRecords() {
        assertEquals(new Connection("Heidelberg Hbf", "Mannheim Hbf", 12), maHd.reversed());
        Connection late = maHd.withDelay(5);
        assertEquals(17, late.minutes());
        assertEquals(12, maHd.minutes());            // the original is unchanged
        assertNotSame(maHd, late);
    }

    @Test
    @DisplayName("Exercise 4a: an itinerary is protected against outside changes")
    void defensiveCopy() {
        List<Connection> legs = new ArrayList<>(List.of(maHd, hdS));
        Itinerary itinerary = new Itinerary(legs);
        legs.clear();                                  // changing the original list ...
        assertEquals(2, itinerary.legs().size());      // ... does not change the record
        assertThrows(UnsupportedOperationException.class, () -> itinerary.legs().add(maHd));
    }

    @Test
    @DisplayName("Exercise 4a: legs must connect")
    void legsMustConnect() {
        assertThrows(IllegalArgumentException.class, () -> new Itinerary(List.of()));
        assertThrows(IllegalArgumentException.class, () -> new Itinerary(List.of(hdS, maHd)));
    }

    @Test
    @DisplayName("Exercise 4b/c: total time and route")
    void totalAndRoute() {
        Itinerary itinerary = new Itinerary(List.of(maHd, hdS));
        assertEquals(53, itinerary.totalMinutes());
        assertEquals("Mannheim Hbf -> Heidelberg Hbf -> Stuttgart Hbf", itinerary.route());
    }
}
