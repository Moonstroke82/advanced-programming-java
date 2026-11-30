package de.dhbw.functional.demo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Demo for session 6: lambdas and functional interfaces.
 */
class LambdaDemoTest {

    @Test
    @DisplayName("Demo 4: from an anonymous class to a lambda")
    void anonymousClassToLambda() {
        List<String> trains = new ArrayList<>(List.of("S 2", "ICE 75", "RE 4"));

        // before Java 8: an anonymous class implementing Comparator
        trains.sort(new Comparator<String>() {
            @Override
            public int compare(String a, String b) {
                return a.length() - b.length();
            }
        });

        // the same with a lambda: parameters -> expression
        trains.sort((a, b) -> a.length() - b.length());

        // the same with a ready-made comparator and a method reference
        trains.sort(Comparator.comparing(String::length));

        assertEquals(List.of("S 2", "RE 4", "ICE 75"), trains);
    }

    @Test
    @DisplayName("Demo 5: the four basic functional interfaces")
    void functionalInterfaces() {
        Predicate<Integer> late = delay -> delay > 5;                 // T -> boolean
        Function<Departure, String> destination = d -> d.getDestination();   // T -> R
        Consumer<String> announce = text -> System.out.println("Announcement: " + text);  // T -> nothing
        Supplier<Departure> example = () -> new Departure("RE 4", "Karlsruhe", 600, 0);  // nothing -> T
        BinaryOperator<Integer> add = (a, b) -> a + b;                // (T, T) -> T

        assertTrue(late.test(12));
        assertEquals("Karlsruhe", destination.apply(example.get()));
        announce.accept("RE 4 to Karlsruhe");
        assertEquals(7, add.apply(3, 4));

        Function<Departure, String> sameWithReference = Departure::getDestination;   // method reference
        assertEquals("Karlsruhe", sameWithReference.apply(example.get()));
    }
}
