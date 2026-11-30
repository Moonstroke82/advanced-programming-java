package de.dhbw.associations.exercise;

/** Given for exercise 2 of session 5 - do not change. */
public class Announcement {

    protected final String trainNumber;

    public Announcement(String trainNumber) {
        this.trainNumber = trainNumber;
    }

    public String text() {
        return "Attention please: " + trainNumber;
    }
}
