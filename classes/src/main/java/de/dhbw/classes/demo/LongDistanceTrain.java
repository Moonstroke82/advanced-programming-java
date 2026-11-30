package de.dhbw.classes.demo;

/**
 * Demo for session 2: a second subclass of Train.
 */
public class LongDistanceTrain extends Train {

    private final boolean diningCar;

    public LongDistanceTrain(String number, int maxSpeedKmh, boolean diningCar) {
        super(number, maxSpeedKmh);
        this.diningCar = diningCar;
    }

    public boolean hasDiningCar() {
        return diningCar;
    }

    @Override                            // replaces the inherited method (more in session 5)
    public String describe() {
        return super.describe() + (diningCar ? ", with dining car" : "");
    }
}
