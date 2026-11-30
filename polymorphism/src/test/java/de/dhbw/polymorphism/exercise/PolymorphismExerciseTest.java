package de.dhbw.polymorphism.exercise;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Exercises for session 9 (polymorphism). All tests are red at the start.
 * Implement the subclasses and Fleet in src/main/java/de/dhbw/polymorphism/exercise. Do not change the tests.
 */
class PolymorphismExerciseTest {

    @Test
    @DisplayName("Exercise 1: each type has its own interval")
    void intervals() {
        assertEquals(30_000, new Locomotive("146 112", 0).maintenanceIntervalKm());
        assertEquals(60_000, new PassengerCoach("Bpmz 1", 0, false).maintenanceIntervalKm());
        assertEquals(40_000, new PassengerCoach("ARmz 2", 0, true).maintenanceIntervalKm());
        assertEquals(80_000, new FreightWagon("Sgns 3", 0).maintenanceIntervalKm());
    }

    @Test
    @DisplayName("Exercise 1: the template method uses the right interval")
    void due() {
        assertTrue(new Locomotive("146 112", 30_000).isDueForMaintenance());
        assertFalse(new FreightWagon("Sgns 3", 30_000).isDueForMaintenance());
        assertTrue(new PassengerCoach("ARmz 2", 45_000, true).isDueForMaintenance());
        assertFalse(new PassengerCoach("Bpmz 1", 45_000, false).isDueForMaintenance());
    }

    @Test
    @DisplayName("Exercise 2: the fleet works with any RollingStock")
    void fleet() {
        Fleet fleet = new Fleet(List.of(
                new Locomotive("146 112", 31_000),
                new PassengerCoach("Bpmz 1", 45_000, false),
                new PassengerCoach("ARmz 2", 45_000, true),
                new FreightWagon("Sgns 3", 79_000)));
        assertEquals(List.of("146 112", "ARmz 2"), fleet.dueForMaintenance());
        assertEquals(30_000, fleet.shortestInterval());
        assertEquals(0, new Fleet(List.of()).shortestInterval());
    }
}
