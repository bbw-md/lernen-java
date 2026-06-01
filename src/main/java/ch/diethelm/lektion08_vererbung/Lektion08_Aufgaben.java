package ch.diethelm.lektion08_vererbung;

/**
 * ============================================================
 *  AUFGABEN – Lektion 08: Vererbung
 * ============================================================
 *
 *  Diese Lektion enthält zwei Aufgaben zur Vererbung:
 *
 *  AUFGABE A: Implementiere die Klasse Wellensittich
 *  ─────────────────────────────────────────────────
 *  Erstelle eine neue Datei "Wellensittich.java" im Package lektion08_vererbung.
 *  Die Klasse Wellensittich soll von Vogel erben (Vogel erbt von Tier).
 *
 *  Die Klasse soll folgendes haben:
 *    - Attribut: kannSprechen (boolean) – kann dieser Wellensittich sprechen?
 *    - Konstruktor: Wellensittich(String name, int alter, boolean kannSprechen)
 *      → Rufe den Vogel-Konstruktor via super() auf
 *    - lautGeben(): "Zwitschert!" wenn nicht sprechend, sonst "Hallo Mensch!"
 *    - sprechen(): gibt zurück ob er sprechen kann
 *    - toString(): "Wellensittich{name='Hansi', alter=3, spricht=true}"
 *
 *  AUFGABE B: Utility-Methoden mit Polymorphismus
 *  ───────────────────────────────────────────────
 *  Implementiere die statischen Methoden in dieser Klasse.
 */
public class Lektion08_Aufgaben {

    // ============================================================
    //  AUFGABE B1 – Ältestes Tier finden
    // ============================================================

    /**
     * Gibt das älteste Tier aus einem Array zurück.
     *
     * Polymorphismus: Die Methode funktioniert für JEDE Unterklasse von Tier
     * (Hund, Katze, Vogel, Wellensittich, ...).
     *
     * Beispiel:
     *   Tier[] tiere = { new Hund("Rex", 5), new Katze("Mimi", 8), new Vogel("Tweety", 2) }
     *   aeltestesTier(tiere) → Katze Mimi (Alter 8)
     *
     * Tipp: Gehe davon aus, dass das Array mindestens 1 Element hat.
     *       Starte mit dem ersten Tier und vergleiche das Alter.
     *
     * @param tiere Array mit mindestens einem Tier
     * @return Das älteste Tier (bei Gleichstand das erste gefundene)
     */
    public static Tier aeltestesTier(Tier[] tiere) {
        // TODO: Finde das Tier mit dem höchsten Alter
        return null;
    }

    // ============================================================
    //  AUFGABE B2 – Anzahl Hunde zählen
    // ============================================================

    /**
     * Zählt, wie viele Hunde in einem Tier-Array vorhanden sind.
     *
     * Tipp: Verwende den instanceof-Operator.
     *
     * Beispiel:
     *   Tier[] tiere = { new Hund("Rex", 5), new Katze("Mimi", 3), new Hund("Bello", 2) }
     *   anzahlHunde(tiere) → 2
     *
     * @param tiere Das zu durchsuchende Array
     * @return Anzahl der Hunde im Array
     */
    public static int anzahlHunde(Tier[] tiere) {
        // TODO: Zähle alle Hunde mit instanceof
        return 0;
    }

    // ============================================================
    //  AUFGABE B3 – Alle Tiere laut geben lassen
    // ============================================================

    /**
     * Lässt alle Tiere in einem Array nacheinander einen Laut ausgeben
     * und gibt den Namen des Tieres vor jedem Laut aus.
     *
     * Dieses Beispiel zeigt Polymorphismus: jedes Tier verhält sich
     * anders bei lautGeben(), obwohl wir nur den Tier-Typ kennen.
     *
     * Erwartete Ausgabe (Beispiel):
     *   Rex: Wuff! Wuff!
     *   Mimi: Miau!
     *   Tweety: Piep!
     *
     * @param tiere Die Tiere, die einen Laut geben sollen
     */
    public static void alleGebeLaut(Tier[] tiere) {
        // TODO: Gib für jedes Tier Name aus und rufe lautGeben() auf
    }
}

