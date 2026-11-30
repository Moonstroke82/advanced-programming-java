package de.dhbw.associations.demo;

/** Demo for session 5: a journey refers to a route (navigable from journey to route only). */
public class Journey {

    private final String trainNumber;
    private final Route route;

    public Journey(String trainNumber, Route route) {
        this.trainNumber = trainNumber;
        this.route = route;
    }

    public String getTrainNumber() {
        return trainNumber;
    }

    public Station getDestination() {
        return route.getDestination();
    }
}
