package de.dhbw.collections.exercise;

import java.util.List;
import java.util.Set;

/**
 * Exercise 2 for session 4 - write your code here.
 * Station codes (e.g. "RM") and their names (e.g. "Mannheim Hbf"). Store them in a Map field.
 */
public class StationDirectory {

    /** Exercise 2a: registers or replaces a station. */
    public void register(String code, String name) {
        throw new UnsupportedOperationException("Exercise 2a: not implemented yet");
    }

    /** Exercise 2a: the name for a code, or "unknown station". */
    public String nameOf(String code) {
        throw new UnsupportedOperationException("Exercise 2a: not implemented yet");
    }

    /** Exercise 2b: all codes in alphabetical order. */
    public List<String> sortedCodes() {
        throw new UnsupportedOperationException("Exercise 2b: not implemented yet");
    }

    /** Exercise 2c: the different destinations of a list of departures (duplicates removed, order of first appearance). */
    public Set<String> distinctDestinations(List<String> departures) {
        throw new UnsupportedOperationException("Exercise 2c: not implemented yet");
    }

    /** Exercise 2d: how many departures go to each destination, e.g. {Basel=2, Mainz=1}. */
    public java.util.Map<String, Integer> countByDestination(List<String> departures) {
        throw new UnsupportedOperationException("Exercise 2d: not implemented yet");
    }
}
