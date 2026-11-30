package de.dhbw.exceptions.demo;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;

/**
 * Demo for session 7: try-with-resources and exception chaining.
 */
public class TimetableReader {

    /** Reads non-empty lines. The reader is closed automatically, even if an exception occurs. */
    public List<String> readLines(Reader source) throws IOException {
        List<String> lines = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(source)) {    // try-with-resources
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.isBlank()) {
                    lines.add(line.trim());
                }
            }
        }
        return lines;
    }

    /** Parses "RE 4;595" into the minute of day; wraps the low-level exception into a meaningful one. */
    public int departureMinute(String line) {
        try {
            return Integer.parseInt(line.split(";")[1]);
        } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {      // multi-catch
            throw new IllegalArgumentException("Invalid timetable line: " + line, e);  // keep the cause
        }
    }
}
