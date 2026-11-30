package de.dhbw.datatypes.demo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Demo for session 1: the eight primitive data types and their ranges.
 */
class PrimitiveTypesDemoTest {

    @Test
    @DisplayName("Demo 1: the eight primitive types")
    void eightPrimitiveTypes() {
        byte    wagons      = 12;              //  8 bit: -128 .. 127
        short   seats       = 650;             // 16 bit: -32,768 .. 32,767
        int     passengers  = 1_250_000;       // 32 bit: about -2.1 .. 2.1 billion (_ only for readability)
        long    timestampMs = 1_767_225_600_000L; // 64 bit: needs the L suffix
        float   speedKmh    = 249.5f;          // 32 bit floating point: needs the f suffix
        double  priceEuro   = 19.99;           // 64 bit floating point: the default for decimals
        char    platformTrack = 'B';           // 16 bit: one UTF-16 character, single quotes
        boolean delayed     = true;            // true or false

        System.out.println(wagons + " " + seats + " " + passengers + " " + timestampMs);
        System.out.println(speedKmh + " " + priceEuro + " " + platformTrack + " " + delayed);
    }

    @Test
    @DisplayName("Demo 2: ranges come from the wrapper classes")
    void ranges() {
        System.out.println("byte : " + Byte.MIN_VALUE + " .. " + Byte.MAX_VALUE);
        System.out.println("short: " + Short.MIN_VALUE + " .. " + Short.MAX_VALUE);
        System.out.println("int  : " + Integer.MIN_VALUE + " .. " + Integer.MAX_VALUE);
        System.out.println("long : " + Long.MIN_VALUE + " .. " + Long.MAX_VALUE);
        System.out.println("char : " + (int) Character.MIN_VALUE + " .. " + (int) Character.MAX_VALUE);
    }
}
