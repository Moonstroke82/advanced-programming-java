package de.dhbw.objectcontract.demo;

import java.util.Objects;

/**
 * Demo for session 8: a value class WITH equals, hashCode and toString.
 * Two train numbers are equal if category and line are equal.
 */
public final class TrainNumber {

    private final String category;
    private final int line;

    public TrainNumber(String category, int line) {
        this.category = category;
        this.line = line;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;                           // same object
        }
        if (!(o instanceof TrainNumber other)) {
            return false;                          // null or another type
        }
        return line == other.line && category.equals(other.category);
    }

    @Override
    public int hashCode() {
        return Objects.hash(category, line);       // same fields as in equals
    }

    @Override
    public String toString() {
        return category + " " + line;
    }
}
