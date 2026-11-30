package de.dhbw.exampractice;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Mock exam task for session 9. All tests are red at the start. Do not change the tests.
 */
class ReservationSystemTest {

    private final Seat f1 = new Seat(1, 11, SeatClass.FIRST);
    private final Seat f2 = new Seat(1, 12, SeatClass.FIRST);
    private final Seat s1 = new Seat(3, 61, SeatClass.SECOND);
    private final Seat s2 = new Seat(2, 45, SeatClass.SECOND);
    private final Seat s3 = new Seat(2, 44, SeatClass.SECOND);
    private List<Seat> seats;
    private ReservationSystem system;

    @BeforeEach
    void setUp() {
        seats = new ArrayList<>(List.of(f1, f2, s1, s2, s3));
        system = new ReservationSystem(seats);
    }

    @Test
    @DisplayName("Task 1: the system keeps its own copy of the seats")
    void copy() {
        seats.clear();
        assertEquals(3, system.freeSeats(SeatClass.SECOND).size());
    }

    @Test
    @DisplayName("Task 2/3: reserve and look up")
    void reserve() throws SeatAlreadyReservedException {
        system.reserve(s1, "Aylin");
        assertEquals(Optional.of("Aylin"), system.passengerOf(s1));
        assertEquals(Optional.of("Aylin"), system.passengerOf(new Seat(3, 61, SeatClass.SECOND)));  // equal record
        assertTrue(system.passengerOf(s2).isEmpty());
    }

    @Test
    @DisplayName("Task 2: double reservation and unknown seat")
    void errors() throws SeatAlreadyReservedException {
        system.reserve(s1, "Aylin");
        SeatAlreadyReservedException e = assertThrows(SeatAlreadyReservedException.class,
                () -> system.reserve(s1, "Ben"));
        assertEquals("Seat 61 in wagon 3 is already reserved", e.getMessage());
        assertEquals(Optional.of("Aylin"), system.passengerOf(s1));
        assertThrows(IllegalArgumentException.class, () -> system.reserve(new Seat(9, 1, SeatClass.SECOND), "Ben"));
    }

    @Test
    @DisplayName("Task 4: cancel")
    void cancel() throws SeatAlreadyReservedException {
        system.reserve(f1, "Clara");
        assertTrue(system.cancel(f1));
        assertFalse(system.cancel(f1));
        assertTrue(system.passengerOf(f1).isEmpty());
        system.reserve(f1, "Ben");                   // free again
    }

    @Test
    @DisplayName("Task 5: free seats of a class, sorted")
    void freeSeats() throws SeatAlreadyReservedException {
        system.reserve(s2, "Aylin");
        assertEquals(List.of(s3, s1), system.freeSeats(SeatClass.SECOND));
        assertEquals(List.of(f1, f2), system.freeSeats(SeatClass.FIRST));
    }

    @Test
    @DisplayName("Task 6: occupancy")
    void occupancy() throws SeatAlreadyReservedException {
        assertEquals(0.0, system.occupancyPercent(), 0.001);
        system.reserve(f1, "Aylin");
        system.reserve(s1, "Ben");
        assertEquals(40.0, system.occupancyPercent(), 0.001);
        assertEquals(0.0, new ReservationSystem(List.of()).occupancyPercent(), 0.001);
    }
}
