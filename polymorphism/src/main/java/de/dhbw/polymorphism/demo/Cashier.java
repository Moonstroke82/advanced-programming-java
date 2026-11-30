package de.dhbw.polymorphism.demo;

import java.util.List;

/**
 * Demo for session 9: the cashier works with ANY ticket type, also future ones,
 * without a single instanceof or switch on the type.
 */
public class Cashier {

    public int total(List<Ticket> tickets) {
        int sum = 0;
        for (Ticket t : tickets) {
            sum += t.priceCents();            // which priceCents() runs depends on the object
        }
        return sum;
    }

    /** The same WITHOUT polymorphism - every new ticket type needs a change here. Do not do this. */
    public int totalWithInstanceof(List<Ticket> tickets) {
        int sum = 0;
        for (Ticket t : tickets) {
            if (t instanceof ChildTicket) {
                sum += t.getDistanceKm() * 10;
            } else if (t instanceof SingleTicket) {
                sum += t.getDistanceKm() * 20;
            } else if (t instanceof DayTicket) {
                sum += 2490;
            }
        }
        return sum;
    }
}
