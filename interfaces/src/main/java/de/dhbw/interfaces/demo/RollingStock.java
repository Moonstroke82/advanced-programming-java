package de.dhbw.interfaces.demo;

/**
 * Demo for session 3: an abstract class - a half-finished superclass.
 * It has state and finished methods, but leaves some methods to its subclasses.
 * It cannot be instantiated: new RollingStock(...) does not compile.
 */
public abstract class RollingStock {

    private final String number;

    protected RollingStock(String number) {  // protected: only for subclasses
        this.number = number;
    }

    public String getNumber() {
        return number;
    }

    public abstract double weightTons();     // no body: every subclass must implement it

    public String label() {                  // concrete method that uses the abstract one
        return number + " (" + weightTons() + " t)";
    }
}
