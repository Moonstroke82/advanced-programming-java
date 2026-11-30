package de.dhbw.associations.exercise;

/**
 * Exercise 1 for session 5 (overloading) - write your code here.
 * Base fare: 20 cents per km. All prices in cents.
 */
public class FareCalculator {

    /** Exercise 1a: second class, one passenger: km * 20. */
    public int price(int km) {
        throw new UnsupportedOperationException("Exercise 1a: not implemented yet");
    }

    /** Exercise 1b: first class costs 50 % more (rounded down). Reuse price(int). */
    public int price(int km, boolean firstClass) {
        throw new UnsupportedOperationException("Exercise 1b: not implemented yet");
    }

    /** Exercise 1c: a group pays per passenger, but from 5 passengers on, 10 % off the total (rounded down). */
    public int price(int km, int passengers) {
        throw new UnsupportedOperationException("Exercise 1c: not implemented yet");
    }
}
