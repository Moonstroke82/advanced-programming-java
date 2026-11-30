package de.dhbw.generics.exercise;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Exercises for session 6 (generics). All tests are red at the start.
 * Implement Waitlist and Statistics in src/main/java/de/dhbw/generics/exercise. Do not change the tests.
 */
class GenericsExerciseTest {

    @Test
    @DisplayName("Exercise 1: a waitlist of Strings")
    void waitlistOfStrings() {
        Waitlist<String> list = new Waitlist<>(2);
        assertTrue(list.add("Aylin"));
        assertTrue(list.add("Ben"));
        assertTrue(list.isFull());
        assertFalse(list.add("Clara"));
        assertEquals("Aylin", list.next());
        assertEquals(1, list.size());
        assertEquals("Ben", list.next());
        assertNull(list.next());
    }

    @Test
    @DisplayName("Exercise 1: the same class for another type")
    void waitlistOfIntegers() {
        Waitlist<Integer> seats = new Waitlist<>(3);
        seats.add(12);
        seats.add(40);
        int first = seats.next();                  // no cast: the type is Integer
        assertEquals(12, first);
        assertFalse(seats.isFull());
    }

    @Test
    @DisplayName("Exercise 2: average for any Number type")
    void average() {
        assertEquals(4.0, Statistics.average(List.of(2, 4, 6)), 0.001);
        assertEquals(2.25, Statistics.average(List.of(1.5, 3.0)), 0.001);
        assertEquals(0.0, Statistics.average(List.<Long>of()), 0.001);
    }

    @Test
    @DisplayName("Exercise 3: maximum of comparable elements")
    void max() {
        assertEquals(65, Statistics.max(List.of(2, 5, 65, 4)));
        assertEquals("Mainz", Statistics.max(List.of("Basel", "Mainz", "Köln")));
        assertNull(Statistics.max(List.<String>of()));
    }
}
