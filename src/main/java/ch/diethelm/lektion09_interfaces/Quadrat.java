package ch.diethelm.lektion09_interfaces;

/**
 * ============================================================
 *  AUFGABE A – Lektion 09: Quadrat
 * ============================================================
 *
 *  Implementiere die Klasse Quadrat, die das Interface Geometrisch implementiert.
 *
 *  Interface-Vertrag (aus Geometrisch):
 *    - double flaeche() – muss implementiert werden
 *    - double umfang()  – muss implementiert werden
 *    - String beschreibung() – DEFAULT-Methode (muss NICHT überschrieben werden)
 */
public class Quadrat implements Geometrisch {

    // TODO: Deklariere das Attribut:
    //   - seite (double) – die Seitenlänge des Quadrats (private)

    // ============================================================
    //  KONSTRUKTOR
    // ============================================================

    /**
     * Erstellt ein neues Quadrat mit der angegebenen Seitenlänge.
     *
     * @param seite Die Seitenlänge (> 0)
     */
    public Quadrat(double seite) {
        // TODO: Weise die Seitenlänge dem Attribut zu
    }

    // ============================================================
    //  INTERFACE-METHODEN
    // ============================================================

    /**
     * Berechnet die Fläche des Quadrats.
     * Formel: A = seite × seite = seite²
     *
     * Beispiele:
     *   new Quadrat(5.0).flaeche() → 25.0
     *   new Quadrat(3.0).flaeche() → 9.0
     *
     * @return Die Fläche des Quadrats
     */
    @Override
    public double flaeche() {
        // TODO: Gib die Fläche zurück
        return 0.0;
    }

    /**
     * Berechnet den Umfang des Quadrats.
     * Formel: U = 4 × seite
     *
     * Beispiele:
     *   new Quadrat(5.0).umfang() → 20.0
     *   new Quadrat(3.0).umfang() → 12.0
     *
     * @return Der Umfang des Quadrats
     */
    @Override
    public double umfang() {
        // TODO: Gib den Umfang zurück
        return 0.0;
    }

    // ============================================================
    //  GETTER
    // ============================================================

    public double getSeite() {
        // TODO: Gib die Seitenlänge zurück
        return 0.0;
    }

    @Override
    public String toString() {
        // TODO: Format: "Quadrat{seite=5.0}"
        return "";
    }
}

