package ch.diethelm.lektion07_oop;

/**
 * ============================================================
 *  AUFGABE – Lektion 07: Rechteck (OOP-Grundlagen)
 * ============================================================
 *
 *  Implementiere die Klasse Rechteck mit Kapselung.
 *  Masse müssen immer grösser als 0 sein.
 */
public class Rechteck {

    // TODO: Deklariere folgende private Attribute:
    //   - breite  (double)
    //   - hoehe   (double)

    // ============================================================
    //  KONSTRUKTOR
    // ============================================================

    /**
     * Erstellt ein Rechteck mit den angegebenen Massen.
     *
     * Validierung: Breite und Höhe müssen > 0 sein.
     * Bei ungültigen Werten: verwende 1.0 als Standardwert.
     *
     * @param breite Die Breite des Rechtecks (> 0)
     * @param hoehe  Die Höhe des Rechtecks (> 0)
     */
    public Rechteck(double breite, double hoehe) {
        // TODO: Setze die Attribute mit Validierung (min. 1.0 wenn ungültig)
    }

    // ============================================================
    //  BERECHNUNGEN
    // ============================================================

    /**
     * Berechnet die Fläche des Rechtecks.
     * Formel: A = breite × hoehe
     *
     * @return Die Fläche
     */
    public double flaeche() {
        // TODO: Gib die Fläche zurück
        return 0.0;
    }

    /**
     * Berechnet den Umfang des Rechtecks.
     * Formel: U = 2 × (breite + hoehe)
     *
     * @return Der Umfang
     */
    public double umfang() {
        // TODO: Gib den Umfang zurück
        return 0.0;
    }

    /**
     * Prüft, ob das Rechteck ein Quadrat ist.
     * Ein Quadrat hat gleiche Breite und Höhe.
     *
     * @return true wenn breite == hoehe
     */
    public boolean istQuadrat() {
        // TODO: Gib true zurück wenn Breite und Höhe gleich sind
        return false;
    }

    // ============================================================
    //  GETTER & SETTER
    // ============================================================

    public double getBreite() {
        // TODO
        return 0.0;
    }

    public double getHoehe() {
        // TODO
        return 0.0;
    }

    /**
     * Setzt eine neue Breite. Ungültige Werte (<= 0) werden ignoriert.
     * @param breite Die neue Breite (muss > 0 sein)
     */
    public void setBreite(double breite) {
        // TODO: Setze nur wenn breite > 0
    }

    /**
     * Setzt eine neue Höhe. Ungültige Werte (<= 0) werden ignoriert.
     * @param hoehe Die neue Höhe (muss > 0 sein)
     */
    public void setHoehe(double hoehe) {
        // TODO: Setze nur wenn hoehe > 0
    }

    @Override
    public String toString() {
        // TODO: Format: "Rechteck{breite=4.0, hoehe=5.0}"
        return "";
    }
}

