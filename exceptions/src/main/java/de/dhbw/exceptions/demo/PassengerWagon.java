package de.dhbw.exceptions.demo;

/**
 * Demo for session 7: throwing exceptions.
 */
public class PassengerWagon {

    private final int seats;
    private int passengers;

    public PassengerWagon(int seats) {
        if (seats <= 0) {
            // programming error: UNCHECKED exception from the class library
            throw new IllegalArgumentException("seats must be positive, was " + seats);
        }
        this.seats = seats;
    }

    /** Business rule: the wagon may not be overfull - a CHECKED exception the caller must handle. */
    public void board(int count) throws CapacityExceededException {
        if (count <= 0) {
            throw new IllegalArgumentException("count must be positive, was " + count);
        }
        int free = seats - passengers;
        if (count > free) {
            throw new CapacityExceededException("Only " + free + " seats free", count - free);
        }
        passengers += count;
    }

    public int getPassengers() {
        return passengers;
    }
}
