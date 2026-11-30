package de.dhbw.associations.demo;

/**
 * Demo for session 5: composition (1:1). The locomotive is created inside the train
 * and is never handed out for reuse - it lives and dies with the train object.
 */
public class Train {

    private final String number;
    private final Locomotive locomotive;          // "has a"

    public Train(String number, int powerKw) {
        this.number = number;
        this.locomotive = new Locomotive(powerKw); // created by the whole: composition
    }

    public String getNumber() {
        return number;
    }

    public int powerKw() {
        return locomotive.powerKw();
    }

    /** Part class: only used by Train. */
    static class Locomotive {
        private final int powerKw;

        Locomotive(int powerKw) {
            this.powerKw = powerKw;
        }

        int powerKw() {
            return powerKw;
        }
    }
}
