package de.dhbw.polymorphism.exercise;

import java.util.List;

/**
 * Exercise 2 for session 9 - write your code here.
 * Use polymorphism: no instanceof, no getClass(), no switch on the type.
 */
public class Fleet {

    private final List<RollingStock> vehicles;

    public Fleet(List<RollingStock> vehicles) {
        this.vehicles = vehicles;
    }

    /** Exercise 2a: the numbers of all vehicles that are due for maintenance, in fleet order. */
    public List<String> dueForMaintenance() {
        throw new UnsupportedOperationException("Exercise 2a: not implemented yet");
    }

    /** Exercise 2b: the smallest maintenance interval in the fleet (0 for an empty fleet). */
    public int shortestInterval() {
        throw new UnsupportedOperationException("Exercise 2b: not implemented yet");
    }
}
