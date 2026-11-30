package de.dhbw.exampractice;

/** Given - do not change. */
public class SeatAlreadyReservedException extends Exception {

    private final Seat seat;

    public SeatAlreadyReservedException(Seat seat) {
        super("Seat " + seat.number() + " in wagon " + seat.wagon() + " is already reserved");
        this.seat = seat;
    }

    public Seat getSeat() {
        return seat;
    }
}
