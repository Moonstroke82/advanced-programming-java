package de.dhbw.functional.exercise;

/** Given for the exercises of session 6 - do not change. One departure on the departure board. */
public class Departure {

    private final String train;
    private final String destination;
    private final int minuteOfDay;     // planned time, e.g. 9:55 = 595
    private final int delay;

    public Departure(String train, String destination, int minuteOfDay, int delay) {
        this.train = train;
        this.destination = destination;
        this.minuteOfDay = minuteOfDay;
        this.delay = delay;
    }

    public String getTrain() { return train; }

    public String getDestination() { return destination; }

    public int getMinuteOfDay() { return minuteOfDay; }

    public int getDelay() { return delay; }

    public boolean isLongDistance() {
        return train.startsWith("ICE") || train.startsWith("IC") || train.startsWith("EC");
    }

    @Override
    public String toString() {
        return train + " to " + destination;
    }
}
