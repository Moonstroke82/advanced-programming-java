package de.dhbw.exampractice;

import java.util.List;
import java.util.Optional;

/**
 * Mock exam task for session 9 - coding part at the computer (about 30 minutes).
 *
 * Scenario: the seat reservation system of one journey (see the modelling task of session 7).
 * The system knows all seats of the train. Passengers reserve single seats; reservations can be cancelled.
 *
 * Choose suitable fields (collections!) yourself. Make the tests in ReservationSystemTest green,
 * one after the other. Afterwards, be ready to explain your design decisions in two minutes.
 */
public class ReservationSystem {

    /** Task 1: stores all seats of the journey. The system must not be affected by later changes to the list. */
    public ReservationSystem(List<Seat> seats) {
        throw new UnsupportedOperationException("Task 1: not implemented yet");
    }

    /**
     * Task 2: reserves a seat for a passenger.
     * Unknown seat: IllegalArgumentException. Seat already reserved: SeatAlreadyReservedException.
     */
    public void reserve(Seat seat, String passenger) throws SeatAlreadyReservedException {
        throw new UnsupportedOperationException("Task 2: not implemented yet");
    }

    /** Task 3: the passenger of a seat, if it is reserved. */
    public Optional<String> passengerOf(Seat seat) {
        throw new UnsupportedOperationException("Task 3: not implemented yet");
    }

    /** Task 4: cancels a reservation; returns false if the seat was not reserved. */
    public boolean cancel(Seat seat) {
        throw new UnsupportedOperationException("Task 4: not implemented yet");
    }

    /** Task 5: the free seats of a class, sorted by wagon, then seat number. */
    public List<Seat> freeSeats(SeatClass seatClass) {
        throw new UnsupportedOperationException("Task 5: not implemented yet");
    }

    /** Task 6: the share of reserved seats in percent (0 to 100); 0 if the train has no seats. */
    public double occupancyPercent() {
        throw new UnsupportedOperationException("Task 6: not implemented yet");
    }
}
