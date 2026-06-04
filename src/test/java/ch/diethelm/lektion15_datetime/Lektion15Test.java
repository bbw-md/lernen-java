package ch.diethelm.lektion15_datetime;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Lektion 15 – Datum & Zeit (java.time)")
class Lektion15Test {

    // ============================================================
    //  Tests für Aufgabe 1: alter
    // ============================================================

    @Test
    @DisplayName("A1: Alter – Geburtstag bereits in diesem Jahr")
    void alter_geburtstagVorbei() {
        // Wähle ein Geburtsdatum, das sicher vor dem heutigen Tag liegt
        LocalDate geburtsdatum = LocalDate.now().minusYears(26).minusDays(10);
        assertEquals(26, Lektion15_Aufgaben.alter(geburtsdatum));
    }

    @Test
    @DisplayName("A1: Alter – Geburtstag noch nicht in diesem Jahr")
    void alter_geburtstagNochNicht() {
        LocalDate geburtsdatum = LocalDate.now().minusYears(26).plusDays(10);
        assertEquals(25, Lektion15_Aufgaben.alter(geburtsdatum));
    }

    @Test
    @DisplayName("A1: Alter – heute ist Geburtstag")
    void alter_heuteGeburtstag() {
        LocalDate geburtsdatum = LocalDate.now().minusYears(20);
        assertEquals(20, Lektion15_Aufgaben.alter(geburtsdatum));
    }

    @Test
    @DisplayName("A1: Alter – festes Datum (1990-01-01, sicher vor heute)")
    void alter_festesDatum() {
        LocalDate geburtsdatum = LocalDate.of(1990, 1, 1);
        int erwartetesAlter = Period.between(geburtsdatum, LocalDate.now()).getYears();
        assertEquals(erwartetesAlter, Lektion15_Aufgaben.alter(geburtsdatum));
    }

    // ============================================================
    //  Tests für Aufgabe 2: formatieren
    // ============================================================

    @Test
    @DisplayName("A2: Formatieren – 2026-06-04 → '04.06.2026'")
    void formatieren_normal() {
        assertEquals("04.06.2026",
                Lektion15_Aufgaben.formatieren(LocalDate.of(2026, 6, 4)));
    }

    @Test
    @DisplayName("A2: Formatieren – führende Nullen bei Tag und Monat")
    void formatieren_fuehrendeNullen() {
        assertEquals("01.01.2000",
                Lektion15_Aufgaben.formatieren(LocalDate.of(2000, 1, 1)));
    }

    @Test
    @DisplayName("A2: Formatieren – letzter Tag des Jahres")
    void formatieren_jahresende() {
        assertEquals("31.12.1999",
                Lektion15_Aufgaben.formatieren(LocalDate.of(1999, 12, 31)));
    }

    // ============================================================
    //  Tests für Aufgabe 3: parsen
    // ============================================================

    @Test
    @DisplayName("A3: Parsen – '04.06.2026' → 2026-06-04")
    void parsen_normal() {
        assertEquals(LocalDate.of(2026, 6, 4),
                Lektion15_Aufgaben.parsen("04.06.2026"));
    }

    @Test
    @DisplayName("A3: Parsen – '01.01.2000' → 2000-01-01")
    void parsen_jahrtausend() {
        assertEquals(LocalDate.of(2000, 1, 1),
                Lektion15_Aufgaben.parsen("01.01.2000"));
    }

    @Test
    @DisplayName("A3: Parsen – Weihnachten")
    void parsen_weihnachten() {
        assertEquals(LocalDate.of(2025, 12, 24),
                Lektion15_Aufgaben.parsen("24.12.2025"));
    }

    // ============================================================
    //  Tests für Aufgabe 4: tageBis
    // ============================================================

    @Test
    @DisplayName("A4: Tage bis – Datum in 7 Tagen → 7")
    void tageBis_zukunft() {
        LocalDate inSiebenTagen = LocalDate.now().plusDays(7);
        assertEquals(7L, Lektion15_Aufgaben.tageBis(inSiebenTagen));
    }

    @Test
    @DisplayName("A4: Tage bis – heute → 0")
    void tageBis_heute() {
        assertEquals(0L, Lektion15_Aufgaben.tageBis(LocalDate.now()));
    }

    @Test
    @DisplayName("A4: Tage bis – Datum vor 3 Tagen → -3")
    void tageBis_vergangenheit() {
        LocalDate vorDreiTagen = LocalDate.now().minusDays(3);
        assertEquals(-3L, Lektion15_Aufgaben.tageBis(vorDreiTagen));
    }

    // ============================================================
    //  Tests für Aufgabe 5: naechsterWochentag
    // ============================================================

    @Test
    @DisplayName("A5: Nächster Wochentag – liegt in der Zukunft")
    void naechsterWochentag_zukunft() {
        LocalDate ergebnis = Lektion15_Aufgaben.naechsterWochentag(DayOfWeek.MONDAY);
        assertNotNull(ergebnis);
        assertEquals(DayOfWeek.MONDAY, ergebnis.getDayOfWeek(),
                "Das Ergebnis muss ein Montag sein");
        assertTrue(ergebnis.isAfter(LocalDate.now()),
                "Das Ergebnis muss in der Zukunft liegen");
    }

    @Test
    @DisplayName("A5: Nächster Wochentag – max. 7 Tage entfernt")
    void naechsterWochentag_abstand() {
        // Egal welcher Tag: der nächste liegt maximal 7 Tage entfernt
        for (DayOfWeek tag : DayOfWeek.values()) {
            LocalDate naechster = Lektion15_Aufgaben.naechsterWochentag(tag);
            long tage = java.time.temporal.ChronoUnit.DAYS.between(LocalDate.now(), naechster);
            assertTrue(tage >= 1 && tage <= 7,
                    "Nächster " + tag + " muss 1–7 Tage entfernt sein, war: " + tage);
        }
    }

    // ============================================================
    //  Tests für Aufgabe 6: istSchaltjahr
    // ============================================================

    @Test
    @DisplayName("A6: Schaltjahr – 2024 ist Schaltjahr (durch 4 teilbar)")
    void schaltjahr_2024() {
        assertTrue(Lektion15_Aufgaben.istSchaltjahr(2024));
    }

    @Test
    @DisplayName("A6: Schaltjahr – 2000 ist Schaltjahr (durch 400 teilbar)")
    void schaltjahr_2000() {
        assertTrue(Lektion15_Aufgaben.istSchaltjahr(2000));
    }

    @Test
    @DisplayName("A6: Schaltjahr – 1900 ist kein Schaltjahr (durch 100, nicht 400)")
    void schaltjahr_1900() {
        assertFalse(Lektion15_Aufgaben.istSchaltjahr(1900));
    }

    @Test
    @DisplayName("A6: Schaltjahr – 2023 ist kein Schaltjahr (nicht durch 4)")
    void schaltjahr_2023() {
        assertFalse(Lektion15_Aufgaben.istSchaltjahr(2023));
    }

    @Test
    @DisplayName("A6: Schaltjahr – 2026 ist kein Schaltjahr")
    void schaltjahr_2026() {
        assertFalse(Lektion15_Aufgaben.istSchaltjahr(2026));
    }
}

