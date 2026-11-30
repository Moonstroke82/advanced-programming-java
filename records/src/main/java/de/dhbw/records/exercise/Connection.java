package de.dhbw.records.exercise;

/**
 * Exercise 3 for session 8 - write your code here.
 * A direct connection between two stations with a travel time in minutes.
 * It is a record: the components are given.
 */
public record Connection(String from, String to, int minutes) {

    /** Exercise 3a (compact constructor): minutes must be positive and from must differ from to. */
    public Connection {
        // add the checks here - throw IllegalArgumentException
    }

    /** Exercise 3b: the same connection in the opposite direction. */
    public Connection reversed() {
        throw new UnsupportedOperationException("Exercise 3b: not implemented yet");
    }

    /** Exercise 3c: a NEW connection with additional minutes - records cannot be changed. */
    public Connection withDelay(int extraMinutes) {
        throw new UnsupportedOperationException("Exercise 3c: not implemented yet");
    }
}
