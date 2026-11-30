package de.dhbw.statics.demo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Demo for session 7: static fields, static methods, factory methods, utility classes.
 */
class StaticsDemoTest {

    @Test
    @DisplayName("Demo 4: static members are used through the class")
    void staticMembers() {
        int before = Train.getCreated();
        Train re4 = Train.regional(4);
        Train ice = Train.longDistance(75);

        assertEquals("RE 4", re4.getNumber());           // instance method: needs an object
        assertEquals(before + 2, Train.getCreated());    // static method: through the class
        assertEquals(16, Train.MAX_WAGONS);
        assertTrue(ice.getNumber().startsWith("ICE"));
    }

    @Test
    @DisplayName("Demo 5: a utility class")
    void utilityClass() {
        assertEquals(50.0, Units.kmhToMs(180), 0.001);
        assertEquals("09:55", Units.formatMinuteOfDay(595));
        assertEquals(4, Math.max(3, 4));                 // Math is a utility class from the library
    }
}
