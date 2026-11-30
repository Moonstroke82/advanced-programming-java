package de.dhbw.generics.demo;

/**
 * Demo for session 6: a generic class with two type parameters.
 * A and B are placeholders; they are fixed when the class is used: Pair<String, Integer>.
 */
public class Pair<A, B> {

    private final A first;
    private final B second;

    public Pair(A first, B second) {
        this.first = first;
        this.second = second;
    }

    public A getFirst() {
        return first;
    }

    public B getSecond() {
        return second;
    }
}
