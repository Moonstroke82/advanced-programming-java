package de.dhbw.exceptions.demo;

/**
 * Demo for session 7: an own CHECKED exception for a business rule.
 * Checked (extends Exception): the caller must handle it or declare it with throws.
 */
public class CapacityExceededException extends Exception {

    private final int rejected;

    public CapacityExceededException(String message, int rejected) {
        super(message);
        this.rejected = rejected;
    }

    public int getRejected() {
        return rejected;
    }
}
