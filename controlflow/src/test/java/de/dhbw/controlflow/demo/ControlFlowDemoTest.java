package de.dhbw.controlflow.demo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Demo for session 4: conditions, switch, loops and logical operators.
 */
class ControlFlowDemoTest {

    @Test
    @DisplayName("Demo 7: if - else if - else and the ternary operator")
    void conditions() {
        int delay = 8;
        String status;
        if (delay <= 5) {
            status = "on time";
        } else if (delay <= 15) {
            status = "slightly late";
        } else {
            status = "late";
        }
        assertEquals("slightly late", status);

        String shortStatus = delay > 5 ? "delayed" : "ok";       // condition ? value if true : value if false
        assertEquals("delayed", shortStatus);
    }

    @Test
    @DisplayName("Demo 8: switch statement and switch expression")
    void switches() {
        String prefix = "RE";

        // classic switch statement: falls through without break
        String old;
        switch (prefix) {
            case "ICE":
            case "IC":
                old = "long-distance";
                break;
            case "RE":
            case "RB":
                old = "regional";
                break;
            default:
                old = "unknown";
        }

        // switch expression (Java 14+): no fall-through, returns a value
        String category = switch (prefix) {
            case "ICE", "IC" -> "long-distance";
            case "RE", "RB", "S" -> "regional";
            default -> "unknown";
        };
        assertEquals(old, category);
    }

    @Test
    @DisplayName("Demo 9: switch with type patterns (Java 21+)")
    void patternSwitch() {
        Object value = 42;
        String text = switch (value) {
            case Integer i when i > 10 -> "large number " + i;
            case Integer i -> "number " + i;
            case String s -> "text " + s;
            default -> "something else";
        };
        assertEquals("large number 42", text);
    }

    @Test
    @DisplayName("Demo 10: for, enhanced for, while, do-while")
    void loops() {
        List<Integer> delays = List.of(0, 7, 2, 21, 4);

        int sum = 0;
        for (int i = 0; i < delays.size(); i++) {           // with an index
            sum += delays.get(i);
        }

        int late = 0;
        for (int d : delays) {                               // enhanced for: every element
            if (d <= 5) {
                continue;                                    // skip to the next element
            }
            late++;
        }

        int countdown = 3;
        while (countdown > 0) {                              // may run zero times
            countdown--;
        }

        int attempts = 0;
        do {                                                 // runs at least once
            attempts++;
        } while (attempts < 1);

        assertEquals(34, sum);
        assertEquals(2, late);
        assertEquals(0, countdown);
        assertEquals(1, attempts);
    }

    @Test
    @DisplayName("Demo 11: logical operators and short-circuit evaluation")
    void operators() {
        boolean blocked = true;
        boolean busAvailable = false;

        assertFalse(blocked && busAvailable);   // AND
        assertTrue(blocked || busAvailable);    // OR
        assertTrue(!busAvailable);              // NOT
        assertTrue(blocked ^ busAvailable);     // XOR: exactly one is true

        String train = null;
        // && stops as soon as the result is clear: train.isEmpty() is never called here
        assertFalse(train != null && train.isEmpty());
        // with & both sides are evaluated: train != null & train.isEmpty() -> NullPointerException
    }
}
