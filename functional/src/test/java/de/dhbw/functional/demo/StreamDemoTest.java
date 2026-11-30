package de.dhbw.functional.demo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Demo for session 6: streams - a pipeline of source, intermediate operations and a terminal operation.
 */
class StreamDemoTest {

    private final List<Departure> board = List.of(
            new Departure("ICE 75", "Basel SBB", 595, 12),
            new Departure("RE 4", "Karlsruhe Hbf", 600, 0),
            new Departure("S 1", "Homburg", 602, 3),
            new Departure("IC 2023", "Hamburg-Altona", 610, 25),
            new Departure("S 2", "Kaiserslautern", 612, 0));

    @Test
    @DisplayName("Demo 6: filter, map, collect")
    void filterMapCollect() {
        List<String> delayedTrains = board.stream()          // source
                .filter(d -> d.getDelay() > 5)                // intermediate: keep some
                .map(Departure::getTrain)                     // intermediate: transform
                .collect(Collectors.toList());                // terminal: build a result
        assertEquals(List.of("ICE 75", "IC 2023"), delayedTrains);
    }

    @Test
    @DisplayName("Demo 7: sorted, limit, count, sum")
    void sortCountSum() {
        List<String> mostDelayed = board.stream()
                .sorted(Comparator.comparing(Departure::getDelay).reversed())
                .limit(2)
                .map(Departure::toString)
                .toList();                                    // Java 16+: shorter than collect(...)
        assertEquals(List.of("IC 2023 to Hamburg-Altona", "ICE 75 to Basel SBB"), mostDelayed);

        long longDistance = board.stream().filter(Departure::isLongDistance).count();
        int totalDelay = board.stream().mapToInt(Departure::getDelay).sum();
        assertEquals(2, longDistance);
        assertEquals(40, totalDelay);
    }

    @Test
    @DisplayName("Demo 8: Optional and grouping")
    void optionalAndGrouping() {
        Optional<Departure> toBasel = board.stream()
                .filter(d -> d.getDestination().startsWith("Basel"))
                .findFirst();
        assertTrue(toBasel.isPresent());
        assertEquals("not found", board.stream()
                .filter(d -> d.getDestination().equals("Paris Est"))
                .findFirst()
                .map(Departure::getTrain)
                .orElse("not found"));

        Map<Boolean, Long> punctuality = board.stream()
                .collect(Collectors.partitioningBy(d -> d.getDelay() <= 5, Collectors.counting()));
        assertEquals(3, punctuality.get(true));
    }
}
