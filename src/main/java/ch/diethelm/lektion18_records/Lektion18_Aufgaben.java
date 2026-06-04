package ch.diethelm.lektion18_records;

/**
 * ============================================================
 *  AUFGABEN – Lektion 18: Records & Pattern Matching
 * ============================================================
 *
 *  Implementiere alle Records und Methoden korrekt.
 *  Nutze Records für Datenklassen und Pattern Matching für Typabfragen.
 *
 *  HINWEIS: Die Record-Skelette sind bereits deklariert, damit der
 *           Code kompiliert. Du musst die TODO-Teile ausfüllen.
 */
public class Lektion18_Aufgaben {

    // ============================================================
    //  AUFGABE 1 – Record: Punkt mit Distanz-Methode
    // ============================================================

    /**
     * Implementiere die Methode distanzZu(Punkt anderer):
     *   Euklidische Distanz: sqrt((x2-x1)^2 + (y2-y1)^2)
     *
     * Beispiele:
     *   new Punkt(0, 0).distanzZu(new Punkt(3, 4)) → 5.0
     *   new Punkt(1, 1).distanzZu(new Punkt(1, 1)) → 0.0
     *
     * Tipp: Math.sqrt() und (zahl * zahl) für das Quadrat.
     */
    record Punkt(double x, double y) {
        public double distanzZu(Punkt anderer) {
            // TODO: Berechne die euklidische Distanz
            return 0.0;
        }
    }

    // ============================================================
    //  AUFGABE 2 – Record: Produkt mit Gesamtpreis und Validierung
    // ============================================================

    /**
     * Implementiere:
     *  a) Compact Constructor mit Validierung:
     *     - preis > 0  → sonst: throw new IllegalArgumentException("Preis muss positiv sein")
     *     - anzahl >= 0 → sonst: throw new IllegalArgumentException("Anzahl muss >= 0 sein")
     *  b) gesamtpreis() → preis * anzahl
     *
     * Beispiele:
     *   new Produkt("Apfel", 0.90, 5).gesamtpreis()  → 4.5
     *   new Produkt("X", -1.0, 1) → IllegalArgumentException
     */
    record Produkt(String name, double preis, int anzahl) {
        // TODO a): Compact Constructor einfügen:
        //   Produkt {
        //       if (preis <= 0) throw new IllegalArgumentException("Preis muss positiv sein");
        //       if (anzahl < 0) throw new IllegalArgumentException("Anzahl muss >= 0 sein");
        //   }

        public double gesamtpreis() {
            // TODO b): Gib preis * anzahl zurück
            return 0.0;
        }
    }

    // ============================================================
    //  AUFGABE 3 – instanceof Pattern Matching
    // ============================================================

    /**
     * Gibt eine Beschreibung des Objekts zurück (KEIN explizites Casting!).
     *
     *   null      → "Null"
     *   String s  → "Text: " + s + " (Länge: " + s.length() + ")"
     *   Integer i → "Ganzzahl: " + i
     *   Double d  → "Kommazahl: " + d
     *   Boolean b → "Wahrheitswert: " + b
     *   Sonst     → "Unbekannt: " + obj.getClass().getSimpleName()
     *
     * Tipp: if (obj instanceof String s) { ... s.length() ... }
     */
    public static String typenBeschreibung(Object obj) {
        // TODO: instanceof Pattern Matching
        return "";
    }

    // ============================================================
    //  AUFGABE 4 – Sealed Interface: Fläche berechnen
    // ============================================================

    public sealed interface Form permits Aufgaben_Kreis, Aufgaben_Rechteck, Aufgaben_Quadrat {}
    public record Aufgaben_Kreis(double radius)                  implements Form {}
    public record Aufgaben_Rechteck(double breite, double hoehe) implements Form {}
    public record Aufgaben_Quadrat(double seite)                 implements Form {}

    /**
     * Berechnet die Fläche mit switch Pattern Matching.
     *   Kreis:    Math.PI * radius * radius
     *   Rechteck: breite * hoehe
     *   Quadrat:  seite * seite
     *
     * Tipp: switch (form) { case Aufgaben_Kreis k -> Math.PI * k.radius() * k.radius(); ... }
     */
    public static double flaecheBerechnen(Form form) {
        // TODO: switch Pattern Matching
        return 0.0;
    }

    // ============================================================
    //  AUFGABE 5 – Record: Adresse mit formatierter Ausgabe
    // ============================================================

    /**
     * Implementiere formatiert() → "strasse hausnummer\nplz ort"
     *
     * Beispiel:
     *   new Adresse("Bahnhofstrasse", "1", "8001", "Zürich").formatiert()
     *     → "Bahnhofstrasse 1\n8001 Zürich"
     */
    record Adresse(String strasse, String hausnummer, String plz, String ort) {
        public String formatiert() {
            // TODO: Rückgabe im Format "strasse hausnummer\nplz ort"
            return "";
        }
    }

    // ============================================================
    //  AUFGABE 6 – switch Pattern Matching mit when-Bedingungen
    // ============================================================

    /**
     * Klassifiziert ein Objekt mit switch Pattern Matching und when.
     *
     *   null                      → "kein Wert"
     *   Integer i, when i < 0    → "negative Ganzzahl"
     *   Integer i, when i == 0   → "null"
     *   Integer i                → "positive Ganzzahl"
     *   Double d, when d < 0.0  → "negative Kommazahl"
     *   Double d                 → "positive Kommazahl"
     *   default                  → "keine Zahl"
     *
     * Tipp: switch (obj) { case null -> ...; case Integer i when i < 0 -> ...; }
     */
    public static String klassifizieren(Object obj) {
        // TODO: switch Pattern Matching mit when-Bedingungen
        return "";
    }
}
