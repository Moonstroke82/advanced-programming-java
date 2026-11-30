package de.dhbw.records.demo;

/**
 * Demo for session 8 (optional): a sealed interface with record implementations.
 * Only the listed types may implement it - a switch over it can be checked for completeness.
 */
public sealed interface TrainEvent permits TrainEvent.Departure, TrainEvent.Arrival, TrainEvent.Delay {

    record Departure(String train, String station) implements TrainEvent { }

    record Arrival(String train, String station) implements TrainEvent { }

    record Delay(String train, int minutes) implements TrainEvent { }

    static String describe(TrainEvent event) {
        return switch (event) {                                          // no default needed
            case Departure(String train, String station) -> train + " departed from " + station;
            case Arrival(String train, String station) -> train + " arrived at " + station;
            case Delay(String train, int minutes) when minutes > 15 -> train + " is heavily delayed";
            case Delay(String train, int minutes) -> train + " +" + minutes;
        };
    }
}
