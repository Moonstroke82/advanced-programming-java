package de.dhbw.associations.demo;

/** Demo for session 5: a station exists on its own - independent of routes. */
public class Station {

    private final String name;

    public Station(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
