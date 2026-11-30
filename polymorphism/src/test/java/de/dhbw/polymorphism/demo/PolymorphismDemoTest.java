package de.dhbw.polymorphism.demo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Demo for session 9: polymorphism and dynamic binding.
 */
class PolymorphismDemoTest {

    @Test
    @DisplayName("Demo 1: one variable type, different behaviour")
    void dynamicBinding() {
        Ticket t = new SingleTicket(50);
        assertEquals(1000, t.priceCents());
        t = new ChildTicket(50);                    // same variable, other object
        assertEquals(500, t.priceCents());
        assertEquals("ChildTicket, 50 km: 500 cents", t.receipt());
    }

    @Test
    @DisplayName("Demo 2: code against the abstraction")
    void cashier() {
        List<Ticket> basket = List.of(new SingleTicket(50), new ChildTicket(50), new DayTicket());
        Cashier cashier = new Cashier();
        assertEquals(3990, cashier.total(basket));
        assertEquals(cashier.total(basket), cashier.totalWithInstanceof(basket));
    }
}
