package de.dhbw.collections.demo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Demo for session 4: arrays and the Java Collections Framework.
 * List<String> reads "a list of Strings" - the type in angle brackets is explained in session 6 (generics).
 */
class CollectionsDemoTest {

    @Test
    @DisplayName("Demo 1: an array has a fixed length")
    void array() {
        String[] wagons = new String[3];          // three empty cells (null)
        wagons[0] = "Locomotive";
        wagons[1] = "Wagon 1";
        assertEquals(3, wagons.length);
        assertEquals(null, wagons[2]);
        // wagons[3] = "Wagon 3";                 // ArrayIndexOutOfBoundsException at runtime
    }

    @Test
    @DisplayName("Demo 2: a List is ordered, indexed, grows, and allows duplicates")
    void list() {
        List<String> stops = new ArrayList<>();   // variable type: the interface; object: an implementation
        stops.add("Mannheim Hbf");
        stops.add("Weinheim");
        stops.add("Heidelberg Hbf");
        stops.add(1, "Ladenburg");                // insert at index 1
        stops.add("Weinheim");                    // duplicates are allowed

        assertEquals(5, stops.size());
        assertEquals("Ladenburg", stops.get(1));
        assertEquals(2, stops.indexOf("Weinheim")); // first occurrence
        assertTrue(stops.remove("Heidelberg Hbf"));
        System.out.println(stops);
    }

    @Test
    @DisplayName("Demo 3: a Set has no duplicates - order depends on the implementation")
    void set() {
        List<String> departures = List.of("Basel", "Mainz", "Basel", "Köln", "Mainz");

        Set<String> hash = new HashSet<>(departures);          // no order guaranteed
        Set<String> linked = new LinkedHashSet<>(departures);  // insertion order
        Set<String> tree = new TreeSet<>(departures);          // sorted

        assertEquals(3, hash.size());
        assertEquals(List.of("Basel", "Mainz", "Köln"), new ArrayList<>(linked));
        assertEquals(List.of("Basel", "Köln", "Mainz"), new ArrayList<>(tree));
        assertFalse(hash.add("Basel"));                        // already there
    }

    @Test
    @DisplayName("Demo 4: a Map assigns values to unique keys")
    void map() {
        Map<String, String> stations = new HashMap<>();
        stations.put("RM", "Mannheim Hbf");
        stations.put("RH", "Heidelberg Hbf");
        stations.put("RM", "Mannheim Hauptbahnhof");           // same key: the value is replaced

        assertEquals(2, stations.size());
        assertEquals("Mannheim Hauptbahnhof", stations.get("RM"));
        assertEquals(null, stations.get("XX"));                // missing key: null
        assertEquals("unknown", stations.getOrDefault("XX", "unknown"));

        Map<String, String> sorted = new TreeMap<>(stations);  // sorted by key
        for (Map.Entry<String, String> entry : sorted.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }

    @Test
    @DisplayName("Demo 5: a Queue processes elements first in, first out")
    void queue() {
        Queue<String> platformQueue = new ArrayDeque<>();
        platformQueue.offer("Anna");
        platformQueue.offer("Ben");
        platformQueue.offer("Clara");

        assertEquals("Anna", platformQueue.peek());           // look without removing
        assertEquals("Anna", platformQueue.poll());           // take the first
        assertEquals(2, platformQueue.size());
    }

    @Test
    @DisplayName("Demo 6: unmodifiable lists and removing while iterating")
    void unmodifiableAndIterator() {
        List<String> fixed = List.of("RE 4", "RB 68");
        assertThrows(UnsupportedOperationException.class, () -> fixed.add("S 1"));

        List<Integer> delays = new ArrayList<>(List.of(0, 7, 2, 21, 4));
        Iterator<Integer> it = delays.iterator();
        while (it.hasNext()) {
            if (it.next() <= 5) {
                it.remove();                      // safe: remove through the iterator
            }
        }
        assertEquals(List.of(7, 21), delays);
        // for (Integer d : delays) { delays.remove(d); }  // ConcurrentModificationException
    }
}
