package de.dhbw.tdd.demo;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Demo for session 2: structure of unit tests and the red - green - refactor cycle.
 *
 * Live in class:
 * 1. RED      - write firstTransition() before TrainStatus.next() exists; it does not compile / fails.
 * 2. GREEN    - simplest code that passes: return "departed";
 * 3. REFACTOR - add the other tests, then replace the special cases by the ORDER array.
 */
class TddDemoTest {

    private TrainStatus status;

    @BeforeEach                       // runs before every test: each test gets a fresh object
    void setUp() {
        status = new TrainStatus();
    }

    @AfterEach                        // runs after every test, e.g. to close files (not needed here)
    void tearDown() {
    }

    @Test
    @DisplayName("Step 1: scheduled -> departed")
    void firstTransition() {
        // given
        String state = "scheduled";
        // when
        String next = status.next(state);
        // then
        assertEquals("departed", next);
    }

    @Test
    @DisplayName("Step 3: the whole order of states")
    void allTransitions() {
        assertEquals("running", status.next("departed"));
        assertEquals("arrived", status.next("running"));
        assertEquals("arrived", status.next("arrived"));
    }

    @Test
    @DisplayName("Step 3: unknown states")
    void unknownState() {
        assertEquals("unknown", status.next("teleported"));
    }
}
