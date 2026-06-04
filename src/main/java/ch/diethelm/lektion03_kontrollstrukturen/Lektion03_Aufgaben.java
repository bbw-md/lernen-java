package ch.diethelm.lektion03_kontrollstrukturen;

/**
 * ============================================================
 *  AUFGABEN – Lektion 03: Kontrollstrukturen
 * ============================================================
 *
 *  Implementiere alle Methoden mit if/else und switch.
 *  Lies die Aufgabenbeschreibung sorgfältig und achte auf
 *  die Randfälle (z.B. ungültige Eingaben).
 */
public class Lektion03_Aufgaben {

    // ============================================================
    //  AUFGABE 1 – Notenstufe bestimmen
    // ============================================================

    /**
     * Gibt die Notenstufe basierend auf einer Punktzahl (0–100) zurück.
     *
     * Punktebereiche:
     *   90 – 100 → "Sehr gut"
     *   75 –  89 → "Gut"
     *   60 –  74 → "Genuegend"
     *   45 –  59 → "Ungenuegend"
     *    0 –  44 → "Ungenuegend (sehr schlecht)"
     *  ausserhalb  → "Ungueltige Punktzahl"
     *
     * Beispiele:
     *   noteStufe(95)  → "Sehr gut"
     *   noteStufe(80)  → "Gut"
     *   noteStufe(60)  → "Genuegend"
     *   noteStufe(50)  → "Ungenuegend"
     *   noteStufe(30)  → "Ungenuegend (sehr schlecht)"
     *   noteStufe(-1)  → "Ungueltige Punktzahl"
     *   noteStufe(101) → "Ungueltige Punktzahl"
     *
     * @param punkte Erreichte Punkte (0–100)
     * @return Die Notenstufe als Text
     */
    public static String noteStufe(int punkte) {
        // TODO: Gib die korrekte Notenstufe zurück (verwende if/else if/else)
        if  (punkte >= 90 && punkte <= 100) {
            return "Sehr gut";
        } else if (punkte >= 75 && punkte <= 89) {
            return "Gut";
        } else if (punkte >= 60 && punkte <= 74) {
            return "Genuegend";
        } else if (punkte >= 45 && punkte <= 59) {
            return "Ungenuegend";
        } else if (punkte >= 0 && punkte <= 44) {
            return "Ungenuegend (sehr schlecht)";
        } else {
            return "Ungueltige Punktzahl";
        }
    }

    // ============================================================
    //  AUFGABE 2 – Wochentag-Name
    // ============================================================

    /**
     * Gibt den deutschen Namen des Wochentags für die angegebene Zahl zurück.
     *
     * 1 = Montag, 2 = Dienstag, ..., 7 = Sonntag
     * Für ungültige Zahlen: "Ungueltig"
     *
     * Beispiele:
     *   tagName(1) → "Montag"
     *   tagName(5) → "Freitag"
     *   tagName(7) → "Sonntag"
     *   tagName(0) → "Ungueltig"
     *   tagName(8) → "Ungueltig"
     *
     * Tipp: Verwende einen switch-Ausdruck (switch ... -> ...).
     *
     * @param nummer Zahl 1–7 für den Wochentag
     * @return Der Name des Wochentags oder "Ungueltig"
     */
    public static String tagName(int nummer) {
        // TODO: Gib den Wochentagnamen zurück (switch-Ausdruck empfohlen)
            switch (nummer) {
                case 1 -> { return "Montag"; }
                case 2 -> { return "Dienstag"; }
                case 3 -> { return "Mittwoch"; }
                case 4 -> { return "Donnerstag"; }
                case 5 -> { return "Freitag"; }
                case 6 -> { return "Samstag"; }
                case 7 -> { return "Sonntag"; }
            }
        return "";
    }

    // ============================================================
    //  AUFGABE 3 – Jahreszeit bestimmen
    // ============================================================

    /**
     * Gibt die Jahreszeit für einen Monatsnamen zurück.
     *
     * Frühling: März, April, Mai
     * Sommer:   Juni, Juli, August
     * Herbst:   September, Oktober, November
     * Winter:   Dezember, Januar, Februar
     * Sonst:    "Unbekannter Monat"
     *
     * Beispiele:
     *   jahreszeit("März")     → "Fruehling"
     *   jahreszeit("Juli")     → "Sommer"
     *   jahreszeit("Oktober")  → "Herbst"
     *   jahreszeit("Dezember") → "Winter"
     *   jahreszeit("Blume")    → "Unbekannter Monat"
     *
     * Tipp: Verwende switch mit mehreren Werten pro case (case "März", "April", ...→).
     *
     * @param monat Der Monatsname (z.B. "März", "Juli")
     * @return Die Jahreszeit oder "Unbekannter Monat"
     */
    public static String jahreszeit(String monat) {
        // TODO: Gib die passende Jahreszeit zurück
        return "";
    }

    // ============================================================
    //  AUFGABE 4 – Ticketpreis berechnen
    // ============================================================

    /**
     * Berechnet den Ticketpreis für eine Veranstaltung basierend auf dem Alter.
     *
     * Preisregeln:
     *   0–5 Jahre:    kostenlos (0.0 CHF)
     *   6–17 Jahre:   Kindertarif (8.50 CHF)
     *   18–64 Jahre:  Normaltarif (18.00 CHF)
     *   65+ Jahre:    Seniorentarif (12.00 CHF)
     *   negatives Alter: -1.0 (ungültig)
     *
     * Beispiele:
     *   ticketpreis(3)  → 0.0
     *   ticketpreis(10) → 8.5
     *   ticketpreis(30) → 18.0
     *   ticketpreis(70) → 12.0
     *   ticketpreis(-1) → -1.0
     *
     * @param alter Das Alter der Person
     * @return Der Ticketpreis in CHF, oder -1.0 bei ungültigem Alter
     */
    public static double ticketpreis(int alter) {
        // TODO: Gib den korrekten Ticketpreis zurück
        return 0.0;
    }

    // ============================================================
    //  AUFGABE 5 – Ampel-Aktion
    // ============================================================

    /**
     * Gibt die Fahranweisung für eine Ampelfarbe zurück.
     *
     * Regeln:
     *   "Rot"   → "Anhalten"
     *   "Gelb"  → "Vorsicht"
     *   "Gruen" → "Fahren"
     *   sonst   → "Unbekannte Farbe"
     *
     * Beispiele:
     *   ampelAktion("Rot")    → "Anhalten"
     *   ampelAktion("Gelb")   → "Vorsicht"
     *   ampelAktion("Gruen")  → "Fahren"
     *   ampelAktion("Blau")   → "Unbekannte Farbe"
     *
     * @param farbe Die Ampelfarbe ("Rot", "Gelb" oder "Gruen")
     * @return Die Fahranweisung
     */
    public static String ampelAktion(String farbe) {
        // TODO: Gib die passende Fahranweisung zurück (switch empfohlen)
        return "";
    }

    // ============================================================
    //  AUFGABE 6 – FizzBuzz (Klassiker!)
    // ============================================================

    /**
     * Der bekannte FizzBuzz-Algorithmus.
     *
     * Regeln:
     *   - Durch 15 teilbar (durch 3 UND 5): "FizzBuzz"
     *   - Nur durch 3 teilbar:              "Fizz"
     *   - Nur durch 5 teilbar:              "Buzz"
     *   - Sonst:                            die Zahl als String
     *
     * Wichtig: Die Abfrage auf 15 muss ZUERST kommen!
     *
     * Beispiele:
     *   fizzBuzz(1)  → "1"
     *   fizzBuzz(3)  → "Fizz"
     *   fizzBuzz(5)  → "Buzz"
     *   fizzBuzz(15) → "FizzBuzz"
     *   fizzBuzz(30) → "FizzBuzz"
     *   fizzBuzz(9)  → "Fizz"
     *
     * @param zahl Die zu prüfende Zahl
     * @return "Fizz", "Buzz", "FizzBuzz" oder die Zahl als String
     */
    public static String fizzBuzz(int zahl) {
        // TODO: Implementiere den FizzBuzz-Algorithmus
        return "";
    }
}

