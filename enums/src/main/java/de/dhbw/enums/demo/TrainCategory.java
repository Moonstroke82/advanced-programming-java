package de.dhbw.enums.demo;

/**
 * Demo for session 5: an enum is a class with a fixed set of instances.
 * Each constant can carry data (fields set by the constructor) and the enum can have methods.
 */
public enum TrainCategory {

    ICE("Intercity-Express", 300, true),
    IC("Intercity", 200, true),
    RE("Regional-Express", 160, false),
    RB("Regionalbahn", 140, false),
    S("S-Bahn", 140, false);

    private final String label;
    private final int maxSpeedKmh;
    private final boolean longDistance;

    TrainCategory(String label, int maxSpeedKmh, boolean longDistance) {   // always private
        this.label = label;
        this.maxSpeedKmh = maxSpeedKmh;
        this.longDistance = longDistance;
    }

    public String getLabel() {
        return label;
    }

    public int getMaxSpeedKmh() {
        return maxSpeedKmh;
    }

    public boolean isLongDistance() {
        return longDistance;
    }

    /** Reservation is recommended for long-distance trains. */
    public String reservationHint() {
        return switch (this) {
            case ICE, IC -> "Seat reservation recommended";
            case RE, RB, S -> "No reservation possible";
        };                                     // no default needed: every constant is covered
    }
}
