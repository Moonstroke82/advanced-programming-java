package de.dhbw.tdd.exercise;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Exercises for session 2 (test-driven development). All tests are red at the start.
 * Make them green ONE AT A TIME, in the order below, with the simplest code each time - then refactor.
 * Do not change the tests.
 */
class DelayClassifierExerciseTest {

    private DelayClassifier classifier;

    @BeforeEach
    void setUp() {
        classifier = new DelayClassifier();
    }

    @Test
    @DisplayName("Exercise 1a: no delay is on time")
    void noDelay() {
        assertEquals("on time", classifier.classify(0));
    }

    @Test
    @DisplayName("Exercise 1b: up to 5 minutes is still on time")
    void upToFiveMinutes() {
        assertEquals("on time", classifier.classify(5));
    }

    @Test
    @DisplayName("Exercise 1c: 6 to 15 minutes is slightly late")
    void slightlyLate() {
        assertEquals("slightly late", classifier.classify(6));
        assertEquals("slightly late", classifier.classify(15));
    }

    @Test
    @DisplayName("Exercise 1d: more than 15 minutes is late")
    void late() {
        assertEquals("late", classifier.classify(16));
        assertEquals("late", classifier.classify(240));
    }

    @Test
    @DisplayName("Exercise 1e: a negative delay means early")
    void early() {
        assertEquals("early", classifier.classify(-2));
    }

    @Test
    @DisplayName("Exercise 2: punctuality in percent")
    void punctuality() {
        assertEquals(50, classifier.punctualityPercent(new int[]{0, 3, 12, 7}));
        assertEquals(66, classifier.punctualityPercent(new int[]{1, 2, 30}));
        assertEquals(100, classifier.punctualityPercent(new int[]{}));
    }
}
