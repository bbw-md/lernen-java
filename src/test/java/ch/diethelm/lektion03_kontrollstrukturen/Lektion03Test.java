package ch.diethelm.lektion03_kontrollstrukturen;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Lektion 03 – Kontrollstrukturen")
class Lektion03Test {

    // ============================================================
    //  Tests für Aufgabe 1: noteStufe
    // ============================================================

    @Test
    @DisplayName("A1: Notenstufe – 95 Punkte = Sehr gut")
    void noteStufe_sehrGut() {
        assertEquals("Sehr gut", Lektion03_Aufgaben.noteStufe(95));
        assertEquals("Sehr gut", Lektion03_Aufgaben.noteStufe(90));
        assertEquals("Sehr gut", Lektion03_Aufgaben.noteStufe(100));
    }

    @Test
    @DisplayName("A1: Notenstufe – 80 Punkte = Gut")
    void noteStufe_gut() {
        assertEquals("Gut", Lektion03_Aufgaben.noteStufe(80));
        assertEquals("Gut", Lektion03_Aufgaben.noteStufe(75));
        assertEquals("Gut", Lektion03_Aufgaben.noteStufe(89));
    }

    @Test
    @DisplayName("A1: Notenstufe – 65 Punkte = Genuegend")
    void noteStufe_genuegend() {
        assertEquals("Genuegend", Lektion03_Aufgaben.noteStufe(65));
        assertEquals("Genuegend", Lektion03_Aufgaben.noteStufe(60));
        assertEquals("Genuegend", Lektion03_Aufgaben.noteStufe(74));
    }

    @Test
    @DisplayName("A1: Notenstufe – 50 Punkte = Ungenuegend")
    void noteStufe_ungenuegend() {
        assertEquals("Ungenuegend", Lektion03_Aufgaben.noteStufe(50));
        assertEquals("Ungenuegend", Lektion03_Aufgaben.noteStufe(45));
        assertEquals("Ungenuegend", Lektion03_Aufgaben.noteStufe(59));
    }

    @Test
    @DisplayName("A1: Notenstufe – 30 Punkte = Ungenuegend (sehr schlecht)")
    void noteStufe_sehrSchlecht() {
        assertEquals("Ungenuegend (sehr schlecht)", Lektion03_Aufgaben.noteStufe(30));
        assertEquals("Ungenuegend (sehr schlecht)", Lektion03_Aufgaben.noteStufe(0));
    }

    @Test
    @DisplayName("A1: Notenstufe – ungültige Werte")
    void noteStufe_ungueltig() {
        assertEquals("Ungueltige Punktzahl", Lektion03_Aufgaben.noteStufe(-1));
        assertEquals("Ungueltige Punktzahl", Lektion03_Aufgaben.noteStufe(101));
    }

    // ============================================================
    //  Tests für Aufgabe 2: tagName
    // ============================================================

    @Test
    @DisplayName("A2: Wochentag – 1 = Montag")
    void tagName_montag() {
        assertEquals("Montag", Lektion03_Aufgaben.tagName(1));
    }

    @Test
    @DisplayName("A2: Wochentag – 5 = Freitag")
    void tagName_freitag() {
        assertEquals("Freitag", Lektion03_Aufgaben.tagName(5));
    }

    @Test
    @DisplayName("A2: Wochentag – 7 = Sonntag")
    void tagName_sonntag() {
        assertEquals("Sonntag", Lektion03_Aufgaben.tagName(7));
    }

    @Test
    @DisplayName("A2: Wochentag – ungültige Zahlen")
    void tagName_ungueltig() {
        assertEquals("Ungueltig", Lektion03_Aufgaben.tagName(0));
        assertEquals("Ungueltig", Lektion03_Aufgaben.tagName(8));
        assertEquals("Ungueltig", Lektion03_Aufgaben.tagName(-1));
    }

    // ============================================================
    //  Tests für Aufgabe 3: jahreszeit
    // ============================================================

    @Test
    @DisplayName("A3: Jahreszeit – Frühling")
    void jahreszeit_fruehling() {
        assertEquals("Fruehling", Lektion03_Aufgaben.jahreszeit("März"));
        assertEquals("Fruehling", Lektion03_Aufgaben.jahreszeit("April"));
        assertEquals("Fruehling", Lektion03_Aufgaben.jahreszeit("Mai"));
    }

    @Test
    @DisplayName("A3: Jahreszeit – Sommer")
    void jahreszeit_sommer() {
        assertEquals("Sommer", Lektion03_Aufgaben.jahreszeit("Juni"));
        assertEquals("Sommer", Lektion03_Aufgaben.jahreszeit("Juli"));
        assertEquals("Sommer", Lektion03_Aufgaben.jahreszeit("August"));
    }

    @Test
    @DisplayName("A3: Jahreszeit – Herbst")
    void jahreszeit_herbst() {
        assertEquals("Herbst", Lektion03_Aufgaben.jahreszeit("Oktober"));
    }

    @Test
    @DisplayName("A3: Jahreszeit – Winter")
    void jahreszeit_winter() {
        assertEquals("Winter", Lektion03_Aufgaben.jahreszeit("Dezember"));
        assertEquals("Winter", Lektion03_Aufgaben.jahreszeit("Januar"));
    }

    @Test
    @DisplayName("A3: Jahreszeit – unbekannter Monat")
    void jahreszeit_unbekannt() {
        assertEquals("Unbekannter Monat", Lektion03_Aufgaben.jahreszeit("Blume"));
    }

    // ============================================================
    //  Tests für Aufgabe 4: ticketpreis
    // ============================================================

    @Test
    @DisplayName("A4: Ticketpreis – Kind (0–5): kostenlos")
    void ticketpreis_kind() {
        assertEquals(0.0, Lektion03_Aufgaben.ticketpreis(0));
        assertEquals(0.0, Lektion03_Aufgaben.ticketpreis(3));
        assertEquals(0.0, Lektion03_Aufgaben.ticketpreis(5));
    }

    @Test
    @DisplayName("A4: Ticketpreis – Jugendlicher (6–17): 8.50 CHF")
    void ticketpreis_jugend() {
        assertEquals(8.5, Lektion03_Aufgaben.ticketpreis(10));
        assertEquals(8.5, Lektion03_Aufgaben.ticketpreis(6));
        assertEquals(8.5, Lektion03_Aufgaben.ticketpreis(17));
    }

    @Test
    @DisplayName("A4: Ticketpreis – Erwachsener (18–64): 18.00 CHF")
    void ticketpreis_erwachsen() {
        assertEquals(18.0, Lektion03_Aufgaben.ticketpreis(30));
        assertEquals(18.0, Lektion03_Aufgaben.ticketpreis(18));
    }

    @Test
    @DisplayName("A4: Ticketpreis – Senior (65+): 12.00 CHF")
    void ticketpreis_senior() {
        assertEquals(12.0, Lektion03_Aufgaben.ticketpreis(70));
        assertEquals(12.0, Lektion03_Aufgaben.ticketpreis(65));
    }

    @Test
    @DisplayName("A4: Ticketpreis – ungültiges Alter: -1.0")
    void ticketpreis_ungueltig() {
        assertEquals(-1.0, Lektion03_Aufgaben.ticketpreis(-1));
    }

    // ============================================================
    //  Tests für Aufgabe 5: ampelAktion
    // ============================================================

    @Test
    @DisplayName("A5: Ampel – Rot → Anhalten")
    void ampelAktion_rot() {
        assertEquals("Anhalten", Lektion03_Aufgaben.ampelAktion("Rot"));
    }

    @Test
    @DisplayName("A5: Ampel – Gelb → Vorsicht")
    void ampelAktion_gelb() {
        assertEquals("Vorsicht", Lektion03_Aufgaben.ampelAktion("Gelb"));
    }

    @Test
    @DisplayName("A5: Ampel – Gruen → Fahren")
    void ampelAktion_gruen() {
        assertEquals("Fahren", Lektion03_Aufgaben.ampelAktion("Gruen"));
    }

    @Test
    @DisplayName("A5: Ampel – unbekannte Farbe")
    void ampelAktion_unbekannt() {
        assertEquals("Unbekannte Farbe", Lektion03_Aufgaben.ampelAktion("Blau"));
    }

    // ============================================================
    //  Tests für Aufgabe 6: fizzBuzz
    // ============================================================

    @Test
    @DisplayName("A6: FizzBuzz – normale Zahlen bleiben gleich")
    void fizzBuzz_normal() {
        assertEquals("1", Lektion03_Aufgaben.fizzBuzz(1));
        assertEquals("2", Lektion03_Aufgaben.fizzBuzz(2));
        assertEquals("4", Lektion03_Aufgaben.fizzBuzz(4));
    }

    @Test
    @DisplayName("A6: FizzBuzz – durch 3 teilbar → Fizz")
    void fizzBuzz_fizz() {
        assertEquals("Fizz", Lektion03_Aufgaben.fizzBuzz(3));
        assertEquals("Fizz", Lektion03_Aufgaben.fizzBuzz(9));
    }

    @Test
    @DisplayName("A6: FizzBuzz – durch 5 teilbar → Buzz")
    void fizzBuzz_buzz() {
        assertEquals("Buzz", Lektion03_Aufgaben.fizzBuzz(5));
        assertEquals("Buzz", Lektion03_Aufgaben.fizzBuzz(10));
    }

    @Test
    @DisplayName("A6: FizzBuzz – durch 15 teilbar → FizzBuzz")
    void fizzBuzz_fizzBuzz() {
        assertEquals("FizzBuzz", Lektion03_Aufgaben.fizzBuzz(15));
        assertEquals("FizzBuzz", Lektion03_Aufgaben.fizzBuzz(30));
        assertEquals("FizzBuzz", Lektion03_Aufgaben.fizzBuzz(45));
    }
}

