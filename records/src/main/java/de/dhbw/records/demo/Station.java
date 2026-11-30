package de.dhbw.records.demo;

/**
 * Demo for session 8: a record - an immutable data carrier in one line.
 * The compiler generates: private final fields, a constructor, accessors name() and platforms(),
 * equals, hashCode and toString.
 */
public record Station(String name, int platforms) {

    /** Compact constructor: validation without repeating the assignments. */
    public Station {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name must not be blank");
        }
        if (platforms < 1) {
            throw new IllegalArgumentException("a station has at least one platform");
        }
    }

    /** Records can have methods ... */
    public boolean isHub() {
        return platforms >= 10;
    }

    /** ... and static factory methods. */
    public static Station halt(String name) {
        return new Station(name, 1);
    }
}
