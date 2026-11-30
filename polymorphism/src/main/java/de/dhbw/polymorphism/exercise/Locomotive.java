package de.dhbw.polymorphism.exercise;

/**
 * Exercise 1a for session 9 - write your code here.
 * Maintenance interval: 30,000 km.
 */
public class Locomotive extends RollingStock {

    public Locomotive(String number, int kmSinceMaintenance) {
        super(number, kmSinceMaintenance);
    }

    @Override
    public int maintenanceIntervalKm() {
        throw new UnsupportedOperationException("Exercise 1a: not implemented yet");
    }
}
