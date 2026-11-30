package de.dhbw.interfaces.exercise;

/**
 * Exercise 3b for session 3 - write your code here.
 * A passenger wagon is a DefaultWagon AND Bookable.
 */
public class PassengerWagon extends DefaultWagon implements Bookable {

    public PassengerWagon(int position, int seats) {
        super(position);
        throw new UnsupportedOperationException("Exercise 3b: not implemented yet");
    }

    /** "64 seats" */
    @Override
    public String loadDescription() {
        throw new UnsupportedOperationException("Exercise 3b: not implemented yet");
    }

    @Override
    public boolean book(int seats) {
        throw new UnsupportedOperationException("Exercise 3b: not implemented yet");
    }

    @Override
    public int freeSeats() {
        throw new UnsupportedOperationException("Exercise 3b: not implemented yet");
    }
}
