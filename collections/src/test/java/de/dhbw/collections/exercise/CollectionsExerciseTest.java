package de.dhbw.collections.exercise;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Exercises for session 4. All tests are red at the start.
 * Implement TrainConsist and StationDirectory in src/main/java/de/dhbw/collections/exercise.
 * Do not change the tests.
 */
class CollectionsExerciseTest {

    @Test
    @DisplayName("Exercise 1a/b: coupling and uncoupling wagons")
    void coupling() {
        TrainConsist train = new TrainConsist();
        train.couple("W1");
        train.couple("W2");
        train.coupleAtFront("LOCO");
        assertEquals(3, train.size());
        assertTrue(train.uncouple("W1"));
        assertFalse(train.uncouple("W9"));
        assertEquals(2, train.size());
    }

    @Test
    @DisplayName("Exercise 1c: position from the front, starting at 1")
    void position() {
        TrainConsist train = new TrainConsist();
        train.couple("LOCO");
        train.couple("W1");
        train.couple("W2");
        assertEquals(1, train.positionOf("LOCO"));
        assertEquals(3, train.positionOf("W2"));
        assertEquals(-1, train.positionOf("W7"));
    }

    @Test
    @DisplayName("Exercise 1d: the wagon list cannot be changed from outside")
    void readOnly() {
        TrainConsist train = new TrainConsist();
        train.couple("LOCO");
        train.couple("W1");
        List<String> wagons = train.wagons();
        assertEquals(List.of("LOCO", "W1"), wagons);
        assertThrows(UnsupportedOperationException.class, () -> wagons.add("W2"));
        assertEquals(2, train.size());
    }

    @Test
    @DisplayName("Exercise 2a: station names by code")
    void stations() {
        StationDirectory dir = new StationDirectory();
        dir.register("RM", "Mannheim Hbf");
        dir.register("RH", "Heidelberg Hbf");
        dir.register("RM", "Mannheim Hauptbahnhof");
        assertEquals("Mannheim Hauptbahnhof", dir.nameOf("RM"));
        assertEquals("unknown station", dir.nameOf("XX"));
    }

    @Test
    @DisplayName("Exercise 2b: codes in alphabetical order")
    void sortedCodes() {
        StationDirectory dir = new StationDirectory();
        dir.register("RM", "Mannheim Hbf");
        dir.register("FF", "Frankfurt (Main) Hbf");
        dir.register("RH", "Heidelberg Hbf");
        assertEquals(List.of("FF", "RH", "RM"), dir.sortedCodes());
    }

    @Test
    @DisplayName("Exercise 2c: distinct destinations in order of first appearance")
    void distinct() {
        StationDirectory dir = new StationDirectory();
        List<String> departures = List.of("Basel", "Mainz", "Basel", "Köln", "Mainz");
        assertEquals(List.of("Basel", "Mainz", "Köln"), new ArrayList<>(dir.distinctDestinations(departures)));
    }

    @Test
    @DisplayName("Exercise 2d: number of departures per destination")
    void count() {
        StationDirectory dir = new StationDirectory();
        Map<String, Integer> counts = dir.countByDestination(List.of("Basel", "Mainz", "Basel", "Köln", "Basel"));
        assertEquals(3, counts.get("Basel"));
        assertEquals(1, counts.get("Mainz"));
        assertEquals(1, counts.get("Köln"));
        assertEquals(3, counts.size());
    }
}
