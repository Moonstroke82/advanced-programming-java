package de.dhbw.generics.demo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Demo for session 6: generics.
 */
class GenericsDemoTest {

    @Test
    @DisplayName("Demo 1: without generics - casts and runtime errors")
    @SuppressWarnings({"rawtypes", "unchecked"})
    void withoutGenerics() {
        List raw = new ArrayList();               // a "raw" list: holds Objects
        raw.add("RE 4");
        raw.add(42);                               // nobody stops this
        String first = (String) raw.get(0);        // cast needed
        // String second = (String) raw.get(1);    // ClassCastException at runtime
        assertEquals("RE 4", first);

        List<String> typed = new ArrayList<>();    // with generics: the compiler checks
        typed.add("RE 4");
        // typed.add(42);                          // compiler error
        String noCast = typed.get(0);
        assertEquals("RE 4", noCast);
    }

    @Test
    @DisplayName("Demo 2: a generic class")
    void genericClass() {
        Pair<String, Integer> delay = new Pair<>("ICE 75", 12);   // diamond <>: types inferred
        String train = delay.getFirst();
        int minutes = delay.getSecond();                          // no cast
        assertEquals("ICE 75", train);
        assertEquals(12, minutes);
    }

    @Test
    @DisplayName("Demo 3: generic methods, bounds and wildcards")
    void genericMethods() {
        assertEquals("S 1", GenericTools.firstOrDefault(List.of("S 1", "S 2"), "none"));
        assertEquals(0, GenericTools.firstOrDefault(List.<Integer>of(), 0));

        assertEquals(10.5, GenericTools.sum(List.of(3, 7.5)), 0.001);   // Integer and Double are Numbers
        // GenericTools.sum(List.of("a"));                               // compiler error: String is no Number

        assertEquals(2, GenericTools.countNonNull(new ArrayList<>(java.util.Arrays.asList("a", null, "b"))));

        List<Number> numbers = new ArrayList<>();
        GenericTools.addPlatforms(numbers, 3);                          // List<Number> can hold Integers
        assertEquals(List.of(1, 2, 3), numbers);
    }
}
