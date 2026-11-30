package de.dhbw.classes.demo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;

/**
 * Demo for session 2: classes and objects.
 */
class ClassesDemoTest {

    @Test
    @DisplayName("Demo 1: declaration, instantiation, initialisation")
    void createObject() {
        Train re4;                           // 1. declaration: a variable of type Train
        re4 = new Train("RE 4", 160);        // 2. instantiation (new) + 3. initialisation (constructor)

        assertEquals("RE 4", re4.getNumber());
        assertEquals("Train RE 4 (max. 160 km/h)", re4.describe());
    }

    @Test
    @DisplayName("Demo 2: one class, many objects with their own state")
    void manyObjects() {
        Train a = new Train("RE 4");
        Train b = new Train("ICE 75", 300);

        assertNotSame(a, b);                 // two different objects
        assertEquals(160, a.getMaxSpeedKmh()); // default from the second constructor via this(...)
        assertEquals(300, b.getMaxSpeedKmh());
    }
}
