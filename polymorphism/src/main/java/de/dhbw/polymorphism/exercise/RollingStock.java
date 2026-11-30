package de.dhbw.polymorphism.exercise;

/**
 * Given for exercise 1 of session 9 - do not change.
 * Every vehicle needs maintenance after a number of kilometres that depends on its type.
 */
public abstract class RollingStock {

    private final String number;
    private final int kmSinceMaintenance;

    protected RollingStock(String number, int kmSinceMaintenance) {
        this.number = number;
        this.kmSinceMaintenance = kmSinceMaintenance;
    }

    public String getNumber() {
        return number;
    }

    public int getKmSinceMaintenance() {
        return kmSinceMaintenance;
    }

    /** The maintenance interval in km - each type decides. */
    public abstract int maintenanceIntervalKm();

    /** Template method: due when the interval is reached. */
    public boolean isDueForMaintenance() {
        return kmSinceMaintenance >= maintenanceIntervalKm();
    }
}
