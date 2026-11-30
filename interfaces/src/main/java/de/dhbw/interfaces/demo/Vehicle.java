package de.dhbw.interfaces.demo;

/**
 * Demo for session 3: an interface is a contract - WHAT a class offers, not HOW.
 */
public interface Vehicle {

    int MAX_SPEED_LIMIT_KMH = 300;           // constant: implicitly public static final

    String id();                             // abstract method: implicitly public abstract

    int maxSpeedKmh();

    default String describe() {              // default method: has a body, can be overridden
        return id() + " (max. " + maxSpeedKmh() + " km/h)";
    }
}
