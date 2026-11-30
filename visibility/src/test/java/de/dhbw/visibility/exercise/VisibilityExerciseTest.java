package de.dhbw.visibility.exercise;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Exercises for session 3. All tests are red at the start.
 * Implement Passenger and SeatReservation in src/main/java/de/dhbw/visibility/exercise.
 * Some tests look at the class itself (reflection) to check that your fields are encapsulated.
 * Do not change the tests.
 */
class VisibilityExerciseTest {

    @Test
    @DisplayName("Exercise 1a/b: a passenger with name and age")
    void passenger() {
        Passenger p = new Passenger("Aylin", 34);
        assertEquals("Aylin", p.getName());
        assertEquals(34, p.getAge());
    }

    @Test
    @DisplayName("Exercise 1c: setters keep the rules")
    void passengerRules() {
        Passenger p = new Passenger("Aylin", 34);
        p.setAge(-3);
        p.setAge(130);
        p.setName("  ");
        p.setName(null);
        assertEquals(34, p.getAge());
        assertEquals("Aylin", p.getName());
        p.setAge(35);
        p.setName("Aylin K.");
        assertEquals(35, p.getAge());
        assertEquals("Aylin K.", p.getName());
    }

    @Test
    @DisplayName("Exercise 1d: children are younger than 15")
    void child() {
        assertTrue(new Passenger("Ben", 14).isChild());
        assertFalse(new Passenger("Clara", 15).isChild());
    }

    @Test
    @DisplayName("Exercise 1: all fields of Passenger are private")
    void passengerEncapsulated() {
        Field[] fields = Passenger.class.getDeclaredFields();
        assertTrue(fields.length >= 2, "Passenger needs fields for name and age");
        for (Field f : fields) {
            assertTrue(Modifier.isPrivate(f.getModifiers()), "Field " + f.getName() + " must be private");
        }
    }

    @Test
    @DisplayName("Exercise 2: a seat reservation")
    void reservation() {
        SeatReservation r = new SeatReservation("ICE 75", 7, 63);
        assertEquals("ICE 75", r.getTrainNumber());
        assertEquals(7, r.getWagon());
        assertEquals(63, r.getSeat());
        assertEquals("ICE 75, wagon 7, seat 63", r.label());
    }

    @Test
    @DisplayName("Exercise 2: a reservation is immutable (private final fields, no setters)")
    void reservationImmutable() {
        Field[] fields = SeatReservation.class.getDeclaredFields();
        assertTrue(fields.length >= 3, "SeatReservation needs fields for train number, wagon and seat");
        for (Field f : fields) {
            assertTrue(Modifier.isPrivate(f.getModifiers()), "Field " + f.getName() + " must be private");
            assertTrue(Modifier.isFinal(f.getModifiers()), "Field " + f.getName() + " must be final");
        }
        for (Method m : SeatReservation.class.getDeclaredMethods()) {
            assertFalse(m.getName().startsWith("set"), "No setters allowed: " + m.getName());
        }
    }
}
