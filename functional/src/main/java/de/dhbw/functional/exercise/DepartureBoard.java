package de.dhbw.functional.exercise;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;

/**
 * Exercises 4 to 9 for session 6 - write your code here.
 * Use streams and lambdas - no for loops in this class.
 */
public class DepartureBoard {

    private final List<Departure> departures;

    public DepartureBoard(List<Departure> departures) {
        this.departures = departures;
    }

    /** Exercise 4: a predicate (lambda) that is true for departures with a delay of more than the given minutes. */
    public static Predicate<Departure> delayedMoreThan(int minutes) {
        throw new UnsupportedOperationException("Exercise 4: not implemented yet");
    }

    /** Exercise 5: the train numbers of all departures delayed by more than 5 minutes, in board order. */
    public List<String> delayedTrains() {
        throw new UnsupportedOperationException("Exercise 5: not implemented yet");
    }

    /** Exercise 6: all destinations, without duplicates, in alphabetical order. */
    public List<String> destinations() {
        throw new UnsupportedOperationException("Exercise 6: not implemented yet");
    }

    /** Exercise 7: the departures sorted by actual time (planned minute + delay); earliest first. */
    public List<Departure> byActualTime() {
        throw new UnsupportedOperationException("Exercise 7: not implemented yet");
    }

    /** Exercise 8: the first departure (in board order) to a destination, if there is one. */
    public Optional<Departure> firstTo(String destination) {
        throw new UnsupportedOperationException("Exercise 8: not implemented yet");
    }

    /** Exercise 9: the number of departures per destination. */
    public Map<String, Long> countByDestination() {
        throw new UnsupportedOperationException("Exercise 9: not implemented yet");
    }
}
