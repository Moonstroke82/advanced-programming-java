package de.dhbw.tdd.exercise;

/**
 * Exercise for session 2 (test-driven development) - write your code here.
 * Work test by test: run the tests, make ONE more test green with the simplest code, then refactor.
 */
public class DelayClassifier {

    /**
     * Classifies a delay in minutes for the passenger information:
     * <ul>
     *   <li>negative: "early"</li>
     *   <li>0 to 5 minutes: "on time" (railways count up to 5 minutes as punctual)</li>
     *   <li>6 to 15 minutes: "slightly late"</li>
     *   <li>more than 15 minutes: "late"</li>
     * </ul>
     */
    public String classify(int delayMinutes) {
        throw new UnsupportedOperationException("Exercise 1: not implemented yet");
    }

    /**
     * Share of punctual trains (delay of at most 5 minutes; early trains count as punctual)
     * in percent, rounded down.
     * Example: delays {0, 3, 12, 7} -> 2 of 4 punctual -> 50. An empty array gives 100.
     */
    public int punctualityPercent(int[] delays) {
        throw new UnsupportedOperationException("Exercise 2: not implemented yet");
    }
}
