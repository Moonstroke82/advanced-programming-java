package de.dhbw.classes.demo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Demo for session 2: inheritance and casting objects.
 */
class InheritanceDemoTest {

    @Test
    @DisplayName("Demo 3: a subclass inherits fields and methods")
    void inherits() {
        RegionalTrain rb = new RegionalTrain("RB 68", "VRN");

        assertEquals("RB 68", rb.getNumber());            // inherited from Train
        assertEquals("VRN", rb.getTariffZone());          // added in RegionalTrain
        assertEquals("Train RB 68 (max. 160 km/h)", rb.describe());
    }

    @Test
    @DisplayName("Demo 4: a subclass can replace (override) a method")
    void overrides() {
        LongDistanceTrain ice = new LongDistanceTrain("ICE 75", 300, true);
        assertEquals("Train ICE 75 (max. 300 km/h), with dining car", ice.describe());
    }

    @Test
    @DisplayName("Demo 5: upcast is implicit, downcast needs a cast")
    void castingObjects() {
        Train train = new RegionalTrain("RB 68", "VRN");  // upcast: a RegionalTrain IS A Train
        // train.getTariffZone();                         // compiler error: the variable type is Train

        RegionalTrain regional = (RegionalTrain) train;   // downcast: explicit
        assertEquals("VRN", regional.getTariffZone());

        Train other = new LongDistanceTrain("ICE 75", 300, false);
        assertThrows(ClassCastException.class, () -> {
            RegionalTrain wrong = (RegionalTrain) other;  // compiles, but fails at runtime
        });
    }

    @Test
    @DisplayName("Demo 6: check the type first with instanceof")
    void instanceOfPattern() {
        Train train = new RegionalTrain("RB 68", "VRN");

        if (train instanceof RegionalTrain regional) {    // test and cast in one step
            assertEquals("VRN", regional.getTariffZone());
        }
        assertTrue(train instanceof Train);
    }
}
