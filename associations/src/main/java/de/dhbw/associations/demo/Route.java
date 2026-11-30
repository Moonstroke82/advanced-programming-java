package de.dhbw.associations.demo;

import java.util.ArrayList;
import java.util.List;

/**
 * Demo for session 5: aggregation (1:n). A route consists of stations, but the stations
 * exist independently and can belong to many routes.
 */
public class Route {

    private final String name;
    private final List<Station> stations = new ArrayList<>();   // "has many": a collection field

    public Route(String name) {
        this.name = name;
    }

    public void addStation(Station station) {                    // stations are created outside
        stations.add(station);
    }

    public Station getDestination() {
        return stations.get(stations.size() - 1);
    }

    public String getName() {
        return name;
    }

    public int numberOfStops() {
        return stations.size();
    }
}
