package de.dhbw.tdd.demo;

/**
 * Demo for session 2: test-driven development in three steps (red - green - refactor).
 * Requirement: "A train moves through a fixed order of states:
 * scheduled -> departed -> running -> arrived. Each state knows its next state."
 * This is the result after the refactor step; the steps are shown in TddDemoTest.
 */
public class TrainStatus {

    private static final String[] ORDER = {"scheduled", "departed", "running", "arrived"};

    /** Returns the state after the given one, "arrived" stays "arrived", unknown states give "unknown". */
    public String next(String state) {
        for (int i = 0; i < ORDER.length; i++) {
            if (ORDER[i].equals(state)) {
                return ORDER[Math.min(i + 1, ORDER.length - 1)];
            }
        }
        return "unknown";
    }
}
