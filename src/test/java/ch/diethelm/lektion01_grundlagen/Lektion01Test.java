package ch.diethelm.lektion01_grundlagen;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests für Lektion01_Aufgaben.
 *
 * Führe diese Tests aus mit: mvn test
 * Alle Tests müssen grün sein, damit die Aufgaben korrekt gelöst sind.
 */
@DisplayName("Lektion 01 – Variablen & Datentypen")
class Lektion01Test {

    private static final double DELTA = 1e-6; // Toleranz für double-Vergleiche

    // ============================================================
    //  Tests für Aufgabe 1: kreisflaeche
    // ============================================================

    @Test
    @DisplayName("A1: Kreisfläche – Radius 1.0 → π")
    void kreisflaeche_radius1() {
        assertEquals(Math.PI, Lektion01_Aufgaben.kreisflaeche(1.0), DELTA,
                "Kreisfläche bei r=1 muss π sein");
    }

    @Test
    @DisplayName("A1: Kreisfläche – Radius 5.0")
    void kreisflaeche_radius5() {
        assertEquals(Math.PI * 25, Lektion01_Aufgaben.kreisflaeche(5.0), DELTA,
                "Kreisfläche bei r=5 muss π × 25 sein");
    }

    @Test
    @DisplayName("A1: Kreisfläche – Radius 0.0 → 0.0")
    void kreisflaeche_radius0() {
        assertEquals(0.0, Lektion01_Aufgaben.kreisflaeche(0.0), DELTA,
                "Kreisfläche bei r=0 muss 0.0 sein");
    }

    // ============================================================
    //  Tests für Aufgabe 2: celsiusZuFahrenheit
    // ============================================================

    @Test
    @DisplayName("A2: Celsius → Fahrenheit – 0°C = 32°F (Gefrierpunkt)")
    void celsius_gefrierpunkt() {
        assertEquals(32.0, Lektion01_Aufgaben.celsiusZuFahrenheit(0.0), DELTA);
    }

    @Test
    @DisplayName("A2: Celsius → Fahrenheit – 100°C = 212°F (Siedepunkt)")
    void celsius_siedepunkt() {
        assertEquals(212.0, Lektion01_Aufgaben.celsiusZuFahrenheit(100.0), DELTA);
    }

    @Test
    @DisplayName("A2: Celsius → Fahrenheit – 37°C = 98.6°F (Körpertemperatur)")
    void celsius_koerper() {
        assertEquals(98.6, Lektion01_Aufgaben.celsiusZuFahrenheit(37.0), 0.01);
    }

    @Test
    @DisplayName("A2: Celsius → Fahrenheit – -40°C = -40°F (Sonderwert)")
    void celsius_minus40() {
        assertEquals(-40.0, Lektion01_Aufgaben.celsiusZuFahrenheit(-40.0), DELTA);
    }

    // ============================================================
    //  Tests für Aufgabe 3: absoluterWert
    // ============================================================

    @Test
    @DisplayName("A3: Absoluter Wert – positive Zahl bleibt gleich")
    void absoluterWert_positiv() {
        assertEquals(5, Lektion01_Aufgaben.absoluterWert(5));
    }

    @Test
    @DisplayName("A3: Absoluter Wert – negative Zahl wird positiv")
    void absoluterWert_negativ() {
        assertEquals(5, Lektion01_Aufgaben.absoluterWert(-5),
                "Der Betrag von -5 muss 5 sein");
    }

    @Test
    @DisplayName("A3: Absoluter Wert – 0 bleibt 0")
    void absoluterWert_null() {
        assertEquals(0, Lektion01_Aufgaben.absoluterWert(0));
    }

    @Test
    @DisplayName("A3: Absoluter Wert – grosse negative Zahl")
    void absoluterWert_grossNegativ() {
        assertEquals(1000, Lektion01_Aufgaben.absoluterWert(-1000));
    }

    // ============================================================
    //  Tests für Aufgabe 4: charZuAscii
    // ============================================================

    @Test
    @DisplayName("A4: Char zu ASCII – 'A' = 65")
    void charZuAscii_A() {
        assertEquals(65, Lektion01_Aufgaben.charZuAscii('A'));
    }

    @Test
    @DisplayName("A4: Char zu ASCII – 'a' = 97")
    void charZuAscii_a() {
        assertEquals(97, Lektion01_Aufgaben.charZuAscii('a'));
    }

    @Test
    @DisplayName("A4: Char zu ASCII – '0' = 48")
    void charZuAscii_0() {
        assertEquals(48, Lektion01_Aufgaben.charZuAscii('0'));
    }

    // ============================================================
    //  Tests für Aufgabe 5: istGanzzahl
    // ============================================================

    @Test
    @DisplayName("A5: Ist Ganzzahl – 5.0 → true")
    void istGanzzahl_ja() {
        assertTrue(Lektion01_Aufgaben.istGanzzahl(5.0));
    }

    @Test
    @DisplayName("A5: Ist Ganzzahl – 5.5 → false")
    void istGanzzahl_nein() {
        assertFalse(Lektion01_Aufgaben.istGanzzahl(5.5));
    }

    @Test
    @DisplayName("A5: Ist Ganzzahl – -3.0 → true")
    void istGanzzahl_negativ() {
        assertTrue(Lektion01_Aufgaben.istGanzzahl(-3.0));
    }

    @Test
    @DisplayName("A5: Ist Ganzzahl – 0.001 → false")
    void istGanzzahl_klein() {
        assertFalse(Lektion01_Aufgaben.istGanzzahl(0.001));
    }

    // ============================================================
    //  Tests für Aufgabe 6: rechteckFlaeche & rechteckUmfang
    // ============================================================

    @Test
    @DisplayName("A6: Rechteck-Fläche 4×5 = 20")
    void rechteckFlaeche_4x5() {
        assertEquals(20.0, Lektion01_Aufgaben.rechteckFlaeche(4.0, 5.0), DELTA);
    }

    @Test
    @DisplayName("A6: Rechteck-Fläche 3×3 = 9")
    void rechteckFlaeche_3x3() {
        assertEquals(9.0, Lektion01_Aufgaben.rechteckFlaeche(3.0, 3.0), DELTA);
    }

    @Test
    @DisplayName("A6: Rechteck-Umfang 4×5 = 18")
    void rechteckUmfang_4x5() {
        assertEquals(18.0, Lektion01_Aufgaben.rechteckUmfang(4.0, 5.0), DELTA);
    }

    @Test
    @DisplayName("A6: Rechteck-Umfang 3×3 = 12")
    void rechteckUmfang_3x3() {
        assertEquals(12.0, Lektion01_Aufgaben.rechteckUmfang(3.0, 3.0), DELTA);
    }
}

