package de.dhbw.exceptions.exercise;

/**
 * Exercise 1 for session 7 - write your code here.
 * A checked exception: the passenger has not inserted enough money.
 * The message must be "Please insert 250 more cents" (with the missing amount).
 */
public class InsufficientPaymentException extends Exception {

    public InsufficientPaymentException(int missingCents) {
        super("TODO: exercise 1");    // replace: pass the correct message to the superclass
    }

    public int getMissingCents() {
        throw new UnsupportedOperationException("Exercise 1: not implemented yet");
    }
}
