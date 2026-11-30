package de.dhbw.interfaces.exercise;

/**
 * Given for exercise 3 of session 3 - do not change.
 * Something with seats that passengers can book.
 */
public interface Bookable {

    /** Books the given number of seats if enough are free; returns whether it worked. */
    boolean book(int seats);

    int freeSeats();
}
