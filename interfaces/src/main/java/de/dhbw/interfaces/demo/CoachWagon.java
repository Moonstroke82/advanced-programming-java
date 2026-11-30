package de.dhbw.interfaces.demo;

/** Demo for session 3: a second concrete subclass with its own weight rule. */
public class CoachWagon extends RollingStock {

    private final int passengers;

    public CoachWagon(String number, int passengers) {
        super(number);
        this.passengers = passengers;
    }

    @Override
    public double weightTons() {
        return 45.0 + passengers * 0.075;    // empty weight + about 75 kg per passenger
    }
}
