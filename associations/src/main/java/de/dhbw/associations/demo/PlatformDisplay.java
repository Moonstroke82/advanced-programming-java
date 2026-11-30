package de.dhbw.associations.demo;

/**
 * Demo for session 5: overloading - same method name, different parameter lists.
 * The compiler chooses the method from the arguments (static polymorphism).
 */
public class PlatformDisplay {

    public String show(String trainNumber) {
        return trainNumber;
    }

    public String show(String trainNumber, int delayMinutes) {
        return trainNumber + " +" + delayMinutes;
    }

    public String show(Journey journey) {
        return show(journey.getTrainNumber()) + " to " + journey.getDestination().getName();
    }
}
