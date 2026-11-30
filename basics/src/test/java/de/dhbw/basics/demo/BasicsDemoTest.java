package de.dhbw.basics.demo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Demo for session 1: statements, variables and a first unit test.
 * Every test follows the same structure: given - when - then.
 */
class BasicsDemoTest {

    @Test
    @DisplayName("Demo 1: declarations and statements")
    void declarationsAndStatements() {
        int platform = 3;                     // explicit type
        var destination = "Mannheim Hbf";     // type inferred by the compiler: String
        boolean delayed = false;
        final String trainNumber = "RE 4";    // final: cannot be assigned again

        // trainNumber = "RE 5";              // remove the // and see the compiler error

        System.out.println(trainNumber + " to " + destination + ", platform " + platform
                + (delayed ? " (delayed)" : ""));
    }

    @Test
    @DisplayName("Demo 2: a first unit test for TravelTime")
    void travelTimeInMinutes() {
        // given
        TravelTime travelTime = new TravelTime();

        // when
        int minutes = travelTime.toMinutes(1, 25);

        // then
        assertEquals(85, minutes);
        assertEquals("1 h 25 min", travelTime.format(minutes));
    }
}
