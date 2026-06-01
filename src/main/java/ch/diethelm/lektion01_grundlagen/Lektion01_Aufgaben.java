package ch.diethelm.lektion01_grundlagen;

/**
 * ============================================================
 *  AUFGABEN – Lektion 01: Variablen & Datentypen
 * ============================================================
 *
 *  Implementiere alle Methoden, die mit "TODO" markiert sind.
 *  Lies die Aufgabenbeschreibung (Javadoc) sorgfältig durch.
 *  Die Tests in Lektion01Test prüfen deine Lösungen automatisch.
 *
 *  Tipp: Starte die Tests mit: mvn test
 */
public class Lektion01_Aufgaben {

    // ============================================================
    //  AUFGABE 1 – Kreisfläche berechnen
    // ============================================================

    /**
     * Berechnet die Fläche eines Kreises mit dem gegebenen Radius.
     *
     * Formel: A = π × r²
     * Tipp:   Math.PI enthält den Wert von Pi (3.14159...)
     *
     * Beispiele:
     *   kreisflaeche(1.0) → 3.14159...
     *   kreisflaeche(5.0) → 78.5398...
     *   kreisflaeche(0.0) → 0.0
     *
     * @param radius Der Radius des Kreises (>= 0)
     * @return Die Fläche des Kreises
     */
    public static double kreisflaeche(double radius) {

        return Math.PI *   Math.pow(radius, 2);

    }

    // ============================================================
    //  AUFGABE 2 – Temperatur umrechnen
    // ============================================================

    /**
     * Rechnet eine Temperatur von Celsius in Fahrenheit um.
     *
     * Formel: F = (C × 9.0/5.0) + 32
     *
     * Beispiele:
     *   celsiusZuFahrenheit(0.0)   → 32.0
     *   celsiusZuFahrenheit(100.0) → 212.0
     *   celsiusZuFahrenheit(37.0)  → 98.6
     *
     * @param celsius Temperatur in Grad Celsius
     * @return Temperatur in Grad Fahrenheit
     */
    public static double celsiusZuFahrenheit(double celsius) {
        return (celsius * 9.0/5.0) + 32;
    }

    // ============================================================
    //  AUFGABE 3 – Absoluter Wert (ohne Math.abs)
    // ============================================================

    /**
     * Gibt den absoluten Wert (Betrag) einer ganzen Zahl zurück,
     * OHNE die Methode Math.abs() zu verwenden.
     *
     * Beispiele:
     *   absoluterWert(5)  → 5
     *   absoluterWert(-5) → 5
     *   absoluterWert(0)  → 0
     *
     * Tipp: Verwende eine if-Bedingung.
     *
     * @param zahl Eine beliebige ganze Zahl
     * @return Der Betrag der Zahl (>= 0)
     */
    public static int absoluterWert(int zahl) {
        // TODO: Gib den absoluten Wert zurück (keine Math.abs-Verwendung! verwende den ? operator)
            return zahl < 0 ? -zahl : zahl;
            // Alternative mit if-else:
            /*
            if (zahl < 0) {
                return -zahl;
            } else {
                return zahl;
            }
            */

    }

    // ============================================================
    //  AUFGABE 4 – Zeichen zu ASCII-Wert
    // ============================================================

    /**
     * Gibt den ASCII/Unicode-Zahlenwert eines Zeichens zurück.
     *
     * In Java kann ein char direkt in einen int umgewandelt werden (implizites Casting).
     *
     * Beispiele:
     *   charZuAscii('A') → 65
     *   charZuAscii('a') → 97
     *   charZuAscii('0') → 48
     *
     * @param zeichen Das zu konvertierende Zeichen
     * @return Der numerische Unicode-Wert des Zeichens
     */
    public static int charZuAscii(char zeichen) {
        return (int) zeichen;
    }

    // ============================================================
    //  AUFGABE 5 – Ist die Zahl eine Ganzzahl?
    // ============================================================

    /**
     * Prüft, ob ein double-Wert eine exakte Ganzzahl ist
     * (d.h. keine Nachkommastellen hat).
     *
     * Beispiele:
     *   istGanzzahl(5.0)   → true
     *   istGanzzahl(5.5)   → false
     *   istGanzzahl(-3.0)  → true
     *   istGanzzahl(0.001) → false
     *
     * Tipp: Modulo-Operator: wert % 1 == 0
     *
     * @param wert Der zu prüfende Wert
     * @return true wenn der Wert eine Ganzzahl ist, sonst false
     */
    public static boolean istGanzzahl(double wert) {
        // TODO: Gib true zurück, wenn der Wert keine Nachkommastellen hat
        return wert % 1 == 0;
    }

    // ============================================================
    //  AUFGABE 6 – Rechteck: Fläche und Umfang
    // ============================================================

    /**
     * Berechnet die Fläche eines Rechtecks.
     *
     * Formel: A = breite × hoehe
     *
     * Beispiele:
     *   rechteckFlaeche(4.0, 5.0) → 20.0
     *   rechteckFlaeche(3.0, 3.0) → 9.0
     *
     * @param breite Die Breite des Rechtecks
     * @param hoehe  Die Höhe des Rechtecks
     * @return Die Fläche des Rechtecks
     */
    public static double rechteckFlaeche(double breite, double hoehe) {
        // TODO: Berechne und gib die Fläche zurück
        return breite * hoehe;
    }

    /**
     * Berechnet den Umfang eines Rechtecks.
     *
     * Formel: U = 2 × (breite + hoehe)
     *
     * Beispiele:
     *   rechteckUmfang(4.0, 5.0) → 18.0
     *   rechteckUmfang(3.0, 3.0) → 12.0
     *
     * @param breite Die Breite des Rechtecks
     * @param hoehe  Die Höhe des Rechtecks
     * @return Der Umfang des Rechtecks
     */
    public static double rechteckUmfang(double breite, double hoehe) {
        // TODO: Berechne und gib den Umfang zurück
        return 2* (breite + hoehe);
    }
}

