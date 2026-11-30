package de.dhbw.records.demo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Demo for session 8: records.
 */
class RecordsDemoTest {

    @Test
    @DisplayName("Demo 5: what a record gives you for free")
    void generated() {
        Station a = new Station("Mannheim Hbf", 12);
        Station b = new Station("Mannheim Hbf", 12);

        assertEquals("Mannheim Hbf", a.name());                         // accessor: name(), not getName()
        assertEquals(a, b);                                              // equals compares all components
        assertEquals(a.hashCode(), b.hashCode());
        assertEquals("Station[name=Mannheim Hbf, platforms=12]", a.toString());
        assertEquals(1, Set.of(a).size());
        assertTrue(a.isHub());
        // a.platforms = 13;                                             // compiler error: fields are final
    }

    @Test
    @DisplayName("Demo 6: validation in the compact constructor")
    void validation() {
        assertThrows(IllegalArgumentException.class, () -> new Station(" ", 3));
        assertThrows(IllegalArgumentException.class, () -> new Station("Weinheim", 0));
        assertEquals(1, Station.halt("Ladenburg").platforms());
    }

    @Test
    @DisplayName("Demo 7 (optional): sealed interfaces and record patterns")
    void sealedAndPatterns() {
        assertEquals("RE 4 departed from Mannheim Hbf",
                TrainEvent.describe(new TrainEvent.Departure("RE 4", "Mannheim Hbf")));
        assertEquals("ICE 75 is heavily delayed", TrainEvent.describe(new TrainEvent.Delay("ICE 75", 25)));
        assertEquals("S 1 +3", TrainEvent.describe(new TrainEvent.Delay("S 1", 3)));
    }
}
