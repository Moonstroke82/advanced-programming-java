package de.dhbw.interfaces.demo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Demo for session 3: interfaces and abstract classes.
 */
class InterfaceDemoTest {

    @Test
    @DisplayName("Demo 5: one interface, different implementations")
    void interfacePolymorphism() {
        Vehicle[] vehicles = {new Train("RE 4", 160), new ReplacementBus("MA-DB 123")};

        for (Vehicle v : vehicles) {
            System.out.println(v.describe());   // which describe() runs depends on the object
        }
        assertEquals("RE 4 (max. 160 km/h)", vehicles[0].describe());
        assertEquals("Bus MA-DB 123 (rail replacement service)", vehicles[1].describe());
        // Vehicle v = new Vehicle();           // compiler error: an interface cannot be instantiated
    }

    @Test
    @DisplayName("Demo 6: an abstract class with an abstract method")
    void abstractClass() {
        RollingStock[] train = {new Locomotive("147 001"), new CoachWagon("Bpmz 1", 80)};
        double total = 0;
        for (RollingStock r : train) {
            total += r.weightTons();
        }
        assertEquals(135.0, total, 0.001);       // 84 + 45 + 80 * 0.075; delta for floating point
        assertEquals("147 001 (84.0 t)", train[0].label());
        // new RollingStock("x");                // compiler error: RollingStock is abstract
    }
}
