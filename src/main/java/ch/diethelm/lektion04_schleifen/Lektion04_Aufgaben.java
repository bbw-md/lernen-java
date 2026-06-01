package ch.diethelm.lektion04_schleifen;

/**
 * ============================================================
 *  AUFGABEN – Lektion 04: Schleifen
 * ============================================================
 *
 *  Implementiere alle Methoden mit Schleifen (for, while, do-while).
 *  Wähle jeweils den geeignetsten Schleifentyp für die Aufgabe.
 */
public class Lektion04_Aufgaben {

    // ============================================================
    //  AUFGABE 1 – Summe aller Zahlen von 1 bis n
    // ============================================================

    /**
     * Berechnet die Summe aller ganzen Zahlen von 1 bis n (inklusiv).
     *
     * Beispiele:
     *   summeBis(5)  → 15   (1+2+3+4+5)
     *   summeBis(1)  → 1
     *   summeBis(10) → 55
     *   summeBis(0)  → 0
     *
     * Tipp: Verwende eine for-Schleife mit einem Zähler.
     *
     * @param n Die obere Grenze (n >= 0)
     * @return Die Summe 1 + 2 + ... + n
     */
    public static int summeBis(int n) {
        // TODO: Berechne die Summe mit einer for-Schleife
        return 0;
    }

    // ============================================================
    //  AUFGABE 2 – Fakultät berechnen (n!)
    // ============================================================

    /**
     * Berechnet die Fakultät einer nicht-negativen ganzen Zahl.
     *
     * Fakultät: n! = 1 × 2 × 3 × ... × n
     * Sonderfall: 0! = 1
     *
     * Beispiele:
     *   fakultaet(0)  → 1
     *   fakultaet(1)  → 1
     *   fakultaet(5)  → 120   (1×2×3×4×5)
     *   fakultaet(10) → 3628800
     *
     * Tipp: Starte mit dem Ergebnis 1 und multipliziere in einer Schleife.
     *
     * @param n Die Zahl (n >= 0)
     * @return n!
     */
    public static long fakultaet(int n) {
        // TODO: Berechne die Fakultät mit einer Schleife
        return 0L;
    }

    // ============================================================
    //  AUFGABE 3 – Ist eine Zahl eine Primzahl?
    // ============================================================

    /**
     * Prüft, ob eine Zahl eine Primzahl ist.
     *
     * Eine Primzahl ist eine natürliche Zahl > 1, die nur durch
     * 1 und sich selbst teilbar ist.
     *
     * Beispiele:
     *   istPrimzahl(2)  → true
     *   istPrimzahl(7)  → true
     *   istPrimzahl(11) → true
     *   istPrimzahl(1)  → false  (1 ist keine Primzahl)
     *   istPrimzahl(4)  → false  (4 = 2 × 2)
     *   istPrimzahl(9)  → false  (9 = 3 × 3)
     *
     * Tipp: Prüfe mit einer Schleife, ob eine Zahl im Bereich 2 bis n-1
     *       ein Teiler von n ist. Falls ja, ist n keine Primzahl.
     *       Optimierung: Es reicht, bis zur Wurzel von n zu prüfen (Math.sqrt).
     *
     * @param n Die zu prüfende Zahl
     * @return true wenn n eine Primzahl ist
     */
    public static boolean istPrimzahl(int n) {
        // TODO: Prüfe ob n eine Primzahl ist
        return false;
    }

    // ============================================================
    //  AUFGABE 4 – Fibonacci-Zahl (iterativ)
    // ============================================================

    /**
     * Berechnet die n-te Fibonacci-Zahl iterativ (mit einer Schleife).
     *
     * Die Fibonacci-Folge: 0, 1, 1, 2, 3, 5, 8, 13, 21, 34, ...
     * fib(0) = 0, fib(1) = 1, fib(n) = fib(n-1) + fib(n-2)
     *
     * Beispiele:
     *   fibonacci(0)  → 0
     *   fibonacci(1)  → 1
     *   fibonacci(6)  → 8
     *   fibonacci(10) → 55
     *
     * Tipp: Verwende zwei Variablen (vorherige und aktuelle Zahl).
     *
     * @param n Der Index in der Fibonacci-Folge (n >= 0)
     * @return Die n-te Fibonacci-Zahl
     */
    public static long fibonacci(int n) {
        // TODO: Berechne die n-te Fibonacci-Zahl iterativ
        return 0L;
    }

    // ============================================================
    //  AUFGABE 5 – Quersumme einer Zahl
    // ============================================================

    /**
     * Berechnet die Quersumme einer nicht-negativen ganzen Zahl.
     *
     * Die Quersumme ist die Summe aller Ziffern einer Zahl.
     *
     * Beispiele:
     *   querSumme(123)  → 6     (1+2+3)
     *   querSumme(9999) → 36    (9+9+9+9)
     *   querSumme(0)    → 0
     *   querSumme(100)  → 1     (1+0+0)
     *
     * Tipp: Verwende den Modulo-Operator (% 10) um die letzte Ziffer zu erhalten,
     *       und Ganzzahl-Division (/ 10) um die letzte Ziffer zu entfernen.
     *       Wiederhole dies in einer Schleife (do-while eignet sich gut!).
     *
     * @param zahl Die Zahl (>= 0)
     * @return Die Quersumme
     */
    public static int querSumme(int zahl) {
        // TODO: Berechne die Quersumme mit einer Schleife
        return 0;
    }

    // ============================================================
    //  AUFGABE 6 – Anzahl gerader Zahlen im Array
    // ============================================================

    /**
     * Zählt, wie viele Zahlen in einem Array gerade sind.
     *
     * Beispiele:
     *   anzahlGerade(new int[]{1, 2, 3, 4, 5, 6}) → 3
     *   anzahlGerade(new int[]{1, 3, 5})           → 0
     *   anzahlGerade(new int[]{2, 4, 6, 8})        → 4
     *   anzahlGerade(new int[]{})                  → 0
     *
     * @param zahlen Das Array mit Zahlen
     * @return Anzahl der geraden Zahlen im Array
     */
    public static int anzahlGerade(int[] zahlen) {
        // TODO: Zähle mit einer for-each-Schleife die geraden Zahlen
        return 0;
    }
}

