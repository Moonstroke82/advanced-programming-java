package de.dhbw.objectcontract.exercise;

/**
 * Exercise 1 for session 8 - write your code here.
 * A seat is identified by wagon and seat number. Two SeatIds are equal if both numbers are equal.
 * Implement equals, hashCode and toString ("W7-63") - by hand, without generating them.
 */
public final class SeatId {

    private final int wagon;
    private final int seat;

    public SeatId(int wagon, int seat) {
        this.wagon = wagon;
        this.seat = seat;
    }

    public int getWagon() {
        return wagon;
    }

    public int getSeat() {
        return seat;
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("Exercise 1a: not implemented yet");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("Exercise 1b: not implemented yet");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("Exercise 1c: not implemented yet");
    }
}
