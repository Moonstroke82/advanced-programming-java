package de.dhbw.exceptions.exercise;

/**
 * Exercises 2 and 3 for session 7 - write your code here.
 */
public class TicketMachine {

    /**
     * Exercise 2: pays a ticket and returns the change in cents.
     * - price must be positive and inserted must not be negative: otherwise IllegalArgumentException
     * - if inserted is less than price: InsufficientPaymentException with the missing amount
     */
    public int pay(int priceCents, int insertedCents) throws InsufficientPaymentException {
        throw new UnsupportedOperationException("Exercise 2: not implemented yet");
    }

    /**
     * Exercise 3: the text on the display. Calls pay(...) and catches the checked exception:
     * "Change: 150 cents" on success, otherwise the message of the exception.
     */
    public String display(int priceCents, int insertedCents) {
        throw new UnsupportedOperationException("Exercise 3: not implemented yet");
    }
}
