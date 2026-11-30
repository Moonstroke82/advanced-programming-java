package de.dhbw.objectcontract.exercise;

/**
 * Exercise 2 for session 8 - write your code here.
 * A booking is an ENTITY: it is identified by its booking number only. Two Booking objects with the
 * same number are the same booking, even if the passenger name was corrected in one of them.
 */
public class Booking {

    private final String number;
    private String passenger;

    public Booking(String number, String passenger) {
        this.number = number;
        this.passenger = passenger;
    }

    public String getNumber() {
        return number;
    }

    public String getPassenger() {
        return passenger;
    }

    public void setPassenger(String passenger) {
        this.passenger = passenger;
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("Exercise 2: not implemented yet");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("Exercise 2: not implemented yet");
    }
}
