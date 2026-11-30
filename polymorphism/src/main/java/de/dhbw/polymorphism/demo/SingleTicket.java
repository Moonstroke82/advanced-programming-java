package de.dhbw.polymorphism.demo;

public class SingleTicket extends Ticket {

    public SingleTicket(int distanceKm) {
        super(distanceKm);
    }

    @Override
    public int priceCents() {
        return getDistanceKm() * 20;
    }
}
