package de.dhbw.polymorphism.demo;

public class ChildTicket extends SingleTicket {

    public ChildTicket(int distanceKm) {
        super(distanceKm);
    }

    @Override
    public int priceCents() {
        return super.priceCents() / 2;       // reuses and changes the superclass behaviour
    }
}
