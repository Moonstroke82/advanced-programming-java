package de.dhbw.visibility.demo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Demo for session 3: this test is in the SAME package as AccessExample.
 */
class VisibilityDemoTest {

    @Test
    @DisplayName("Demo 1: same package - everything except private is visible")
    void samePackage() {
        AccessExample example = new AccessExample();
        System.out.println(example.publicField);
        System.out.println(example.protectedField);
        System.out.println(example.packageField);
        // System.out.println(example.privateField);   // compiler error: private
        System.out.println(example.readPrivate());     // allowed: a public method of the class
    }

    @Test
    @DisplayName("Demo 2: encapsulation - the setter protects the rule")
    void encapsulation() {
        Ticket ticket = new Ticket("Mannheim - Heidelberg", 590);
        ticket.setPriceCents(-100);                    // ignored: a price cannot be negative
        assertEquals(590, ticket.getPriceCents());
        // ticket.priceCents = -100;                   // compiler error: private
    }
}
