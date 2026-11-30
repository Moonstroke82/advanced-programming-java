package de.dhbw.statics.exercise;

/**
 * Exercise 5 for session 7 - write your code here.
 * Generates unique ticket IDs "T-0001", "T-0002", ... for the whole application.
 * No objects of this class are needed: use static members and a private constructor.
 */
public final class TicketIds {

    private TicketIds() {
    }

    /** Exercise 5a: the next ID. Hint: String.format("T-%04d", n). */
    public static String next() {
        throw new UnsupportedOperationException("Exercise 5a: not implemented yet");
    }

    /** Exercise 5b: starts again at T-0001 (used by tests). */
    public static void reset() {
        throw new UnsupportedOperationException("Exercise 5b: not implemented yet");
    }
}
