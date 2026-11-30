package de.dhbw.polymorphism.exercise;

/**
 * Exercise 1c for session 9 - write your code here.
 * Maintenance interval: 80,000 km.
 */
public class FreightWagon extends RollingStock {

    public FreightWagon(String number, int kmSinceMaintenance) {
        super(number, kmSinceMaintenance);
    }

    @Override
    public int maintenanceIntervalKm() {
        throw new UnsupportedOperationException("Exercise 1c: not implemented yet");
    }
}
