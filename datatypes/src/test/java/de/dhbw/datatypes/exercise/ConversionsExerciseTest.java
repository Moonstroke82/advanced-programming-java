package de.dhbw.datatypes.exercise;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Exercises for session 1. All tests are red at the start.
 * Implement the methods in src/main/java/de/dhbw/datatypes/exercise/Conversions.java until they are green.
 * Do not change the tests. For each exercise, also answer the question in the display name.
 */
class ConversionsExerciseTest {

    private final Conversions conversions = new Conversions();

    @Test
    @DisplayName("Exercise 1: char -> int. Widening or narrowing? Do you need a cast?")
    void toCode() {
        assertEquals(49, conversions.toCode('1'));
        assertEquals(65, conversions.toCode('A'));
    }

    @Test
    @DisplayName("Exercise 2: int -> byte. Widening or narrowing? Explain the result for 200.")
    void toByte() {
        assertEquals(127, conversions.toByte(127));
        assertEquals(-128, conversions.toByte(128));
        assertEquals(-56, conversions.toByte(200));
    }

    @Test
    @DisplayName("Exercise 3: minutes -> milliseconds. Why does minutes * 60_000 fail for 50,000 minutes?")
    void minutesToMillis() {
        assertEquals(3_600_000L, conversions.minutesToMillis(60));
        assertEquals(3_000_000_000L, conversions.minutesToMillis(50_000));
    }

    @Test
    @DisplayName("Exercise 4: euros -> cents. Why is a plain (int) cast not enough?")
    void toCents() {
        assertEquals(1999, conversions.toCents(19.99));
        assertEquals(435, conversions.toCents(4.35));
        assertEquals(250, conversions.toCents(2.5));
    }

    @Test
    @DisplayName("Exercise 5: String -> int. Which class helps?")
    void parsePlatform() {
        assertEquals(11, conversions.parsePlatform("11"));
        assertEquals(3, conversions.parsePlatform("3"));
    }
}
