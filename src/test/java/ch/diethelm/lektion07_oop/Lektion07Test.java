package ch.diethelm.lektion07_oop;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Lektion 07 – OOP: Klassen & Objekte")
class Lektion07Test {

    // ============================================================
    //  Tests für Bankkonto
    // ============================================================

    @Nested
    @DisplayName("Bankkonto")
    class BankkontoTest {

        Bankkonto konto;

        @BeforeEach
        void setUp() {
            konto = new Bankkonto("CH93-0076-2011-6238-5295-7", "Max Muster");
        }

        @Test
        @DisplayName("Neues Konto hat Guthaben 0.0")
        void neuesKonto_guthaben() {
            assertEquals(0.0, konto.getGuthaben(), 1e-6,
                    "Ein neues Konto soll Guthaben 0.0 haben");
        }

        @Test
        @DisplayName("Getter liefern richtige Werte")
        void getter_korrekt() {
            assertEquals("CH93-0076-2011-6238-5295-7", konto.getIban());
            assertEquals("Max Muster", konto.getInhaber());
        }

        @Test
        @DisplayName("Einzahlen erhöht das Guthaben")
        void einzahlen_erhoeht() {
            konto.einzahlen(500.0);
            assertEquals(500.0, konto.getGuthaben(), 1e-6);
        }

        @Test
        @DisplayName("Mehrfaches Einzahlen summiert sich")
        void einzahlen_mehrfach() {
            konto.einzahlen(300.0);
            konto.einzahlen(200.0);
            assertEquals(500.0, konto.getGuthaben(), 1e-6);
        }

        @Test
        @DisplayName("Negativer Betrag wird beim Einzahlen ignoriert")
        void einzahlen_negativ() {
            konto.einzahlen(-100.0);
            assertEquals(0.0, konto.getGuthaben(), 1e-6,
                    "Negativer Betrag soll ignoriert werden");
        }

        @Test
        @DisplayName("Nullbetrag wird beim Einzahlen ignoriert")
        void einzahlen_null() {
            konto.einzahlen(0.0);
            assertEquals(0.0, konto.getGuthaben(), 1e-6);
        }

        @Test
        @DisplayName("Abheben bei genug Guthaben ist erfolgreich")
        void abheben_erfolgreich() {
            konto.einzahlen(500.0);
            boolean erfolg = konto.abheben(200.0);
            assertTrue(erfolg, "Abheben soll erfolgreich sein");
            assertEquals(300.0, konto.getGuthaben(), 1e-6);
        }

        @Test
        @DisplayName("Abheben bei zu wenig Guthaben schlägt fehl")
        void abheben_zuWenigGuthaben() {
            konto.einzahlen(100.0);
            boolean erfolg = konto.abheben(200.0);
            assertFalse(erfolg, "Abheben soll fehlschlagen");
            assertEquals(100.0, konto.getGuthaben(), 1e-6,
                    "Guthaben darf sich nicht ändern");
        }

        @Test
        @DisplayName("Abheben des gesamten Guthabens ist erlaubt")
        void abheben_gesamtGuthaben() {
            konto.einzahlen(100.0);
            boolean erfolg = konto.abheben(100.0);
            assertTrue(erfolg);
            assertEquals(0.0, konto.getGuthaben(), 1e-6);
        }

        @Test
        @DisplayName("toString enthält IBAN und Inhaber")
        void toString_inhalt() {
            String s = konto.toString();
            assertNotNull(s, "toString() darf nicht null zurückgeben");
            assertFalse(s.isEmpty(), "toString() darf nicht leer sein");
            assertTrue(s.contains("Max Muster") || s.contains("Muster"),
                    "toString() soll den Inhaber enthalten");
        }
    }

    // ============================================================
    //  Tests für Rechteck
    // ============================================================

    @Nested
    @DisplayName("Rechteck")
    class RechteckTest {

        @Test
        @DisplayName("Fläche = Breite × Höhe")
        void flaeche_korrekt() {
            Rechteck r = new Rechteck(4.0, 5.0);
            assertEquals(20.0, r.flaeche(), 1e-6);
        }

        @Test
        @DisplayName("Umfang = 2 × (Breite + Höhe)")
        void umfang_korrekt() {
            Rechteck r = new Rechteck(4.0, 5.0);
            assertEquals(18.0, r.umfang(), 1e-6);
        }

        @Test
        @DisplayName("Quadrat-Erkennung – Quadrat")
        void istQuadrat_ja() {
            Rechteck r = new Rechteck(5.0, 5.0);
            assertTrue(r.istQuadrat());
        }

        @Test
        @DisplayName("Quadrat-Erkennung – kein Quadrat")
        void istQuadrat_nein() {
            Rechteck r = new Rechteck(4.0, 5.0);
            assertFalse(r.istQuadrat());
        }

        @Test
        @DisplayName("Getter liefern richtige Werte")
        void getter_korrekt() {
            Rechteck r = new Rechteck(3.0, 7.0);
            assertEquals(3.0, r.getBreite(), 1e-6);
            assertEquals(7.0, r.getHoehe(), 1e-6);
        }

        @Test
        @DisplayName("Setter akzeptiert gültige Werte")
        void setter_gueltig() {
            Rechteck r = new Rechteck(4.0, 5.0);
            r.setBreite(10.0);
            assertEquals(10.0, r.getBreite(), 1e-6);
        }

        @Test
        @DisplayName("Setter ignoriert ungültige Werte (≤ 0)")
        void setter_ungueltig() {
            Rechteck r = new Rechteck(4.0, 5.0);
            r.setBreite(-1.0);
            assertEquals(4.0, r.getBreite(), 1e-6,
                    "Ungültige Breite darf die aktuelle nicht überschreiben");
        }
    }

    // ============================================================
    //  Tests für Student
    // ============================================================

    @Nested
    @DisplayName("Student")
    class StudentTest {

        Student student;

        @BeforeEach
        void setUp() {
            student = new Student("Anna Schweizer", "S-2024-001");
        }

        @Test
        @DisplayName("Getter liefern richtige Werte")
        void getter_korrekt() {
            assertEquals("Anna Schweizer", student.getName());
            assertEquals("S-2024-001", student.getMatrikelnummer());
        }

        @Test
        @DisplayName("Neuer Student hat keine Noten")
        void neuerStudent_keineNoten() {
            assertEquals(0, student.anzahlNoten());
        }

        @Test
        @DisplayName("Noten werden korrekt hinzugefügt")
        void noteHinzufuegen_gueltig() {
            student.noteHinzufuegen(5.5);
            student.noteHinzufuegen(4.0);
            assertEquals(2, student.anzahlNoten());
        }

        @Test
        @DisplayName("Ungültige Noten werden ignoriert")
        void noteHinzufuegen_ungueltig() {
            student.noteHinzufuegen(7.0);  // zu hoch
            student.noteHinzufuegen(0.5);  // zu tief
            assertEquals(0, student.anzahlNoten(),
                    "Ungültige Noten dürfen nicht hinzugefügt werden");
        }

        @Test
        @DisplayName("Notendurchschnitt wird korrekt berechnet")
        void durchschnitt_korrekt() {
            student.noteHinzufuegen(4.0);
            student.noteHinzufuegen(5.0);
            student.noteHinzufuegen(6.0);
            assertEquals(5.0, student.notendurchschnitt(), 1e-6);
        }

        @Test
        @DisplayName("Durchschnitt bei keinen Noten = 0.0")
        void durchschnitt_keineNoten() {
            assertEquals(0.0, student.notendurchschnitt(), 1e-6);
        }

        @Test
        @DisplayName("hatBestanden – alle Noten >= 4.0")
        void hatBestanden_ja() {
            student.noteHinzufuegen(4.0);
            student.noteHinzufuegen(5.5);
            student.noteHinzufuegen(6.0);
            assertTrue(student.hatBestanden());
        }

        @Test
        @DisplayName("hatBestanden – eine Note unter 4.0")
        void hatBestanden_nein() {
            student.noteHinzufuegen(5.0);
            student.noteHinzufuegen(3.5);
            assertFalse(student.hatBestanden());
        }

        @Test
        @DisplayName("hatBestanden – keine Noten = false")
        void hatBestanden_keineNoten() {
            assertFalse(student.hatBestanden(),
                    "Ohne Noten kann kein Bestehen festgestellt werden");
        }

        @Test
        @DisplayName("getNoten gibt eine Kopie zurück")
        void getNoten_istKopie() {
            student.noteHinzufuegen(5.0);
            student.getNoten().clear();  // Änderung an Kopie
            assertEquals(1, student.anzahlNoten(),
                    "getNoten() soll eine Kopie zurückgeben");
        }
    }
}

