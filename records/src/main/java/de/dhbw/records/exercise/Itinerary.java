package de.dhbw.records.exercise;

import java.util.List;

/**
 * Exercise 4 for session 8 - write your code here.
 * A journey plan made of connections. A record is only as immutable as its components:
 * make a defensive copy of the list in the compact constructor (List.copyOf).
 */
public record Itinerary(List<Connection> legs) {

    /** Exercise 4a: defensive copy; at least one leg; each leg must start where the previous one ended. */
    public Itinerary {
        // add the copy and the checks here - throw IllegalArgumentException
    }

    /** Exercise 4b: the total travel time. */
    public int totalMinutes() {
        throw new UnsupportedOperationException("Exercise 4b: not implemented yet");
    }

    /** Exercise 4c: "Mannheim Hbf -> Heidelberg Hbf -> Stuttgart Hbf" */
    public String route() {
        throw new UnsupportedOperationException("Exercise 4c: not implemented yet");
    }
}
