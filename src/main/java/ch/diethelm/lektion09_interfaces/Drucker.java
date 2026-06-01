package ch.diethelm.lektion09_interfaces;

/** Interface für Druckgeräte */
public interface Drucker {
    void drucken(String dokument);
    void scannen();

    default void faxen(String nummer) {
        System.out.println("Fax an " + nummer + " wird gesendet...");
    }
}

