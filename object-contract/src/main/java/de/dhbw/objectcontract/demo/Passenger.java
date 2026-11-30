package de.dhbw.objectcontract.demo;

/** Demo for session 8: a class WITHOUT equals/hashCode - only identity counts. */
public class Passenger {

    private String name;

    public Passenger(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
