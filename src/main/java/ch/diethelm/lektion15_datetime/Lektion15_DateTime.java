package ch.diethelm.lektion15_datetime;

import java.time.*;
import java.time.format.*;
import java.time.temporal.*;
import java.util.Locale;

/**
 * ============================================================
 *  LEKTION 15 – Datum & Zeit (java.time)
 * ============================================================
 *
 *  In dieser Lektion lernst du:
 *  - LocalDate     – Datum ohne Uhrzeit (Jahr, Monat, Tag)
 *  - LocalTime     – Uhrzeit ohne Datum (Stunde, Minute, Sekunde)
 *  - LocalDateTime – Datum und Uhrzeit kombiniert
 *  - DateTimeFormatter – Formatieren und Parsen von Datum/Zeit
 *  - Period  – zeitlicher Abstand in Jahren/Monaten/Tagen
 *  - Duration – zeitlicher Abstand in Stunden/Minuten/Sekunden
 *  - Vergleichen, addieren und subtrahieren von Datum/Zeit
 *  - DayOfWeek, Month – Enums der java.time-API
 */
public class Lektion15_DateTime {

    public static void main(String[] args) {
        starten();
    }

    public static void starten() {
        System.out.println("========================================");
        System.out.println("  LEKTION 15 – Datum & Zeit (java.time)");
        System.out.println("========================================\n");

        localDateDemo();
        localTimeDemo();
        localDateTimeDemo();
        formatiererDemo();
        periodDurationDemo();
        vergleichenDemo();
        praxisDemo();
    }

    // ============================================================
    //  1. LocalDate – Datum ohne Uhrzeit
    // ============================================================

    static void localDateDemo() {
        System.out.println("--- 1. LocalDate – Datum ohne Uhrzeit ---");

        // Aktuelles Datum
        LocalDate heute = LocalDate.now();
        System.out.println("Heute:            " + heute);

        // Datum erstellen
        LocalDate geburtstag   = LocalDate.of(2000, 3, 15);
        LocalDate mitMonatsEnum = LocalDate.of(1990, Month.JULY, 4);
        System.out.println("Geburtstag:       " + geburtstag);
        System.out.println("Mit Month-Enum:   " + mitMonatsEnum);

        // Felder auslesen
        System.out.println("\nJahr:             " + heute.getYear());
        System.out.println("Monat (Enum):     " + heute.getMonth());
        System.out.println("Monat (Nummer):   " + heute.getMonthValue());
        System.out.println("Tag:              " + heute.getDayOfMonth());
        System.out.println("Wochentag:        " + heute.getDayOfWeek());
        System.out.println("Tag im Jahr:      " + heute.getDayOfYear());
        System.out.println("Schaltjahr?:      " + heute.isLeapYear());

        // Datum manipulieren (LocalDate ist IMMUTABLE – gibt neues Objekt zurück!)
        LocalDate morgen      = heute.plusDays(1);
        LocalDate naechsteWoche = heute.plusWeeks(1);
        LocalDate naechstenMonat = heute.plusMonths(1);
        LocalDate naechstesJahr = heute.plusYears(1);
        LocalDate gestern     = heute.minusDays(1);

        System.out.println("\nMorgen:           " + morgen);
        System.out.println("Nächste Woche:    " + naechsteWoche);
        System.out.println("Nächsten Monat:   " + naechstenMonat);
        System.out.println("Nächstes Jahr:    " + naechstesJahr);
        System.out.println("Gestern:          " + gestern);

        // with() – bestimmtes Feld setzen
        LocalDate erstesJanuar = heute.withDayOfYear(1);
        LocalDate letzterTag   = heute.withDayOfMonth(heute.lengthOfMonth());
        System.out.println("\n1. Januar dieses Jahres: " + erstesJanuar);
        System.out.println("Letzter Tag dieses Monats: " + letzterTag);

        // Aus String parsen
        LocalDate geparstes = LocalDate.parse("2025-12-24");   // ISO 8601 (Standard)
        System.out.println("\nGeparstes Datum:  " + geparstes);
        System.out.println();
    }

    // ============================================================
    //  2. LocalTime – Uhrzeit ohne Datum
    // ============================================================

    static void localTimeDemo() {
        System.out.println("--- 2. LocalTime – Uhrzeit ohne Datum ---");

        // Aktuelle Zeit
        LocalTime jetzt = LocalTime.now();
        System.out.println("Jetzt:            " + jetzt);

        // Zeit erstellen
        LocalTime mittagessen  = LocalTime.of(12, 30);
        LocalTime kursStart    = LocalTime.of(8, 15, 0);   // Stunde, Minute, Sekunde
        System.out.println("Mittagessen:      " + mittagessen);
        System.out.println("Kursstart:        " + kursStart);

        // Felder auslesen
        System.out.println("\nStunde:           " + jetzt.getHour());
        System.out.println("Minute:           " + jetzt.getMinute());
        System.out.println("Sekunde:          " + jetzt.getSecond());

        // Zeit manipulieren
        LocalTime eineStundeSpäter = mittagessen.plusHours(1);
        LocalTime vorher           = mittagessen.minusMinutes(30);
        System.out.println("\n+1 Stunde:        " + eineStundeSpäter);
        System.out.println("-30 Minuten:      " + vorher);

        // Sonderwerte
        System.out.println("\nMidnight:         " + LocalTime.MIDNIGHT);
        System.out.println("Noon:             " + LocalTime.NOON);

        // Aus String parsen
        LocalTime geparstes = LocalTime.parse("14:30:00");
        System.out.println("Geparstes:        " + geparstes);
        System.out.println();
    }

    // ============================================================
    //  3. LocalDateTime – Datum und Zeit kombiniert
    // ============================================================

    static void localDateTimeDemo() {
        System.out.println("--- 3. LocalDateTime – Datum + Uhrzeit ---");

        LocalDateTime jetzt = LocalDateTime.now();
        System.out.println("Jetzt:            " + jetzt);

        // Erstellen
        LocalDateTime termin = LocalDateTime.of(2026, 12, 31, 23, 59, 59);
        LocalDateTime anderer = LocalDateTime.of(
                LocalDate.of(2026, 6, 15),
                LocalTime.of(10, 0));
        System.out.println("Silvester:        " + termin);
        System.out.println("Anderer Termin:   " + anderer);

        // Konvertieren
        LocalDate nurDatum = jetzt.toLocalDate();
        LocalTime nurZeit  = jetzt.toLocalTime();
        System.out.println("\nNur Datum:        " + nurDatum);
        System.out.println("Nur Zeit:         " + nurZeit);

        // Manipulieren
        LocalDateTime inZweiStunden = jetzt.plusHours(2);
        System.out.println("+2 Stunden:       " + inZweiStunden);
        System.out.println();
    }

    // ============================================================
    //  4. DateTimeFormatter – Formatieren und Parsen
    // ============================================================

    static void formatiererDemo() {
        System.out.println("--- 4. DateTimeFormatter – Formatieren & Parsen ---");

        LocalDate datum = LocalDate.of(2026, 6, 4);
        LocalTime zeit  = LocalTime.of(14, 30, 0);
        LocalDateTime dt = LocalDateTime.of(datum, zeit);

        // Vordefinierte Formatter
        System.out.println("ISO_LOCAL_DATE:   " + datum.format(DateTimeFormatter.ISO_LOCAL_DATE));
        System.out.println("ISO_LOCAL_TIME:   " + zeit.format(DateTimeFormatter.ISO_LOCAL_TIME));

        // Eigener Formatter
        DateTimeFormatter chDatum = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        DateTimeFormatter chZeit  = DateTimeFormatter.ofPattern("HH:mm");
        DateTimeFormatter voll    = DateTimeFormatter.ofPattern("EEEE, d. MMMM yyyy 'um' HH:mm 'Uhr'",
                Locale.GERMAN);

        System.out.println("\nSchweizer Format: " + datum.format(chDatum));
        System.out.println("Uhrzeit CH:       " + zeit.format(chZeit));
        System.out.println("Vollständig:      " + dt.format(voll));

        // Wichtige Muster-Zeichen:
        System.out.println("\nWichtige Muster-Zeichen:");
        System.out.println("  yyyy = Jahr (4-stellig)    MM  = Monat (2-stellig)");
        System.out.println("  dd   = Tag  (2-stellig)    HH  = Stunde (24h)");
        System.out.println("  mm   = Minute              ss  = Sekunde");
        System.out.println("  EEEE = Wochentagname       MMMM= Monatsname");
        System.out.println("  d    = Tag (ohne führende 0) M = Monat (ohne führende 0)");

        // Parsen: String → LocalDate
        DateTimeFormatter eingabeFormat = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        LocalDate geparstes = LocalDate.parse("24.12.2025", eingabeFormat);
        System.out.println("\nGeparstes Datum:  " + geparstes + "  → ISO: " + geparstes.format(DateTimeFormatter.ISO_LOCAL_DATE));
        System.out.println();
    }

    // ============================================================
    //  5. Period und Duration
    // ============================================================

    static void periodDurationDemo() {
        System.out.println("--- 5. Period & Duration – Zeitabstände ---");

        // Period: Abstand in Jahren, Monaten, Tagen (für Datum)
        LocalDate geburtsdatum = LocalDate.of(2000, 5, 20);
        LocalDate heute        = LocalDate.of(2026, 6, 4);

        Period alter = Period.between(geburtsdatum, heute);
        System.out.println("Geburtsdatum:     " + geburtsdatum);
        System.out.println("Heute:            " + heute);
        System.out.printf ("Alter:            %d Jahre, %d Monate, %d Tage%n",
                alter.getYears(), alter.getMonths(), alter.getDays());

        // Period erstellen
        Period dreiMonate = Period.ofMonths(3);
        LocalDate inDreiMonaten = heute.plus(dreiMonate);
        System.out.println("In 3 Monaten:     " + inDreiMonaten);

        // Duration: Abstand in Stunden, Minuten, Sekunden (für Zeit)
        LocalTime start = LocalTime.of(8, 15);
        LocalTime ende  = LocalTime.of(16, 45);

        Duration arbeitszeit = Duration.between(start, ende);
        System.out.println("\nArbeitsbeginn:    " + start);
        System.out.println("Arbeitsende:      " + ende);
        System.out.printf ("Arbeitszeit:      %dh %dmin%n",
                arbeitszeit.toHours(), arbeitszeit.toMinutesPart());

        // Duration erstellen
        Duration zweistunden = Duration.ofHours(2);
        LocalTime zweiStundenSpaeter = start.plus(zweistunden);
        System.out.println("+2 Stunden:       " + zweiStundenSpaeter);

        // ChronoUnit für einfache Differenzen
        long tageDifferenz = ChronoUnit.DAYS.between(geburtsdatum, heute);
        long stundenDiff   = ChronoUnit.HOURS.between(start, ende);
        System.out.println("\nTage seit Geburt: " + tageDifferenz);
        System.out.println("Stunden Arbeit:   " + stundenDiff);
        System.out.println();
    }

    // ============================================================
    //  6. Vergleichen
    // ============================================================

    static void vergleichenDemo() {
        System.out.println("--- 6. Datum & Zeit vergleichen ---");

        LocalDate d1 = LocalDate.of(2026, 1, 1);
        LocalDate d2 = LocalDate.of(2026, 6, 4);

        System.out.println("d1 = " + d1 + "  d2 = " + d2);
        System.out.println("d1.isBefore(d2) : " + d1.isBefore(d2));
        System.out.println("d1.isAfter(d2)  : " + d1.isAfter(d2));
        System.out.println("d1.isEqual(d2)  : " + d1.isEqual(d2));
        System.out.println("d1.equals(d1)   : " + d1.equals(d1));
        System.out.println("d1.compareTo(d2): " + d1.compareTo(d2) + " (negativ = d1 früher)");
        System.out.println();
    }

    // ============================================================
    //  7. PRAXIS-BEISPIELE
    // ============================================================

    static void praxisDemo() {
        System.out.println("--- 7. Praxis-Beispiele ---");

        // Alter berechnen
        LocalDate geburtsdatum = LocalDate.of(1995, 8, 12);
        LocalDate heute = LocalDate.now();
        int alter = Period.between(geburtsdatum, heute).getYears();
        System.out.println("Geburtsdatum: " + geburtsdatum);
        System.out.println("Alter:        " + alter + " Jahre");

        // Nächsten Montag finden
        LocalDate naechsterMontag = heute.with(TemporalAdjusters.next(DayOfWeek.MONDAY));
        System.out.println("\nHeutiges Datum:   " + heute);
        System.out.println("Nächster Montag:  " + naechsterMontag);

        // Letzter Tag des Monats
        LocalDate letzterTagDesMonats = heute.with(TemporalAdjusters.lastDayOfMonth());
        System.out.println("Letzter des Monats: " + letzterTagDesMonats);

        // Prüfen ob Datum in Vergangenheit / Zukunft
        LocalDate weihnachten = LocalDate.of(heute.getYear(), 12, 25);
        String zeitpunkt = weihnachten.isAfter(heute) ? "liegt noch in der Zukunft" : "ist schon vorbei";
        System.out.println("\nWeihnachten " + weihnachten.getYear() + " " + zeitpunkt);

        // Datum formatiert ausgeben
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("EEEE, d. MMMM yyyy", Locale.GERMAN);
        System.out.println("Formatiert:       " + heute.format(fmt));

        System.out.println();
        System.out.println("✅ Lektion 15 abgeschlossen!\n");
    }
}

