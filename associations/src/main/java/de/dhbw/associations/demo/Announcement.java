package de.dhbw.associations.demo;

/** Demo for session 5: a superclass whose method is overridden. */
public class Announcement {

    protected final String trainNumber;

    public Announcement(String trainNumber) {
        this.trainNumber = trainNumber;
    }

    public String text() {
        return "Attention please: " + trainNumber;
    }
}
