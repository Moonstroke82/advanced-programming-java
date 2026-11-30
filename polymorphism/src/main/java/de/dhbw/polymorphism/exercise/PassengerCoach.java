package de.dhbw.polymorphism.exercise;

/**
 * Exercise 1b for session 9 - write your code here.
 * Maintenance interval: 60,000 km; coaches with a dining area (constructor flag) need it after 40,000 km.
 */
public class PassengerCoach extends RollingStock {

    public PassengerCoach(String number, int kmSinceMaintenance, boolean diningArea) {
        super(number, kmSinceMaintenance);
        throw new UnsupportedOperationException("Exercise 1b: not implemented yet");
    }

    @Override
    public int maintenanceIntervalKm() {
        throw new UnsupportedOperationException("Exercise 1b: not implemented yet");
    }
}
