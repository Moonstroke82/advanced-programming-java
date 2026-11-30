package de.dhbw.interfaces.demo;

/** Demo for session 3: a completely different class realises the same interface. */
public class ReplacementBus implements Vehicle {

    private final String licencePlate;

    public ReplacementBus(String licencePlate) {
        this.licencePlate = licencePlate;
    }

    @Override
    public String id() {
        return "Bus " + licencePlate;
    }

    @Override
    public int maxSpeedKmh() {
        return 100;
    }

    @Override
    public String describe() {               // replaces the default method
        return id() + " (rail replacement service)";
    }
}
