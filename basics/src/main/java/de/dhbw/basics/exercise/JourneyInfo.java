package de.dhbw.basics.exercise;

/**
 * Exercise for session 1 - write your code here.
 * The tests are in src/test/java/de/dhbw/basics/exercise/JourneyInfoExerciseTest.java.
 * Replace each "throw new UnsupportedOperationException(...)" with your code.
 */
public class JourneyInfo {

    /**
     * Text for the departure board, e.g. "RE 4 to Mannheim Hbf, platform 3".
     */
    public String describe(String trainNumber, String destination, int platform) {
        throw new UnsupportedOperationException("Exercise 1: not implemented yet");
    }

    /**
     * A journey is "long" if it takes more than 120 minutes.
     */
    public boolean isLongJourney(int minutes) {
        throw new UnsupportedOperationException("Exercise 2: not implemented yet");
    }

    /**
     * Arrival time in minutes after midnight, e.g. departure 595 (= 09:55) + 85 minutes = 680 (= 11:20).
     * After midnight the count starts again at 0: departure 1400 (= 23:20) + 70 minutes = 30 (= 00:30).
     */
    public int arrivalMinute(int departureMinute, int travelMinutes) {
        throw new UnsupportedOperationException("Exercise 3: not implemented yet");
    }
}
