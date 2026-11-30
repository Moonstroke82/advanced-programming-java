package de.dhbw.associations.demo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Demo for session 5: overloading, overriding and associations.
 */
class AssociationsDemoTest {

    private Route rheinNeckar() {
        Route route = new Route("Mannheim - Heidelberg");
        route.addStation(new Station("Mannheim Hbf"));
        route.addStation(new Station("Mannheim-Friedrichsfeld"));
        route.addStation(new Station("Heidelberg Hbf"));
        return route;
    }

    @Test
    @DisplayName("Demo 1: overloading - the compiler picks the method by its parameters")
    void overloading() {
        PlatformDisplay display = new PlatformDisplay();
        assertEquals("S 1", display.show("S 1"));
        assertEquals("S 1 +4", display.show("S 1", 4));
        assertEquals("S 1 to Heidelberg Hbf", display.show(new Journey("S 1", rheinNeckar())));
    }

    @Test
    @DisplayName("Demo 2: overriding - the object decides which method runs")
    void overriding() {
        Announcement a = new Announcement("ICE 75");
        Announcement b = new DelayAnnouncement("ICE 75", 10);   // variable type: Announcement
        assertEquals("Attention please: ICE 75", a.text());
        assertEquals("Attention please: ICE 75 is delayed by about 10 minutes.", b.text());
    }

    @Test
    @DisplayName("Demo 3: aggregation and composition")
    void aggregationAndComposition() {
        Station heidelberg = new Station("Heidelberg Hbf");
        Route r1 = new Route("Mannheim - Heidelberg");
        Route r2 = new Route("Karlsruhe - Heidelberg");
        r1.addStation(heidelberg);                 // the same station object in two routes
        r2.addStation(heidelberg);
        assertEquals(r1.getDestination(), r2.getDestination());

        Train train = new Train("RE 4", 5600);     // the locomotive is created inside
        assertEquals(5600, train.powerKw());
    }

    @Test
    @DisplayName("Demo 4: n:m with an association class")
    void manyToMany() {
        Journey s1 = new Journey("S 1", rheinNeckar());
        Journey s2 = new Journey("S 2", rheinNeckar());
        List<Booking> bookings = List.of(
                new Booking("Aylin", s1, "12"),
                new Booking("Aylin", s2, "40"),
                new Booking("Ben", s1, "13"));

        long aylinsJourneys = bookings.stream().filter(b -> b.getPassenger().equals("Aylin")).count();
        assertEquals(2, aylinsJourneys);           // streams are explained in session 6
    }
}
