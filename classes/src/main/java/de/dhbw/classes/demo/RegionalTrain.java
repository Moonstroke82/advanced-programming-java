package de.dhbw.classes.demo;

/**
 * Demo for session 2: inheritance. A RegionalTrain IS A Train (specialisation).
 * It inherits number, maxSpeedKmh and all public methods, and adds a tariff zone.
 */
public class RegionalTrain extends Train {

    private final String tariffZone;

    public RegionalTrain(String number, String tariffZone) {
        super(number, 160);              // must be the first statement: initialises the Train part
        this.tariffZone = tariffZone;
    }

    public String getTariffZone() {
        return tariffZone;
    }
}
