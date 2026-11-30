package de.dhbw.exceptions.demo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.StringReader;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Demo for session 7: exceptions.
 */
class ExceptionsDemoTest {

    @Test
    @DisplayName("Demo 1: try - catch - finally")
    void tryCatchFinally() {
        PassengerWagon wagon = new PassengerWagon(10);
        StringBuilder log = new StringBuilder();
        try {
            wagon.board(8);
            log.append("8 boarded; ");
            wagon.board(5);                          // throws: only 2 seats free
            log.append("never reached; ");
        } catch (CapacityExceededException e) {
            log.append("rejected ").append(e.getRejected()).append(": ").append(e.getMessage()).append("; ");
        } finally {
            log.append("doors closed");             // runs in every case
        }
        assertEquals("8 boarded; rejected 3: Only 2 seats free; doors closed", log.toString());
        assertEquals(8, wagon.getPassengers());     // the failed boarding changed nothing
    }

    @Test
    @DisplayName("Demo 2: unchecked exceptions for programming errors")
    void unchecked() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> new PassengerWagon(0));
        assertEquals("seats must be positive, was 0", e.getMessage());
        // no try/catch and no throws needed for RuntimeExceptions - the compiler does not force it
    }

    @Test
    @DisplayName("Demo 3: try-with-resources and exception chaining")
    void resourcesAndChaining() throws IOException {
        TimetableReader reader = new TimetableReader();
        List<String> lines = reader.readLines(new StringReader("RE 4;595\n\n S 1;602 \n"));
        assertEquals(List.of("RE 4;595", "S 1;602"), lines);

        assertEquals(595, reader.departureMinute("RE 4;595"));
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> reader.departureMinute("RE 4;nine"));
        assertInstanceOf(NumberFormatException.class, e.getCause());   // the original cause is kept
    }
}
