package de.dhbw.functional.exercise;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Exercises for session 6 (functional programming). All tests are red at the start.
 * Implement DepartureBoard in src/main/java/de/dhbw/functional/exercise. Do not change the tests.
 */
class DepartureBoardExerciseTest {

    private final DepartureBoard board = new DepartureBoard(List.of(
            new Departure("ICE 75", "Basel SBB", 595, 12),
            new Departure("RE 4", "Karlsruhe Hbf", 600, 0),
            new Departure("S 1", "Homburg", 602, 3),
            new Departure("IC 2023", "Hamburg-Altona", 610, 25),
            new Departure("RE 4", "Karlsruhe Hbf", 660, 7),
            new Departure("S 2", "Kaiserslautern", 612, 0)));

    @Test
    @DisplayName("Exercise 4: a predicate as a lambda")
    void predicate() {
        Departure late = new Departure("S 1", "Homburg", 602, 8);
        assertTrue(DepartureBoard.delayedMoreThan(5).test(late));
        assertFalse(DepartureBoard.delayedMoreThan(10).test(late));
    }

    @Test
    @DisplayName("Exercise 5: delayed trains (filter, map)")
    void delayedTrains() {
        assertEquals(List.of("ICE 75", "IC 2023", "RE 4"), board.delayedTrains());
    }

    @Test
    @DisplayName("Exercise 6: distinct destinations, sorted")
    void destinations() {
        assertEquals(List.of("Basel SBB", "Hamburg-Altona", "Homburg", "Kaiserslautern", "Karlsruhe Hbf"),
                board.destinations());
    }

    @Test
    @DisplayName("Exercise 7: sorted by actual time")
    void byActualTime() {
        List<String> order = board.byActualTime().stream().map(Departure::getTrain).toList();
        assertEquals(List.of("RE 4", "S 1", "ICE 75", "S 2", "IC 2023", "RE 4"), order);
    }

    @Test
    @DisplayName("Exercise 8: first departure to a destination (Optional)")
    void firstTo() {
        assertEquals("RE 4", board.firstTo("Karlsruhe Hbf").orElseThrow().getTrain());
        assertTrue(board.firstTo("Paris Est").isEmpty());
    }

    @Test
    @DisplayName("Exercise 9: departures per destination (groupingBy)")
    void countByDestination() {
        Map<String, Long> counts = board.countByDestination();
        assertEquals(2L, counts.get("Karlsruhe Hbf"));
        assertEquals(1L, counts.get("Basel SBB"));
        assertEquals(5, counts.size());
    }
}
