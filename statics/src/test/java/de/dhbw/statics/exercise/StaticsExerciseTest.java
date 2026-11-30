package de.dhbw.statics.exercise;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Exercises for session 7 (static members). All tests are red at the start.
 * Implement TicketIds and Ticket in src/main/java/de/dhbw/statics/exercise. Do not change the tests.
 */
class StaticsExerciseTest {

    @BeforeEach
    void setUp() {
        TicketIds.reset();          // every test starts with T-0001
    }

    @Test
    @DisplayName("Exercise 5: unique ticket IDs")
    void ids() {
        assertEquals("T-0001", TicketIds.next());
        assertEquals("T-0002", TicketIds.next());
        TicketIds.reset();
        assertEquals("T-0001", TicketIds.next());
    }

    @Test
    @DisplayName("Exercise 6a: a single ticket gets the next ID")
    void single() {
        Ticket t = Ticket.single("Mannheim - Heidelberg", 590);
        assertEquals("T-0001", t.getId());
        assertEquals("Mannheim - Heidelberg", t.getRoute());
        assertEquals(590, t.getPriceCents());
    }

    @Test
    @DisplayName("Exercise 6b: a day ticket has a fixed price")
    void day() {
        Ticket.single("A - B", 300);
        Ticket day = Ticket.day("Rhein-Neckar");
        assertEquals("T-0002", day.getId());
        assertEquals(Ticket.DAY_TICKET_CENTS, day.getPriceCents());
    }

    @Test
    @DisplayName("Exercise 6: the constructor stays private")
    void privateConstructor() {
        for (Constructor<?> c : Ticket.class.getDeclaredConstructors()) {
            assertTrue(Modifier.isPrivate(c.getModifiers()), "Ticket constructors must be private");
        }
    }
}
