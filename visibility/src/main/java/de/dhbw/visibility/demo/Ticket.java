package de.dhbw.visibility.demo;

/**
 * Demo for session 3: encapsulation. The price can only change through methods that check the rules.
 */
public class Ticket {

    private final String route;           // final: set once in the constructor, never changed
    private int priceCents;               // private: nobody outside can set a negative price

    public Ticket(String route, int priceCents) {
        this.route = route;
        setPriceCents(priceCents);
    }

    public String getRoute() {            // getter: read access
        return route;
    }

    public int getPriceCents() {
        return priceCents;
    }

    public void setPriceCents(int priceCents) {   // setter: write access with a check
        if (priceCents >= 0) {
            this.priceCents = priceCents;
        }
    }
}
