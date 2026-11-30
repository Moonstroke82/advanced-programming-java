package de.dhbw.enums.exercise;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Exercises 4 and 5 for session 5. All tests are red at the start.
 * Implement TrainState and SeatClass in src/main/java/de/dhbw/enums/exercise. Do not change the tests.
 */
class EnumsExerciseTest {

    @Test
    @DisplayName("Exercise 4a: next state")
    void next() {
        assertEquals(TrainState.DEPARTED, TrainState.SCHEDULED.next());
        assertEquals(TrainState.RUNNING, TrainState.DEPARTED.next());
        assertEquals(TrainState.ARRIVED, TrainState.RUNNING.next());
        assertEquals(TrainState.ARRIVED, TrainState.ARRIVED.next());
        assertEquals(TrainState.CANCELLED, TrainState.CANCELLED.next());
    }

    @Test
    @DisplayName("Exercise 4b: moving states")
    void moving() {
        assertTrue(TrainState.DEPARTED.isMoving());
        assertTrue(TrainState.RUNNING.isMoving());
        assertFalse(TrainState.SCHEDULED.isMoving());
        assertFalse(TrainState.CANCELLED.isMoving());
    }

    @Test
    @DisplayName("Exercise 5a/b: seat classes with code and price factor")
    void seatClass() {
        assertEquals("1", SeatClass.FIRST.getCode());
        assertEquals("2", SeatClass.SECOND.getCode());
        assertEquals(1500, SeatClass.FIRST.price(1000));
        assertEquals(1000, SeatClass.SECOND.price(1000));
        assertEquals(1498, SeatClass.FIRST.price(999));     // 1498.5 rounded down
    }

    @Test
    @DisplayName("Exercise 5c: seat class from a code")
    void fromCode() {
        assertEquals(SeatClass.FIRST, SeatClass.fromCode("1"));
        assertEquals(SeatClass.SECOND, SeatClass.fromCode("2"));
        assertEquals(SeatClass.SECOND, SeatClass.fromCode("x"));
    }
}
