package ch.diethelm.lektion09_interfaces;

/**
 * INTERFACE: Geometrisch
 *
 * Ein Interface definiert einen VERTRAG:
 * "Jede Klasse, die dieses Interface implementiert,
 *  MUSS diese Methoden bereitstellen."
 *
 * - Alle Methoden in einem Interface sind implizit public und abstract.
 * - Kein Konstruktor, keine Instanzfelder (nur Konstanten: public static final).
 * - Default-Methoden haben eine Implementierung (seit Java 8).
 */
public interface Geometrisch {

    // Abstrakte Methoden – MÜSSEN von jeder implementierenden Klasse definiert werden
    double flaeche();
    double umfang();

    // Default-Methode – HAT eine Implementierung, kann aber überschrieben werden
    default String beschreibung() {
        return String.format("Fläche: %.4f, Umfang: %.4f", flaeche(), umfang());
    }

    // Konstante – public static final (implizit)
    double PI = Math.PI;
}

