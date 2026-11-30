package de.dhbw.classes.exercise;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Exercises for session 2. All tests are red at the start.
 * Implement Wagon, SleeperWagon and TrainInspector in src/main/java/de/dhbw/classes/exercise.
 * Do not change the tests.
 */
class ClassesExerciseTest {

    @Test
    @DisplayName("Exercise 1: a wagon with number and seats")
    void wagon() {
        Wagon wagon = new Wagon(5, 64);
        assertEquals(5, wagon.getNumber());
        assertEquals(64, wagon.getSeats());
        assertEquals(14, wagon.freeSeats(50));
        assertEquals(0, wagon.freeSeats(70));     // overfull: still 0, not -6
    }

    @Test
    @DisplayName("Exercise 2: a standard wagon has 80 seats (this(...))")
    void standardWagon() {
        Wagon wagon = new Wagon(3);
        assertEquals(3, wagon.getNumber());
        assertEquals(80, wagon.getSeats());
    }

    @Test
    @DisplayName("Exercise 3: a sleeper wagon is a wagon (super(...))")
    void sleeperWagon() {
        SleeperWagon sleeper = new SleeperWagon(9, 10, true);
        assertInstanceOf(Wagon.class, sleeper);
        assertEquals(9, sleeper.getNumber());
        assertEquals(40, sleeper.getSeats());
        assertEquals(10, sleeper.getCompartments());
        assertTrue(sleeper.hasShower());
        assertFalse(new SleeperWagon(10, 8, false).hasShower());
    }

    @Test
    @DisplayName("Exercise 4: inspecting a train with different wagons")
    void inspector() {
        Wagon[] nightTrain = {
                new Wagon(1, 64),
                new SleeperWagon(2, 10, true),
                new SleeperWagon(3, 10, false),
                new SleeperWagon(4, 8, true)
        };
        TrainInspector inspector = new TrainInspector();
        assertEquals(64 + 40 + 40 + 32, inspector.totalSeats(nightTrain));
        assertEquals(2, inspector.countShowers(nightTrain));
    }
}
