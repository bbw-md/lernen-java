package ch.diethelm.lektion05_arrays;

import java.util.Arrays;

/**
 * ============================================================
 *  AUFGABEN – Lektion 05: Arrays
 * ============================================================
 *
 *  Implementiere alle Methoden, die mit "TODO" markiert sind.
 *  Verwende dabei die Array-Konzepte aus Lektion 05.
 *  WICHTIG: Verwende keine fertigen Bibliotheksmethoden wie
 *  Arrays.sort() oder Collections – ausser wo ausdrücklich erlaubt.
 */
public class Lektion05_Aufgaben {

    // ============================================================
    //  AUFGABE 1 – Maximum und Minimum
    // ============================================================

    /**
     * Findet die grösste Zahl in einem int-Array.
     *
     * Beispiele:
     *   maximum(new int[]{3, 1, 7, 2, 5}) → 7
     *   maximum(new int[]{-5, -1, -3})    → -1
     *   maximum(new int[]{42})             → 42
     *
     * Tipp: Gehe davon aus, dass das Array mindestens 1 Element hat.
     *       Starte mit dem ersten Element als aktuelles Maximum.
     *
     * @param zahlen Ein Array mit mindestens einem Element
     * @return Das grösste Element im Array
     */
    public static int maximum(int[] zahlen) {
        // TODO: Finde das Maximum mit einer Schleife
        return 0;
    }

    /**
     * Findet die kleinste Zahl in einem int-Array.
     *
     * Beispiele:
     *   minimum(new int[]{3, 1, 7, 2, 5}) → 1
     *   minimum(new int[]{-5, -1, -3})    → -5
     *
     * @param zahlen Ein Array mit mindestens einem Element
     * @return Das kleinste Element im Array
     */
    public static int minimum(int[] zahlen) {
        // TODO: Finde das Minimum mit einer Schleife
        return 0;
    }

    // ============================================================
    //  AUFGABE 2 – Durchschnitt berechnen
    // ============================================================

    /**
     * Berechnet den Durchschnitt (arithmetisches Mittel) der Arrayelemente.
     *
     * Beispiele:
     *   durchschnitt(new double[]{1.0, 2.0, 3.0}) → 2.0
     *   durchschnitt(new double[]{10.0, 20.0})    → 15.0
     *   durchschnitt(new double[]{5.0})            → 5.0
     *
     * @param zahlen Ein Array mit mindestens einem Element
     * @return Der Durchschnitt aller Elemente
     */
    public static double durchschnitt(double[] zahlen) {
        // TODO: Berechne die Summe und dividiere durch die Anzahl Elemente
        return 0.0;
    }

    // ============================================================
    //  AUFGABE 3 – Array umkehren
    // ============================================================

    /**
     * Gibt ein neues Array zurück, das die Elemente in umgekehrter Reihenfolge enthält.
     * Das Original-Array darf NICHT verändert werden!
     *
     * Beispiele:
     *   umkehren(new int[]{1, 2, 3, 4, 5}) → [5, 4, 3, 2, 1]
     *   umkehren(new int[]{7, 3})           → [3, 7]
     *   umkehren(new int[]{42})             → [42]
     *
     * Tipp: Erstelle ein neues Array mit derselben Länge und fülle es
     *       von hinten nach vorne mit den Elementen des Originals.
     *
     * @param zahlen Das zu umkehrende Array
     * @return Ein neues Array mit umgekehrter Reihenfolge
     */
    public static int[] umkehren(int[] zahlen) {
        // TODO: Erstelle und gib ein umgekehrtes Array zurück
        return new int[0];
    }

    // ============================================================
    //  AUFGABE 4 – Element suchen
    // ============================================================

    /**
     * Prüft, ob ein String-Array ein bestimmtes Element enthält.
     * Die Suche unterscheidet zwischen Gross- und Kleinschreibung.
     *
     * Beispiele:
     *   enthaelt(new String[]{"Apfel", "Banane", "Kirsche"}, "Banane") → true
     *   enthaelt(new String[]{"Apfel", "Banane"}, "banane")            → false  (Gross/Klein!)
     *   enthaelt(new String[]{"Apfel"}, "Mango")                       → false
     *   enthaelt(new String[]{}, "Test")                               → false
     *
     * @param texte    Das zu durchsuchende Array
     * @param gesuchter Der gesuchte String
     * @return true wenn der String im Array enthalten ist
     */
    public static boolean enthaelt(String[] texte, String gesuchter) {
        // TODO: Durchsuche das Array und gib true zurück wenn gefunden
        return false;
    }

    // ============================================================
    //  AUFGABE 5 – Alle Elemente summieren
    // ============================================================

    /**
     * Berechnet die Summe aller Elemente in einem int-Array.
     *
     * Beispiele:
     *   summieren(new int[]{1, 2, 3, 4, 5}) → 15
     *   summieren(new int[]{-1, -2, 3})     → 0
     *   summieren(new int[]{})              → 0
     *
     * @param zahlen Das zu summierende Array
     * @return Die Summe aller Elemente (0 wenn leer)
     */
    public static int summieren(int[] zahlen) {
        // TODO: Summiere alle Elemente des Arrays
        return 0;
    }

    // ============================================================
    //  AUFGABE 6 – Zeilensumme in einer 2D-Matrix
    // ============================================================

    /**
     * Berechnet die Summe einer bestimmten Zeile in einer 2D-Matrix.
     *
     * Beispiel-Matrix:
     *   { {1, 2, 3},
     *     {4, 5, 6},
     *     {7, 8, 9} }
     *
     * Beispiele:
     *   zeilenSumme(matrix, 0) → 6    (1+2+3)
     *   zeilenSumme(matrix, 1) → 15   (4+5+6)
     *   zeilenSumme(matrix, 2) → 24   (7+8+9)
     *
     * @param matrix Das 2D-Array (Zeile x Spalte)
     * @param zeile  Der Index der Zeile (0-basiert)
     * @return Die Summe aller Elemente in der angegebenen Zeile
     */
    public static int zeilenSumme(int[][] matrix, int zeile) {
        // TODO: Summiere alle Elemente der angegebenen Zeile
        return 0;
    }
}

