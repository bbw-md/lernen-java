package ch.diethelm.lektion07_oop;

/**
 * ============================================================
 *  AUFGABE – Lektion 07: Bankkonto (OOP-Grundlagen)
 * ============================================================
 *
 *  Implementiere die Klasse Bankkonto vollständig.
 *  Beachte dabei alle OOP-Prinzipien:
 *    - Kapselung: Attribute sind private
 *    - Validierung in Setter-Methoden
 *    - Sinnvolle Konstruktoren
 *    - toString() überschreiben
 *
 *  Das Bankkonto soll folgendes können:
 *    - Geld einzahlen (nur positive Beträge erlaubt)
 *    - Geld abheben (nicht mehr als das Guthaben)
 *    - Kontostand abfragen
 *    - Kontoinhaber und IBAN abfragen
 */
public class Bankkonto {

    // TODO: Deklariere folgende private Attribute:
    //   - iban      (String)  – unveränderlich nach Erstellung (final)
    //   - inhaber   (String)
    //   - guthaben  (double)  – Kontostand, anfangs 0.0

    // ============================================================
    //  KONSTRUKTOR
    // ============================================================

    /**
     * Erstellt ein neues Bankkonto.
     *
     * @param iban    Die IBAN des Kontos (z.B. "CH93-0076-2011-6238-5295-7")
     * @param inhaber Der Name des Kontoinhabers
     */
    public Bankkonto(String iban, String inhaber) {
        // TODO: Weise die Parameter den Attributen zu.
        //       Der Anfangskontostand ist 0.0.
    }

    // ============================================================
    //  METHODEN
    // ============================================================

    /**
     * Zahlt einen Betrag auf das Konto ein.
     *
     * Regeln:
     *   - Nur positive Beträge dürfen eingezahlt werden (betrag > 0)
     *   - Bei ungültigem Betrag: nichts tun (keine Exception)
     *
     * Beispiel:
     *   einzahlen(500.0)  → guthaben erhöht sich um 500.0
     *   einzahlen(-10.0)  → wird ignoriert
     *   einzahlen(0.0)    → wird ignoriert
     *
     * @param betrag Der einzuzahlende Betrag (muss > 0 sein)
     */
    public void einzahlen(double betrag) {
        // TODO: Erhöhe das Guthaben, wenn der Betrag gültig ist
    }

    /**
     * Hebt einen Betrag vom Konto ab.
     *
     * Regeln:
     *   - Nur positive Beträge dürfen abgehoben werden (betrag > 0)
     *   - Es darf nicht mehr abgehoben werden als das aktuelle Guthaben
     *   - Bei ungültigem Betrag oder unzureichendem Guthaben: nichts tun
     *
     * Gibt an, ob die Abhebung erfolgreich war.
     *
     * Beispiel:
     *   abheben(200.0) bei Guthaben 500.0  → true,  Guthaben = 300.0
     *   abheben(600.0) bei Guthaben 500.0  → false, Guthaben bleibt 500.0
     *   abheben(-50.0)                     → false
     *
     * @param betrag Der abzuhebende Betrag (muss > 0 sein)
     * @return true wenn die Abhebung erfolgreich war, sonst false
     */
    public boolean abheben(double betrag) {
        // TODO: Reduziere das Guthaben wenn möglich und gib den Erfolg zurück
        return false;
    }

    // ============================================================
    //  GETTER
    // ============================================================

    /** @return Die IBAN des Kontos */
    public String getIban() {
        // TODO: Gib die IBAN zurück
        return null;
    }

    /** @return Der Name des Kontoinhabers */
    public String getInhaber() {
        // TODO: Gib den Inhaber zurück
        return null;
    }

    /** @return Das aktuelle Guthaben */
    public double getGuthaben() {
        // TODO: Gib das Guthaben zurück
        return 0.0;
    }

    // ============================================================
    //  TOSTRING
    // ============================================================

    /**
     * Gibt eine lesbare Darstellung des Bankkontos zurück.
     *
     * Format: "Bankkonto{iban='CH93-...', inhaber='Max Muster', guthaben=1000.00}"
     *
     * Tipp: Verwende String.format("%.2f", guthaben) für zwei Dezimalstellen.
     */
    @Override
    public String toString() {
        // TODO: Gib eine sinnvolle String-Darstellung zurück
        return "";
    }
}

