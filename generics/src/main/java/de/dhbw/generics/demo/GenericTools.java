package de.dhbw.generics.demo;

import java.util.List;

/**
 * Demo for session 6: generic methods, bounded type parameters and wildcards.
 */
public final class GenericTools {

    private GenericTools() {
    }

    /** Generic method: <T> before the return type declares the type parameter. */
    public static <T> T firstOrDefault(List<T> items, T fallback) {
        return items.isEmpty() ? fallback : items.get(0);
    }

    /** Upper bound: T must be a Number (or a subclass) - so doubleValue() is available. */
    public static <T extends Number> double sum(List<T> values) {
        double total = 0;
        for (T value : values) {
            total += value.doubleValue();
        }
        return total;
    }

    /** Wildcard: a list of anything - we only read Objects from it. */
    public static int countNonNull(List<?> items) {
        int count = 0;
        for (Object item : items) {
            if (item != null) {
                count++;
            }
        }
        return count;
    }

    /** Lower bound: any list that can hold Integers (List<Integer>, List<Number>, List<Object>). */
    public static void addPlatforms(List<? super Integer> target, int count) {
        for (int i = 1; i <= count; i++) {
            target.add(i);
        }
    }
}
