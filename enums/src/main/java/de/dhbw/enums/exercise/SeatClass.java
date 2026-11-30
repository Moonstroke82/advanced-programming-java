package de.dhbw.enums.exercise;

/**
 * Exercise 5 for session 5 - write your code here.
 * Two seat classes with a code and a price factor in percent:
 * FIRST: code "1", factor 150; SECOND: code "2", factor 100.
 * Add the fields and a constructor, and pass the values to each constant.
 */
public enum SeatClass {
    FIRST, SECOND;

    /** Exercise 5a: the code, "1" or "2". */
    public String getCode() {
        throw new UnsupportedOperationException("Exercise 5a: not implemented yet");
    }

    /** Exercise 5b: base price * factor / 100 (in cents, rounded down). */
    public int price(int basePriceCents) {
        throw new UnsupportedOperationException("Exercise 5b: not implemented yet");
    }

    /** Exercise 5c: the seat class for a code; SECOND if the code is unknown. Hint: values(). */
    public static SeatClass fromCode(String code) {
        throw new UnsupportedOperationException("Exercise 5c: not implemented yet");
    }
}
