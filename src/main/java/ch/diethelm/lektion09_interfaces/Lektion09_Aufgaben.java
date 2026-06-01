package ch.diethelm.lektion09_interfaces;

/**
 * ============================================================
 *  AUFGABEN – Lektion 09: Interfaces & Abstrakte Klassen
 * ============================================================
 *
 *  AUFGABE A: Implementiere die Klasse Quadrat
 *  ────────────────────────────────────────────
 *  Erstelle eine neue Datei "Quadrat.java" im Package lektion09_interfaces.
 *  Das Quadrat implementiert das Interface Geometrisch.
 *
 *  Ein Quadrat hat:
 *    - Attribut: seite (double) – Seitenlänge
 *    - Konstruktor: Quadrat(double seite)
 *    - flaeche():  seite × seite
 *    - umfang():   4 × seite
 *    - toString(): "Quadrat{seite=5.0}"
 *
 *  AUFGABE B: Statische Hilfsmethoden
 *  ────────────────────────────────────
 *  Implementiere die statischen Methoden in dieser Klasse.
 */
public class Lektion09_Aufgaben {

    // ============================================================
    //  AUFGABE B1 – Grösste Form finden
    // ============================================================

    /**
     * Findet die geometrische Form mit der grössten Fläche.
     *
     * Polymorphismus: Die Methode funktioniert für JEDE Klasse, die
     * das Interface Geometrisch implementiert (Kreis, Rechteck, Dreieck, Quadrat...).
     *
     * Beispiel:
     *   Geometrisch[] formen = { new Kreis(1.0), new Rechteck(10.0, 10.0) }
     *   groessteForm(formen) → das Rechteck (Fläche 100 > 3.14)
     *
     * Tipp: Starte mit der ersten Form als aktuelle grösste Form.
     *
     * @param formen Array mit mindestens einer Form
     * @return Die Form mit der grössten Fläche
     */
    public static Geometrisch groessteForm(Geometrisch[] formen) {
        // TODO: Finde die Form mit dem grössten flaeche()-Wert
        return null;
    }

    // ============================================================
    //  AUFGABE B2 – Gesamtfläche berechnen
    // ============================================================

    /**
     * Berechnet die Gesamtfläche aller geometrischen Formen.
     *
     * Beispiel:
     *   Geometrisch[] formen = { new Kreis(1.0), new Rechteck(2.0, 3.0) }
     *   gesamtFlaeche(formen) → PI + 6.0
     *
     * @param formen Array von geometrischen Formen
     * @return Die Summe aller Flächen
     */
    public static double gesamtFlaeche(Geometrisch[] formen) {
        // TODO: Summiere die Flächen aller Formen
        return 0.0;
    }

    // ============================================================
    //  AUFGABE B3 – Ist die Form ein Kreis?
    // ============================================================

    /**
     * Prüft, ob eine geometrische Form ein Kreis ist.
     *
     * Tipp: Verwende instanceof.
     *
     * Beispiele:
     *   istKreis(new Kreis(5.0))      → true
     *   istKreis(new Rechteck(3.0, 4.0)) → false
     *
     * @param form Die zu prüfende Form
     * @return true wenn die Form ein Kreis ist
     */
    public static boolean istKreis(Geometrisch form) {
        // TODO: Prüfe mit instanceof ob form ein Kreis ist
        return false;
    }
}

