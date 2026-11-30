package de.dhbw.enums.exercise;

/**
 * Exercise 4 for session 5 - write your code here.
 * The states of a train in operation, in this order. (Compare TrainStatus from session 2,
 * which used Strings - what does the enum improve?)
 */
public enum TrainState {
    SCHEDULED, DEPARTED, RUNNING, ARRIVED, CANCELLED;

    /**
     * Exercise 4a: the next state (use a switch expression):
     * SCHEDULED -> DEPARTED -> RUNNING -> ARRIVED; ARRIVED and CANCELLED stay as they are.
     */
    public TrainState next() {
        throw new UnsupportedOperationException("Exercise 4a: not implemented yet");
    }

    /** Exercise 4b: true for DEPARTED and RUNNING. */
    public boolean isMoving() {
        throw new UnsupportedOperationException("Exercise 4b: not implemented yet");
    }
}
