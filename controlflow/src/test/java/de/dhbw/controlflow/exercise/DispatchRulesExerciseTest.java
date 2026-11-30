package de.dhbw.controlflow.exercise;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Exercises for session 4. All tests are red at the start.
 * Implement DispatchRules in src/main/java/de/dhbw/controlflow/exercise. Do not change the tests.
 */
class DispatchRulesExerciseTest {

    private final DispatchRules rules = new DispatchRules();

    @Test
    @DisplayName("Exercise 3: the largest delay (for loop)")
    void maxDelay() {
        assertEquals(65, rules.maxDelay(List.of(2, 5, 3, 8, 65, 4)));
        assertEquals(0, rules.maxDelay(List.of()));
    }

    @Test
    @DisplayName("Exercise 4: countdown (while loop)")
    void countdown() {
        assertEquals(List.of(3, 2, 1, 0), rules.countdown(3));
        assertEquals(List.of(0), rules.countdown(0));
    }

    @Test
    @DisplayName("Exercise 5: train category (switch expression)")
    void category() {
        assertEquals("long-distance", rules.category("ICE"));
        assertEquals("long-distance", rules.category("EC"));
        assertEquals("regional", rules.category("S"));
        assertEquals("unknown", rules.category("BUS"));
    }

    @Test
    @DisplayName("Exercise 6a: replacement bus (&&, !)")
    void replacementBus() {
        assertTrue(rules.orderReplacementBus(true, true, false));
        assertFalse(rules.orderReplacementBus(true, true, true));
        assertFalse(rules.orderReplacementBus(true, false, false));
        assertFalse(rules.orderReplacementBus(false, true, false));
    }

    @Test
    @DisplayName("Exercise 6b: exactly one class (^)")
    void classChoice() {
        assertTrue(rules.validClassChoice(true, false));
        assertTrue(rules.validClassChoice(false, true));
        assertFalse(rules.validClassChoice(true, true));
        assertFalse(rules.validClassChoice(false, false));
    }
}
