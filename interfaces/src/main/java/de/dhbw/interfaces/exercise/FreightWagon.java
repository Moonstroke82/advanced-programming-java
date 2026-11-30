package de.dhbw.interfaces.exercise;

/**
 * Exercise 3c for session 3 - write your code here.
 * A freight wagon is a DefaultWagon with a maximum load in tons. It is not bookable.
 */
public class FreightWagon extends DefaultWagon {

    public FreightWagon(int position, int maxLoadTons) {
        super(position);
        throw new UnsupportedOperationException("Exercise 3c: not implemented yet");
    }

    /** "60 t" */
    @Override
    public String loadDescription() {
        throw new UnsupportedOperationException("Exercise 3c: not implemented yet");
    }
}
