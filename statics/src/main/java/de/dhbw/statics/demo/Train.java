package de.dhbw.statics.demo;

/**
 * Demo for session 7: static vs instance members.
 * Static members belong to the CLASS (one copy), instance members to each OBJECT.
 */
public class Train {

    public static final int MAX_WAGONS = 16;        // constant: static final, UPPER_CASE
    private static int created;                     // one counter shared by all trains

    private final String number;                    // instance field: each train has its own

    private Train(String number) {                  // private: use the factory methods
        this.number = number;
        created++;
    }

    /** Static factory method with a meaningful name. */
    public static Train regional(int line) {
        return new Train("RE " + line);
    }

    public static Train longDistance(int line) {
        return new Train("ICE " + line);
    }

    public static int getCreated() {
        return created;
        // return number;                           // compiler error: no object, so no instance field
    }

    public String getNumber() {
        return number;
    }
}
