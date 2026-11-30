package de.dhbw.statics.exercise;

/**
 * Exercise 6 for session 7 - write your code here.
 * Tickets are only created through two static factory methods; each gets a new ID from TicketIds.
 * Add fields for id, route and price, and implement the private constructor and the getters.
 */
public class Ticket {

    /** The price of a day ticket, independent of the route. */
    public static final int DAY_TICKET_CENTS = 2490;

    private Ticket(String route, int priceCents) {
        throw new UnsupportedOperationException("Exercise 6: not implemented yet");
    }

    /** Exercise 6a: a single ticket with the given price. */
    public static Ticket single(String route, int priceCents) {
        throw new UnsupportedOperationException("Exercise 6a: not implemented yet");
    }

    /** Exercise 6b: a day ticket always costs DAY_TICKET_CENTS. */
    public static Ticket day(String route) {
        throw new UnsupportedOperationException("Exercise 6b: not implemented yet");
    }

    public String getId() {
        throw new UnsupportedOperationException("Exercise 6: not implemented yet");
    }

    public String getRoute() {
        throw new UnsupportedOperationException("Exercise 6: not implemented yet");
    }

    public int getPriceCents() {
        throw new UnsupportedOperationException("Exercise 6: not implemented yet");
    }
}
