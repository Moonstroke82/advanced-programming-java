package de.dhbw.associations.demo;

/**
 * Demo for session 5: overriding - same signature, new behaviour in the subclass.
 * Which text() runs is decided at runtime by the object (dynamic polymorphism).
 */
public class DelayAnnouncement extends Announcement {

    private final int minutes;

    public DelayAnnouncement(String trainNumber, int minutes) {
        super(trainNumber);
        this.minutes = minutes;
    }

    @Override                                   // the compiler checks that a method is really overridden
    public String text() {
        return super.text() + " is delayed by about " + minutes + " minutes.";
    }
}
