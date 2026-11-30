package de.dhbw.classes.exercise;

/**
 * Exercise 3 for session 2 - write your code here.
 * A sleeper wagon IS A wagon with compartments of 4 beds each (beds count as seats),
 * and it may have a shower.
 */
public class SleeperWagon extends Wagon {

    /** Exercise 3a: seats = compartments * 4. Use super(...). */
    public SleeperWagon(int number, int compartments, boolean shower) {
        super(number, 0);   // replace this line: pass the correct number of seats
        throw new UnsupportedOperationException("Exercise 3a: not implemented yet");
    }

    /** Exercise 3b */
    public int getCompartments() {
        throw new UnsupportedOperationException("Exercise 3b: not implemented yet");
    }

    /** Exercise 3b */
    public boolean hasShower() {
        throw new UnsupportedOperationException("Exercise 3b: not implemented yet");
    }
}
