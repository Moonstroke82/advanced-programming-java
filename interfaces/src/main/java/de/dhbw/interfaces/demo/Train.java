package de.dhbw.interfaces.demo;

/** Demo for session 3: a class realises (implements) the interface. */
public class Train implements Vehicle {

    private final String number;
    private final int maxSpeedKmh;

    public Train(String number, int maxSpeedKmh) {
        this.number = number;
        this.maxSpeedKmh = maxSpeedKmh;
    }

    @Override
    public String id() {
        return number;
    }

    @Override
    public int maxSpeedKmh() {
        return maxSpeedKmh;
    }
}
