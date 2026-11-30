package de.dhbw.objectcontract.exercise;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Exercises for session 8 (the Object contract). All tests are red at the start.
 * Implement the methods in SeatId and Booking. Do not change the tests.
 */
class ObjectContractExerciseTest {

    @Test
    @DisplayName("Exercise 1a: equals - reflexive, symmetric, null-safe, type-safe")
    void equalsContract() {
        SeatId a = new SeatId(7, 63);
        SeatId b = new SeatId(7, 63);
        SeatId c = new SeatId(7, 64);
        assertTrue(a.equals(a));
        assertTrue(a.equals(b) && b.equals(a));
        assertFalse(a.equals(c));
        assertFalse(a.equals(new SeatId(8, 63)));
        assertFalse(a.equals(null));
        assertFalse(a.equals("W7-63"));
    }

    @Test
    @DisplayName("Exercise 1b: equal objects have equal hash codes - and work in HashSet and HashMap")
    void hashCodeContract() {
        SeatId a = new SeatId(7, 63);
        SeatId b = new SeatId(7, 63);
        assertEquals(a.hashCode(), b.hashCode());

        Set<SeatId> reserved = new HashSet<>(List.of(a, b, new SeatId(3, 12)));
        assertEquals(2, reserved.size());
        Map<SeatId, String> passengers = new HashMap<>();
        passengers.put(a, "Aylin");
        assertEquals("Aylin", passengers.get(new SeatId(7, 63)));
    }

    @Test
    @DisplayName("Exercise 1c: toString")
    void toStringFormat() {
        assertEquals("W7-63", new SeatId(7, 63).toString());
    }

    @Test
    @DisplayName("Exercise 2: an entity is equal by its identity (booking number) only")
    void entityEquality() {
        Booking original = new Booking("B-1001", "Aylin Kaya");
        Booking corrected = new Booking("B-1001", "Aylin Kaya-Schmidt");
        Booking other = new Booking("B-1002", "Aylin Kaya");

        assertEquals(original, corrected);
        assertEquals(original.hashCode(), corrected.hashCode());
        assertNotEquals(original, other);
        assertFalse(original.equals(null));

        Set<Booking> bookings = new HashSet<>(List.of(original, corrected, other));
        assertEquals(2, bookings.size());

        int before = original.hashCode();
        original.setPassenger("Someone");          // the hash code must not change with mutable fields
        assertEquals(before, original.hashCode());
    }
}
