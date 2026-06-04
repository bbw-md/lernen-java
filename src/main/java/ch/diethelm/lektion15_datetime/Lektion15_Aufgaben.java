package ch.diethelm.lektion15_datetime;

import java.time.*;
import java.time.format.*;
import java.time.temporal.*;
import java.util.Locale;

/**
 * ============================================================
 *  AUFGABEN – Lektion 15: Datum & Zeit (java.time)
 * ============================================================
 *
 *  Implementiere alle Methoden korrekt.
 *  Verwende ausschliesslich die java.time-API (kein java.util.Date!).
 */
public class Lektion15_Aufgaben {

    // ============================================================
    //  AUFGABE 1 – Alter berechnen
    // ============================================================

    /**
     * Berechnet das Alter einer Person in vollen Jahren.
     *
     * Beispiele (angenommen: heute = 2026-06-04):
     *   alter(LocalDate.of(2000, 1, 1))  → 26  (Geburtstag war schon)
     *   alter(LocalDate.of(2000, 12, 1)) → 25  (Geburtstag noch nicht)
     *   alter(LocalDate.of(2006, 6, 4))  → 20  (heute ist Geburtstag)
     *
     * Tipp: Verwende Period.between(geburtsdatum, LocalDate.now()).getYears()
     *
     * @param geburtsdatum Das Geburtsdatum der Person
     * @return Das Alter in vollen Jahren
     */
    public static int alter(LocalDate geburtsdatum) {
        // TODO: Berechne das Alter mit Period.between()
        return 0;
    }

    // ============================================================
    //  AUFGABE 2 – Datum formatieren (Schweizer Format)
    // ============================================================

    /**
     * Formatiert ein LocalDate im Schweizer Format: "dd.MM.yyyy"
     *
     * Beispiele:
     *   formatieren(LocalDate.of(2026, 6, 4))   → "04.06.2026"
     *   formatieren(LocalDate.of(2000, 1, 15))  → "15.01.2000"
     *   formatieren(LocalDate.of(1999, 12, 31)) → "31.12.1999"
     *
     * Tipp: DateTimeFormatter.ofPattern("dd.MM.yyyy")
     *
     * @param datum Das zu formatierende Datum
     * @return Das Datum als String im Format "dd.MM.yyyy"
     */
    public static String formatieren(LocalDate datum) {
        // TODO: Formatiere das Datum mit DateTimeFormatter
        return "";
    }

    // ============================================================
    //  AUFGABE 3 – Datum parsen (Schweizer Format → LocalDate)
    // ============================================================

    /**
     * Wandelt einen Datumsstring im Format "dd.MM.yyyy" in ein LocalDate um.
     *
     * Beispiele:
     *   parsen("04.06.2026")  → LocalDate.of(2026, 6, 4)
     *   parsen("01.01.2000")  → LocalDate.of(2000, 1, 1)
     *
     * Tipp: LocalDate.parse(text, DateTimeFormatter.ofPattern("dd.MM.yyyy"))
     *
     * @param datumText Datum als String im Format "dd.MM.yyyy"
     * @return Das entsprechende LocalDate-Objekt
     */
    public static LocalDate parsen(String datumText) {
        // TODO: Parse den String mit DateTimeFormatter
        return null;
    }

    // ============================================================
    //  AUFGABE 4 – Tage bis Datum berechnen
    // ============================================================

    /**
     * Berechnet, wie viele Tage von heute bis zum Zieldatum vergehen.
     *
     * Ist das Zieldatum in der Vergangenheit, wird eine negative Zahl zurückgegeben.
     * Ist das Zieldatum heute, wird 0 zurückgegeben.
     *
     * Beispiele (angenommen: heute = 2026-06-04):
     *   tageBis(LocalDate.of(2026, 6, 11)) → 7
     *   tageBis(LocalDate.of(2026, 6, 4))  → 0
     *   tageBis(LocalDate.of(2026, 5, 31)) → -4
     *
     * Tipp: ChronoUnit.DAYS.between(LocalDate.now(), ziel)
     *
     * @param ziel Das Zieldatum
     * @return Anzahl der Tage bis zum Zieldatum (negativ = Vergangenheit)
     */
    public static long tageBis(LocalDate ziel) {
        // TODO: Berechne die Tage mit ChronoUnit.DAYS.between()
        return 0;
    }

    // ============================================================
    //  AUFGABE 5 – Nächsten Wochentag finden
    // ============================================================

    /**
     * Gibt das Datum des nächsten Vorkommens des angegebenen Wochentags zurück.
     * Ist das Datum HEUTE bereits dieser Wochentag, wird der NÄCHSTE (in 7 Tagen) gesucht.
     *
     * Beispiele (angenommen: heute = 2026-06-04, Donnerstag):
     *   naechsterWochentag(DayOfWeek.FRIDAY)   → 2026-06-05  (morgen)
     *   naechsterWochentag(DayOfWeek.MONDAY)   → 2026-06-08
     *   naechsterWochentag(DayOfWeek.THURSDAY) → 2026-06-11  (nicht heute, sondern nächsten Do)
     *
     * Tipp: TemporalAdjusters.next(wochentag)
     *       Dieser Adjuster gibt immer den NÄCHSTEN Tag zurück (nicht den heutigen).
     *
     * @param wochentag Der gesuchte Wochentag
     * @return Das Datum des nächsten Vorkommens dieses Wochentags
     */
    public static LocalDate naechsterWochentag(DayOfWeek wochentag) {
        // TODO: Verwende TemporalAdjusters.next(wochentag)
        return null;
    }

    // ============================================================
    //  AUFGABE 6 – Ist Schaltjahr?
    // ============================================================

    /**
     * Prüft, ob ein gegebenes Jahr ein Schaltjahr ist.
     *
     * Schaltjahr-Regeln:
     *   - Durch 4 teilbar → Schaltjahr
     *   - Ausnahme: durch 100 teilbar → kein Schaltjahr
     *   - Ausnahme der Ausnahme: durch 400 teilbar → doch Schaltjahr
     *
     * Beispiele:
     *   istSchaltjahr(2000) → true   (durch 400 teilbar)
     *   istSchaltjahr(1900) → false  (durch 100, nicht 400)
     *   istSchaltjahr(2024) → true   (durch 4, nicht 100)
     *   istSchaltjahr(2023) → false  (nicht durch 4)
     *
     * Tipp: LocalDate.of(jahr, 1, 1).isLeapYear()
     *       – oder die Logik selbst implementieren.
     *
     * @param jahr Das zu prüfende Jahr
     * @return true wenn es ein Schaltjahr ist
     */
    public static boolean istSchaltjahr(int jahr) {
        // TODO: Prüfe ob das Jahr ein Schaltjahr ist
        return false;
    }
}

