package de.dhbw.interfaces.exercise;

/**
 * Exercise 3a for session 3 - write your code here.
 * Abstract base class for all wagons: it stores the position (the part all wagons share)
 * and leaves loadDescription() to the subclasses.
 */
public abstract class DefaultWagon implements Wagon {

    protected DefaultWagon(int position) {
        throw new UnsupportedOperationException("Exercise 3a: not implemented yet");
    }

    @Override
    public int getPosition() {
        throw new UnsupportedOperationException("Exercise 3a: not implemented yet");
    }

    @Override
    public void setPosition(int position) {
        throw new UnsupportedOperationException("Exercise 3a: not implemented yet");
    }
}
