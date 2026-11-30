package de.dhbw.associations.exercise;

/**
 * Exercise 2 for session 5 (overriding) - write your code here.
 * Text: "Attention please: RE 4 is cancelled today. Please use S 1." - reuse the text of the superclass.
 */
public class CancellationAnnouncement extends Announcement {

    public CancellationAnnouncement(String trainNumber, String alternative) {
        super(trainNumber);
        throw new UnsupportedOperationException("Exercise 2: not implemented yet");
    }

    @Override
    public String text() {
        throw new UnsupportedOperationException("Exercise 2: not implemented yet");
    }
}
