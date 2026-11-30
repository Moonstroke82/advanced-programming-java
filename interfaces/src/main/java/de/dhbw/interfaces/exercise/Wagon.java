package de.dhbw.interfaces.exercise;

/**
 * Given for exercise 3 of session 3 - do not change.
 * Every wagon has a position in the train and can describe its load.
 */
public interface Wagon {

    int getPosition();

    void setPosition(int position);

    /** For example "64 seats" or "60 t". */
    String loadDescription();
}
