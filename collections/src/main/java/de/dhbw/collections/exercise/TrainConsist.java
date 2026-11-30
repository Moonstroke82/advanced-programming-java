package de.dhbw.collections.exercise;

import java.util.List;

/**
 * Exercise 1 for session 4 - write your code here.
 * The consist (composition) of a train: the wagon IDs in order, from front to back.
 * Store them in a List field.
 */
public class TrainConsist {

    /** Exercise 1a: adds a wagon at the end. */
    public void couple(String wagonId) {
        throw new UnsupportedOperationException("Exercise 1a: not implemented yet");
    }

    /** Exercise 1a: adds a wagon at the front. */
    public void coupleAtFront(String wagonId) {
        throw new UnsupportedOperationException("Exercise 1a: not implemented yet");
    }

    /** Exercise 1b: removes the wagon; returns false if it was not in the train. */
    public boolean uncouple(String wagonId) {
        throw new UnsupportedOperationException("Exercise 1b: not implemented yet");
    }

    /** Exercise 1b */
    public int size() {
        throw new UnsupportedOperationException("Exercise 1b: not implemented yet");
    }

    /** Exercise 1c: position counted from 1 at the front, or -1 if the wagon is not in the train. */
    public int positionOf(String wagonId) {
        throw new UnsupportedOperationException("Exercise 1c: not implemented yet");
    }

    /** Exercise 1d: the wagons in order - callers must not be able to change the train through this list. */
    public List<String> wagons() {
        throw new UnsupportedOperationException("Exercise 1d: not implemented yet");
    }
}
