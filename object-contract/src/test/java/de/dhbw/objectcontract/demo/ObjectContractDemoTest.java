package de.dhbw.objectcontract.demo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Demo for session 8: reference semantics and the Object contract.
 */
class ObjectContractDemoTest {

    @Test
    @DisplayName("Demo 1: variables hold references - two names for one object")
    void references() {
        Passenger a = new Passenger("Aylin");
        Passenger b = a;                          // copies the reference, not the object
        b.setName("Aylin K.");
        assertEquals("Aylin K.", a.getName());    // both variables point to the same object
    }

    @Test
    @DisplayName("Demo 2: Java passes references by value")
    void passByValue() {
        Passenger p = new Passenger("Ben");
        rename(p);                                // changes the object: visible outside
        replace(p);                               // replaces the local copy of the reference: not visible
        assertEquals("Ben B.", p.getName());
    }

    private void rename(Passenger p) {
        p.setName("Ben B.");
    }

    private void replace(Passenger p) {
        p = new Passenger("Someone else");
    }

    @Test
    @DisplayName("Demo 3: == compares identity, equals compares content (if implemented)")
    void identityAndEquality() {
        Passenger p1 = new Passenger("Clara");
        Passenger p2 = new Passenger("Clara");
        assertFalse(p1 == p2);
        assertFalse(p1.equals(p2));               // Object.equals is ==

        TrainNumber t1 = new TrainNumber("RE", 4);
        TrainNumber t2 = new TrainNumber("RE", 4);
        assertFalse(t1 == t2);
        assertTrue(t1.equals(t2));                // overridden equals
        assertEquals("RE 4", t1.toString());

        String s1 = new String("RE 4");
        String s2 = "RE 4";
        assertFalse(s1 == s2);                    // never compare Strings with ==
        assertTrue(s1.equals(s2));
    }

    @Test
    @DisplayName("Demo 4: hash-based collections need equals AND hashCode")
    void hashCollections() {
        Set<TrainNumber> numbers = new HashSet<>(List.of(new TrainNumber("RE", 4), new TrainNumber("RE", 4)));
        assertEquals(1, numbers.size());          // duplicates detected
        assertTrue(numbers.contains(new TrainNumber("RE", 4)));

        Set<Passenger> passengers = new HashSet<>(List.of(new Passenger("Clara"), new Passenger("Clara")));
        assertEquals(2, passengers.size());       // no equals/hashCode: two different objects
        assertNotEquals(new TrainNumber("RE", 4), new TrainNumber("RB", 4));
    }
}
