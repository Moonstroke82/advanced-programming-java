// Package declaration: matches the folder de/dhbw/basics/demo
package de.dhbw.basics.demo;

/**
 * Demo for session 1: the structure of a Java class.
 * One public class per file; the file name is the class name (TravelTime.java).
 */
public class TravelTime {                                   // class name: UpperCamelCase

    /** Minutes per hour: a constant, so it is final and named in UPPER_CASE. */
    public static final int MINUTES_PER_HOUR = 60;

    /**
     * Converts a travel time given in hours and minutes into minutes.
     *
     * @param hours   full hours, e.g. 1 for "1 h 25 min"
     * @param minutes remaining minutes, e.g. 25
     * @return total minutes, e.g. 85
     */
    public int toMinutes(int hours, int minutes) {          // method name: lowerCamelCase
        int total = hours * MINUTES_PER_HOUR + minutes;      // declaration + assignment: one statement
        return total;                                        // every statement ends with ;
    }

    /** Formats minutes as "1 h 25 min". */
    public String format(int totalMinutes) {
        var hours = totalMinutes / MINUTES_PER_HOUR;          // var: the compiler infers int
        var rest = totalMinutes % MINUTES_PER_HOUR;           // % = remainder of the division
        return hours + " h " + rest + " min";                 // + with a String joins text
    }
}
