package de.dhbw.interfaces.exercise;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Exercise 3 for session 3. All tests are red at the start.
 * Implement DefaultWagon, PassengerWagon and FreightWagon in src/main/java/de/dhbw/interfaces/exercise.
 * The interfaces Wagon and Bookable are given. Do not change the tests.
 */
class InterfacesExerciseTest {

    @Test
    @DisplayName("Exercise 3a: every wagon has a position")
    void position() {
        Wagon w = new FreightWagon(12, 60);
        assertEquals(12, w.getPosition());
        w.setPosition(3);                       // the train is rearranged
        assertEquals(3, w.getPosition());
    }

    @Test
    @DisplayName("Exercise 3b/c: each wagon describes its load")
    void loadDescription() {
        Wagon[] train = {new PassengerWagon(1, 64), new FreightWagon(2, 60)};
        assertEquals("64 seats", train[0].loadDescription());
        assertEquals("60 t", train[1].loadDescription());
    }

    @Test
    @DisplayName("Exercise 3b: passenger wagons can be booked")
    void booking() {
        Bookable wagon = new PassengerWagon(1, 10);
        assertTrue(wagon.book(4));
        assertTrue(wagon.book(6));
        assertFalse(wagon.book(1));             // full
        assertEquals(0, wagon.freeSeats());
    }

    @Test
    @DisplayName("Exercise 3b: a failed booking changes nothing")
    void failedBooking() {
        PassengerWagon wagon = new PassengerWagon(1, 10);
        assertFalse(wagon.book(11));
        assertFalse(wagon.book(0));             // booking nothing is not a booking
        assertEquals(10, wagon.freeSeats());
    }

    @Test
    @DisplayName("Exercise 3: only passenger wagons are bookable")
    void onlyPassengerWagonsBookable() {
        Wagon passenger = new PassengerWagon(1, 64);
        Wagon freight = new FreightWagon(2, 60);
        assertTrue(passenger instanceof Bookable);
        assertFalse(freight instanceof Bookable);
    }
}
