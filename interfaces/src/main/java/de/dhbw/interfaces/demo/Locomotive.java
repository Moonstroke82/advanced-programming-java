package de.dhbw.interfaces.demo;

/** Demo for session 3: a concrete subclass of an abstract class. */
public class Locomotive extends RollingStock {

    public Locomotive(String number) {
        super(number);
    }

    @Override
    public double weightTons() {
        return 84.0;
    }
}
