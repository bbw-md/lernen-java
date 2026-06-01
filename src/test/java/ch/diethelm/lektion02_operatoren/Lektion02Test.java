package ch.diethelm.lektion02_operatoren;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Lektion 02 – Operatoren")
class Lektion02Test {

    // ============================================================
    //  Tests für Aufgabe 1: istGerade
    // ============================================================

    @Test
    @DisplayName("A1: Gerade Zahlen werden erkannt")
    void istGerade_gerade() {
        assertTrue(Lektion02_Aufgaben.istGerade(4));
        assertTrue(Lektion02_Aufgaben.istGerade(0));
        assertTrue(Lektion02_Aufgaben.istGerade(-6));
        assertTrue(Lektion02_Aufgaben.istGerade(100));
    }

    @Test
    @DisplayName("A1: Ungerade Zahlen werden erkannt")
    void istGerade_ungerade() {
        assertFalse(Lektion02_Aufgaben.istGerade(7));
        assertFalse(Lektion02_Aufgaben.istGerade(1));
        assertFalse(Lektion02_Aufgaben.istGerade(-3));
        assertFalse(Lektion02_Aufgaben.istGerade(99));
    }

    // ============================================================
    //  Tests für Aufgabe 2: maximum
    // ============================================================

    @Test
    @DisplayName("A2: Maximum – zweite Zahl ist grösser")
    void maximum_zweiteGroesser() {
        assertEquals(7, Lektion02_Aufgaben.maximum(3, 7));
    }

    @Test
    @DisplayName("A2: Maximum – erste Zahl ist grösser")
    void maximum_ersteGroesser() {
        assertEquals(10, Lektion02_Aufgaben.maximum(10, 3));
    }

    @Test
    @DisplayName("A2: Maximum – gleiche Zahlen")
    void maximum_gleich() {
        assertEquals(10, Lektion02_Aufgaben.maximum(10, 10));
    }

    @Test
    @DisplayName("A2: Maximum – negative Zahlen")
    void maximum_negativ() {
        assertEquals(-1, Lektion02_Aufgaben.maximum(-1, -5));
    }

    // ============================================================
    //  Tests für Aufgabe 3: rest
    // ============================================================

    @Test
    @DisplayName("A3: Rest – 17 % 5 = 2")
    void rest_normal() {
        assertEquals(2, Lektion02_Aufgaben.rest(17, 5));
    }

    @Test
    @DisplayName("A3: Rest – 10 % 3 = 1")
    void rest_teilt() {
        assertEquals(1, Lektion02_Aufgaben.rest(10, 3));
    }

    @Test
    @DisplayName("A3: Rest – 8 % 4 = 0 (geht auf)")
    void rest_null() {
        assertEquals(0, Lektion02_Aufgaben.rest(8, 4));
    }

    // ============================================================
    //  Tests für Aufgabe 4: zutrittsErlaubt
    // ============================================================

    @Test
    @DisplayName("A4: Zutritt erlaubt – volljährig mit Ausweis")
    void zutritt_erlaubt() {
        assertTrue(Lektion02_Aufgaben.zutrittsErlaubt(20, true));
        assertTrue(Lektion02_Aufgaben.zutrittsErlaubt(18, true));
    }

    @Test
    @DisplayName("A4: Zutritt verweigert – zu jung")
    void zutritt_zuJung() {
        assertFalse(Lektion02_Aufgaben.zutrittsErlaubt(16, true));
        assertFalse(Lektion02_Aufgaben.zutrittsErlaubt(17, true));
    }

    @Test
    @DisplayName("A4: Zutritt verweigert – kein Ausweis")
    void zutritt_keinAusweis() {
        assertFalse(Lektion02_Aufgaben.zutrittsErlaubt(25, false));
    }

    @Test
    @DisplayName("A4: Zutritt verweigert – beides fehlt")
    void zutritt_beidesFehlt() {
        assertFalse(Lektion02_Aufgaben.zutrittsErlaubt(16, false));
    }

    // ============================================================
    //  Tests für Aufgabe 5: imBereich
    // ============================================================

    @Test
    @DisplayName("A5: Im Bereich – Wert in der Mitte")
    void imBereich_mitte() {
        assertTrue(Lektion02_Aufgaben.imBereich(5, 1, 10));
    }

    @Test
    @DisplayName("A5: Im Bereich – Wert an der Grenze")
    void imBereich_grenze() {
        assertTrue(Lektion02_Aufgaben.imBereich(1, 1, 10));
        assertTrue(Lektion02_Aufgaben.imBereich(10, 1, 10));
    }

    @Test
    @DisplayName("A5: Nicht im Bereich – ausserhalb")
    void imBereich_aussen() {
        assertFalse(Lektion02_Aufgaben.imBereich(0, 1, 10));
        assertFalse(Lektion02_Aufgaben.imBereich(11, 1, 10));
    }

    // ============================================================
    //  Tests für Aufgabe 6: vorzeichen
    // ============================================================

    @Test
    @DisplayName("A6: Vorzeichen – positive Zahl")
    void vorzeichen_positiv() {
        assertEquals("positiv", Lektion02_Aufgaben.vorzeichen(42));
        assertEquals("positiv", Lektion02_Aufgaben.vorzeichen(1));
    }

    @Test
    @DisplayName("A6: Vorzeichen – negative Zahl")
    void vorzeichen_negativ() {
        assertEquals("negativ", Lektion02_Aufgaben.vorzeichen(-7));
        assertEquals("negativ", Lektion02_Aufgaben.vorzeichen(-100));
    }

    @Test
    @DisplayName("A6: Vorzeichen – null")
    void vorzeichen_null() {
        assertEquals("null", Lektion02_Aufgaben.vorzeichen(0));
    }
}

