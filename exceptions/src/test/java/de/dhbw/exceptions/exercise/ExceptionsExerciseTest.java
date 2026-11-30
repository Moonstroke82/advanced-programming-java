package de.dhbw.exceptions.exercise;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Exercises for session 7 (exceptions). All tests are red at the start.
 * Implement the classes in src/main/java/de/dhbw/exceptions/exercise. Do not change the tests.
 */
class ExceptionsExerciseTest {

    private final TicketMachine machine = new TicketMachine();

    @Test
    @DisplayName("Exercise 1: an own checked exception with data")
    void ownException() {
        InsufficientPaymentException e = new InsufficientPaymentException(250);
        assertEquals(250, e.getMissingCents());
        assertEquals("Please insert 250 more cents", e.getMessage());
        assertInstanceOf(Exception.class, e);
    }

    @Test
    @DisplayName("Exercise 2a: paying returns the change")
    void pay() throws InsufficientPaymentException {
        assertEquals(150, machine.pay(850, 1000));
        assertEquals(0, machine.pay(850, 850));
    }

    @Test
    @DisplayName("Exercise 2b: too little money - checked exception")
    void tooLittle() {
        InsufficientPaymentException e = assertThrows(InsufficientPaymentException.class,
                () -> machine.pay(850, 600));
        assertEquals(250, e.getMissingCents());
    }

    @Test
    @DisplayName("Exercise 2c: invalid arguments - unchecked exception")
    void invalid() {
        assertThrows(IllegalArgumentException.class, () -> machine.pay(0, 100));
        assertThrows(IllegalArgumentException.class, () -> machine.pay(850, -5));
    }

    @Test
    @DisplayName("Exercise 3: catching the exception for the display")
    void display() {
        assertEquals("Change: 150 cents", machine.display(850, 1000));
        assertEquals("Please insert 250 more cents", machine.display(850, 600));
    }

    @Test
    @DisplayName("Exercise 4: wrapping exceptions with a cause")
    void platform() {
        PlatformParser parser = new PlatformParser();
        assertEquals(11, parser.parse("11"));
        assertEquals(3, parser.parse(" 3 "));

        IllegalArgumentException invalid = assertThrows(IllegalArgumentException.class, () -> parser.parse("abc"));
        assertEquals("Invalid platform: abc", invalid.getMessage());
        assertInstanceOf(NumberFormatException.class, invalid.getCause());

        IllegalArgumentException outOfRange = assertThrows(IllegalArgumentException.class, () -> parser.parse("45"));
        assertEquals("Invalid platform: 45", outOfRange.getMessage());
        assertNull(outOfRange.getCause());
    }
}
