package de.dhbw.associations.exercise;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Exercises for session 5. All tests are red at the start.
 * Implement FareCalculator, CancellationAnnouncement, Depot and Locomotive
 * in src/main/java/de/dhbw/associations/exercise. Do not change the tests.
 */
class AssociationsExerciseTest {

    private final FareCalculator fares = new FareCalculator();

    @Test
    @DisplayName("Exercise 1a: base fare")
    void baseFare() {
        assertEquals(2000, fares.price(100));
    }

    @Test
    @DisplayName("Exercise 1b: first class (overloaded with boolean)")
    void firstClass() {
        assertEquals(3000, fares.price(100, true));
        assertEquals(2000, fares.price(100, false));
        assertEquals(90, fares.price(3, true));
    }

    @Test
    @DisplayName("Exercise 1c: groups (overloaded with int)")
    void groups() {
        assertEquals(8000, fares.price(100, 4));
        assertEquals(9000, fares.price(100, 5));     // 10,000 minus 10 %
    }

    @Test
    @DisplayName("Exercise 2: a cancellation announcement overrides text()")
    void cancellation() {
        Announcement a = new CancellationAnnouncement("RE 4", "S 1");
        assertEquals("Attention please: RE 4 is cancelled today. Please use S 1.", a.text());
    }

    @Test
    @DisplayName("Exercise 3: stationing a locomotive sets both sides")
    void station() {
        Depot mannheim = new Depot("Mannheim");
        Locomotive loco = new Locomotive("146 112");
        mannheim.station(loco);
        assertSame(mannheim, loco.getDepot());
        assertEquals(List.of(loco), mannheim.locomotives());
    }

    @Test
    @DisplayName("Exercise 3: moving a locomotive removes it from the old depot")
    void move() {
        Depot mannheim = new Depot("Mannheim");
        Depot karlsruhe = new Depot("Karlsruhe");
        Locomotive loco = new Locomotive("146 112");
        mannheim.station(loco);
        karlsruhe.station(loco);
        assertSame(karlsruhe, loco.getDepot());
        assertTrue(mannheim.locomotives().isEmpty());
        assertEquals(1, karlsruhe.locomotives().size());
    }

    @Test
    @DisplayName("Exercise 3: releasing and read-only list")
    void release() {
        Depot mannheim = new Depot("Mannheim");
        Locomotive loco = new Locomotive("146 112");
        mannheim.station(loco);
        mannheim.release(loco);
        assertNull(loco.getDepot());
        assertTrue(mannheim.locomotives().isEmpty());
        assertThrows(UnsupportedOperationException.class, () -> mannheim.locomotives().add(loco));
    }
}
