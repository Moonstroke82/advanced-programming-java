package de.dhbw.basics.exercise;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Exercises for session 1. All tests are red at the start.
 * Implement the methods in src/main/java/de/dhbw/basics/exercise/JourneyInfo.java until they are green.
 * Do not change the tests.
 */
class JourneyInfoExerciseTest {

    private final JourneyInfo info = new JourneyInfo();

    @Test
    @DisplayName("Exercise 1: text for the departure board")
    void describe() {
        assertEquals("RE 4 to Mannheim Hbf, platform 3", info.describe("RE 4", "Mannheim Hbf", 3));
        assertEquals("ICE 75 to Basel SBB, platform 11", info.describe("ICE 75", "Basel SBB", 11));
    }

    @Test
    @DisplayName("Exercise 2: long journeys take more than 120 minutes")
    void isLongJourney() {
        assertTrue(info.isLongJourney(121));
        assertFalse(info.isLongJourney(120));
        assertFalse(info.isLongJourney(45));
    }

    @Test
    @DisplayName("Exercise 3: arrival time in minutes after midnight")
    void arrivalMinute() {
        assertEquals(680, info.arrivalMinute(595, 85));
        assertEquals(30, info.arrivalMinute(1400, 70));   // after midnight
        assertEquals(0, info.arrivalMinute(1380, 60));    // exactly midnight
    }
}
