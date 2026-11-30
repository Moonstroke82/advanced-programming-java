package de.dhbw.datatypes.demo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Demo for session 1: converting primitive types.
 * Widening (small -> large type) happens automatically.
 * Narrowing (large -> small type) needs an explicit cast and can lose information.
 */
class CastingDemoTest {

    @Test
    @DisplayName("Demo 3: widening is implicit and safe")
    void widening() {
        byte wagons = 12;
        int asInt = wagons;          // byte -> int: no cast needed
        double asDouble = asInt;     // int -> double: no cast needed
        char track = 'B';
        int code = track;            // char -> int: the UTF-16 code of 'B'

        assertEquals(12, asInt);
        assertEquals(12.0, asDouble);
        assertEquals(66, code);
    }

    @Test
    @DisplayName("Demo 4: narrowing needs a cast and can lose information")
    void narrowing() {
        short seats = 4_000;
        // byte b = seats;           // compiler error: possible lossy conversion from short to byte
        byte b = (byte) seats;       // compiles - but 4,000 does not fit into a byte
        assertEquals(-96, b);        // only the lowest 8 bits are kept

        float price = 30.5f;
        int euros = (int) price;     // the decimal part is cut off, not rounded
        assertEquals(30, euros);

        double cents = 19.99 * 100;  // 1998.9999999999998 - floating point is not exact
        assertEquals(1998, (int) cents);
        assertEquals(1999, Math.round(cents));
    }

    @Test
    @DisplayName("Demo 5: overflow - int arithmetic can silently go wrong")
    void overflow() {
        int minutes = 50_000;
        int wrongMillis = minutes * 60_000;      // int * int is calculated as int: overflow!
        long rightMillis = minutes * 60_000L;    // 60_000L makes it a long calculation

        System.out.println("int : " + wrongMillis);
        System.out.println("long: " + rightMillis);
        assertEquals(3_000_000_000L, rightMillis);
    }

    @Test
    @DisplayName("Demo 6: text to number and back")
    void stringConversion() {
        int platform = Integer.parseInt("11");   // String -> int (wrapper class Integer)
        String text = String.valueOf(platform);   // int -> String
        boolean delayed = Boolean.parseBoolean("true");

        assertEquals(11, platform);
        assertEquals("11", text);
        assertEquals(true, delayed);
    }
}
