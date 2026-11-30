package de.dhbw.statics.demo;

/**
 * Demo for session 7: a utility class - only static methods, no objects needed (like Math).
 */
public final class Units {

    private Units() {                               // prevents new Units()
    }

    public static double kmhToMs(double kmh) {
        return kmh / 3.6;
    }

    public static String formatMinuteOfDay(int minute) {
        return String.format("%02d:%02d", minute / 60, minute % 60);
    }
}
