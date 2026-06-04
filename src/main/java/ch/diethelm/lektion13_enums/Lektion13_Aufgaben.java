package ch.diethelm.lektion13_enums;

/**
 * ============================================================
 *  AUFGABEN – Lektion 13: Enums
 * ============================================================
 *
 *  Implementiere alle Methoden korrekt.
 *  Verwende die Enums, die in dieser Datei definiert sind.
 */
public class Lektion13_Aufgaben {

    // ============================================================
    //  ENUMS FÜR DIE AUFGABEN
    // ============================================================

    public enum Wochentag {
        MONTAG, DIENSTAG, MITTWOCH, DONNERSTAG, FREITAG, SAMSTAG, SONNTAG
    }

    public enum Ampelfarbe {
        ROT, GELB, GRUEN
    }

    public enum Prioritaet {
        NIEDRIG(1), MITTEL(5), HOCH(10), KRITISCH(100);

        private final int wert;
        Prioritaet(int wert) { this.wert = wert; }
        public int getWert() { return wert; }
    }

    public enum Himmelsrichtung {
        NORD(0), OST(90), SUED(180), WEST(270);

        private final int grad;
        Himmelsrichtung(int grad) { this.grad = grad; }
        public int getGrad() { return grad; }
    }

    // ============================================================
    //  AUFGABE 1 – Ist es ein Arbeitstag?
    // ============================================================

    /**
     * Gibt zurück, ob der übergebene Wochentag ein Arbeitstag ist.
     * Arbeitstage sind Montag bis Freitag.
     * Samstag und Sonntag sind KEINE Arbeitstage.
     *
     * Beispiele:
     *   istArbeitstag(MONTAG)   → true
     *   istArbeitstag(FREITAG)  → true
     *   istArbeitstag(SAMSTAG)  → false
     *   istArbeitstag(SONNTAG)  → false
     *
     * Tipp: Verwende ordinal() – Montag hat ordinal 0, Freitag hat ordinal 4.
     *       Oder vergleiche mit == für SAMSTAG und SONNTAG.
     *
     * @param tag Der zu prüfende Wochentag
     * @return true wenn Montag–Freitag
     */
    public static boolean istArbeitstag(Wochentag tag) {
        // TODO: Prüfe ob es ein Arbeitstag ist
        return false;
    }

    // ============================================================
    //  AUFGABE 2 – Nächster Wochentag
    // ============================================================

    /**
     * Gibt den nächsten Wochentag zurück.
     * Nach SONNTAG kommt wieder MONTAG (zyklisch).
     *
     * Beispiele:
     *   naechsterTag(MONTAG)   → DIENSTAG
     *   naechsterTag(FREITAG)  → SAMSTAG
     *   naechsterTag(SONNTAG)  → MONTAG
     *
     * Tipp: Verwende values() und ordinal().
     *       Nächster Index = (aktueller ordinal + 1) % 7
     *
     * @param tag Der aktuelle Wochentag
     * @return Der nächste Wochentag
     */
    public static Wochentag naechsterTag(Wochentag tag) {
        // TODO: Berechne den nächsten Wochentag
        return null;
    }

    // ============================================================
    //  AUFGABE 3 – Ampel-Anweisung
    // ============================================================

    /**
     * Gibt die Fahranweisung für eine Ampelfarbe zurück.
     *
     * ROT   → "Stopp"
     * GELB  → "Achtung"
     * GRUEN → "Fahren"
     *
     * Tipp: Verwende einen switch-Ausdruck (switch(ampel) { case ROT -> ... }).
     *
     * @param ampel Die aktuelle Ampelfarbe
     * @return Die passende Fahranweisung als String
     */
    public static String ampelAnweisung(Ampelfarbe ampel) {
        // TODO: Gib die Anweisung per switch zurück
        return "";
    }

    // ============================================================
    //  AUFGABE 4 – Prioritätswert
    // ============================================================

    /**
     * Gibt den numerischen Wert einer Priorität zurück.
     *
     * NIEDRIG  → 1
     * MITTEL   → 5
     * HOCH     → 10
     * KRITISCH → 100
     *
     * Beispiele:
     *   prioritaetWert(NIEDRIG)  → 1
     *   prioritaetWert(KRITISCH) → 100
     *
     * Tipp: Verwende die Methode getWert() des Enums.
     *
     * @param p Die Priorität
     * @return Der numerische Wert
     */
    public static int prioritaetWert(Prioritaet p) {
        // TODO: Gib den Wert der Priorität zurück
        return 0;
    }

    // ============================================================
    //  AUFGABE 5 – Himmelsrichtung in Grad
    // ============================================================

    /**
     * Gibt die Gradzahl einer Himmelsrichtung zurück.
     *
     * NORD → 0
     * OST  → 90
     * SUED → 180
     * WEST → 270
     *
     * @param richtung Die Himmelsrichtung
     * @return Die Gradzahl
     */
    public static int himmelsrichtungGrad(Himmelsrichtung richtung) {
        // TODO: Gib den Grad der Himmelsrichtung zurück
        return -1;
    }

    // ============================================================
    //  AUFGABE 6 – Wochentag aus Zahl
    // ============================================================

    /**
     * Gibt den Wochentag für eine gegebene Zahl zurück.
     * 1 = MONTAG, 2 = DIENSTAG, ..., 7 = SONNTAG
     *
     * Bei einer ungültigen Zahl (< 1 oder > 7) wird null zurückgegeben.
     *
     * Beispiele:
     *   tagAusZahl(1) → MONTAG
     *   tagAusZahl(5) → FREITAG
     *   tagAusZahl(7) → SONNTAG
     *   tagAusZahl(8) → null
     *   tagAusZahl(0) → null
     *
     * Tipp: Verwende Wochentag.values()[zahl - 1]
     *       Prüfe vorher, ob zahl im gültigen Bereich liegt.
     *
     * @param zahl Die Tagesnummer (1–7)
     * @return Der entsprechende Wochentag oder null bei ungültiger Zahl
     */
    public static Wochentag tagAusZahl(int zahl) {
        // TODO: Gib den passenden Wochentag zurück
        return null;
    }
}

