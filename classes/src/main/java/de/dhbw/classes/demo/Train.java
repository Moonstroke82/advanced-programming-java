package de.dhbw.classes.demo;

/**
 * Demo for session 2: a class with fields, constructors and methods.
 * A class is the blueprint; every "new Train(...)" creates one object (instance).
 */
public class Train {

    // fields (attributes): every Train object has its own values
    private String number;
    private int maxSpeedKmh;

    // constructor with all values
    public Train(String number, int maxSpeedKmh) {
        this.number = number;            // this.number = the field, number = the parameter
        this.maxSpeedKmh = maxSpeedKmh;
    }

    // second constructor: reuses the first one with this(...)
    public Train(String number) {
        this(number, 160);
    }

    // methods (behaviour)
    public String getNumber() {
        return number;
    }

    public int getMaxSpeedKmh() {
        return maxSpeedKmh;
    }

    public String describe() {
        return "Train " + number + " (max. " + maxSpeedKmh + " km/h)";
    }
}
