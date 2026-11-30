package de.dhbw.polymorphism.demo;

public class DayTicket extends Ticket {

    public DayTicket() {
        super(0);
    }

    @Override
    public int priceCents() {
        return 2490;
    }
}
