package de.dhbw.associations.exercise;

import java.util.List;

/**
 * Exercise 3 for session 5 (bidirectional 1:n association) - write your code here.
 * A depot has many locomotives; a locomotive knows its depot. Both sides must always agree.
 */
public class Depot {

    public Depot(String name) {
        throw new UnsupportedOperationException("Exercise 3: not implemented yet");
    }

    public String getName() {
        throw new UnsupportedOperationException("Exercise 3: not implemented yet");
    }

    /**
     * Stations the locomotive at this depot: it is removed from its old depot (if any),
     * added here, and its depot is set to this one.
     */
    public void station(Locomotive locomotive) {
        throw new UnsupportedOperationException("Exercise 3: not implemented yet");
    }

    /** Removes the locomotive from this depot; afterwards it has no depot (null). */
    public void release(Locomotive locomotive) {
        throw new UnsupportedOperationException("Exercise 3: not implemented yet");
    }

    /** Read-only list of the locomotives at this depot. */
    public List<Locomotive> locomotives() {
        throw new UnsupportedOperationException("Exercise 3: not implemented yet");
    }
}
