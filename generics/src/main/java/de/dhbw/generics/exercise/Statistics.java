package de.dhbw.generics.exercise;

import java.util.List;

/**
 * Exercises 2 and 3 for session 6 - write your code here.
 * Read the signatures first: what do <T extends Number> and <T extends Comparable<T>> allow?
 */
public final class Statistics {

    private Statistics() {
    }

    /**
     * Exercise 2: the average of numbers of any Number type (Integer, Double, Long, ...).
     * 0.0 for an empty list.
     */
    public static <T extends Number> double average(List<T> values) {
        throw new UnsupportedOperationException("Exercise 2: not implemented yet");
    }

    /**
     * Exercise 3: the largest element of a list of comparable things (Strings, Integers, ...),
     * or null for an empty list. Use compareTo: a.compareTo(b) > 0 means a is larger.
     */
    public static <T extends Comparable<T>> T max(List<T> items) {
        throw new UnsupportedOperationException("Exercise 3: not implemented yet");
    }
}
