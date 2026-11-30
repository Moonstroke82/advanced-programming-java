package de.dhbw.polymorphism.demo;

/**
 * Demo for session 9: polymorphism. Every ticket type computes its price differently;
 * code that uses tickets only knows the abstract type.
 */
public abstract class Ticket {

    private final int distanceKm;

    protected Ticket(int distanceKm) {
        this.distanceKm = distanceKm;
    }

    public int getDistanceKm() {
        return distanceKm;
    }

    /** Each subclass decides - dynamic binding picks the right version at runtime. */
    public abstract int priceCents();

    /** Template method: the same steps for all tickets, the varying step is priceCents(). */
    public String receipt() {
        return getClass().getSimpleName() + ", " + distanceKm + " km: " + priceCents() + " cents";
    }
}
