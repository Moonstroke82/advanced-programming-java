package de.dhbw.visibility.demo;

/**
 * Demo for session 3: the four access levels.
 */
public class AccessExample {

    public String publicField = "visible everywhere";
    protected String protectedField = "same package + subclasses";
    String packageField = "same package only (no keyword = package-private)";
    private String privateField = "this class only";

    public String readPrivate() {
        return privateField;                 // inside the class: everything is visible
    }
}
