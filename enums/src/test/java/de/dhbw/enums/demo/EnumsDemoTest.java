package de.dhbw.enums.demo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.EnumMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Demo for session 5: enums.
 */
class EnumsDemoTest {

    @Test
    @DisplayName("Demo 5: constants, name, ordinal, values, valueOf")
    void basics() {
        TrainCategory c = TrainCategory.RE;
        assertEquals("RE", c.name());
        assertEquals(2, c.ordinal());                          // position, starting at 0
        assertEquals(5, TrainCategory.values().length);
        assertSame(TrainCategory.ICE, TrainCategory.valueOf("ICE"));   // String -> constant
        assertThrows(IllegalArgumentException.class, () -> TrainCategory.valueOf("TGV"));
        assertTrue(c == TrainCategory.RE);                     // one object per constant: == is fine
    }

    @Test
    @DisplayName("Demo 6: fields, methods and switch")
    void fieldsAndMethods() {
        assertEquals("Intercity-Express", TrainCategory.ICE.getLabel());
        assertEquals(300, TrainCategory.ICE.getMaxSpeedKmh());
        assertEquals("No reservation possible", TrainCategory.S.reservationHint());

        for (TrainCategory c : TrainCategory.values()) {
            System.out.println(c + ": " + c.getLabel() + ", " + c.getMaxSpeedKmh() + " km/h");
        }
    }

    @Test
    @DisplayName("Demo 7: an EnumMap uses enum constants as keys")
    void enumMap() {
        Map<TrainCategory, Integer> trainsToday = new EnumMap<>(TrainCategory.class);
        trainsToday.put(TrainCategory.S, 120);
        trainsToday.put(TrainCategory.ICE, 14);
        assertEquals("{ICE=14, S=120}", trainsToday.toString());   // sorted by declaration order
    }
}
