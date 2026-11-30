package de.dhbw.associations.demo;

/**
 * Demo for session 5: an association class for an n:m relationship.
 * A passenger can book many journeys, a journey has many passengers;
 * the booking itself carries data (the seat).
 */
public class Booking {

    private final String passenger;
    private final Journey journey;
    private final String seat;

    public Booking(String passenger, Journey journey, String seat) {
        this.passenger = passenger;
        this.journey = journey;
        this.seat = seat;
    }

    public String getPassenger() {
        return passenger;
    }

    public Journey getJourney() {
        return journey;
    }

    public String getSeat() {
        return seat;
    }
}
