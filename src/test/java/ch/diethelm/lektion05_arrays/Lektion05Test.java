package ch.diethelm.lektion05_arrays;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Lektion 05 – Arrays")
class Lektion05Test {

    // ============================================================
    //  Tests für Aufgabe 1: maximum & minimum
    // ============================================================

    @Test
    @DisplayName("A1: Maximum – gemischtes Array")
    void maximum_gemischt() {
        assertEquals(7, Lektion05_Aufgaben.maximum(new int[]{3, 1, 7, 2, 5}));
    }

    @Test
    @DisplayName("A1: Maximum – negative Zahlen")
    void maximum_negativ() {
        assertEquals(-1, Lektion05_Aufgaben.maximum(new int[]{-5, -1, -3}));
    }

    @Test
    @DisplayName("A1: Maximum – einzelnes Element")
    void maximum_einzeln() {
        assertEquals(42, Lektion05_Aufgaben.maximum(new int[]{42}));
    }

    @Test
    @DisplayName("A1: Minimum – gemischtes Array")
    void minimum_gemischt() {
        assertEquals(1, Lektion05_Aufgaben.minimum(new int[]{3, 1, 7, 2, 5}));
    }

    @Test
    @DisplayName("A1: Minimum – negative Zahlen")
    void minimum_negativ() {
        assertEquals(-5, Lektion05_Aufgaben.minimum(new int[]{-5, -1, -3}));
    }

    // ============================================================
    //  Tests für Aufgabe 2: durchschnitt
    // ============================================================

    @Test
    @DisplayName("A2: Durchschnitt – [1, 2, 3] = 2.0")
    void durchschnitt_einfach() {
        assertEquals(2.0, Lektion05_Aufgaben.durchschnitt(new double[]{1.0, 2.0, 3.0}), 1e-6);
    }

    @Test
    @DisplayName("A2: Durchschnitt – [10, 20] = 15.0")
    void durchschnitt_zwei() {
        assertEquals(15.0, Lektion05_Aufgaben.durchschnitt(new double[]{10.0, 20.0}), 1e-6);
    }

    @Test
    @DisplayName("A2: Durchschnitt – einzelnes Element")
    void durchschnitt_einzeln() {
        assertEquals(5.0, Lektion05_Aufgaben.durchschnitt(new double[]{5.0}), 1e-6);
    }

    // ============================================================
    //  Tests für Aufgabe 3: umkehren
    // ============================================================

    @Test
    @DisplayName("A3: Umkehren – [1,2,3,4,5] → [5,4,3,2,1]")
    void umkehren_fuenf() {
        assertArrayEquals(new int[]{5, 4, 3, 2, 1},
                Lektion05_Aufgaben.umkehren(new int[]{1, 2, 3, 4, 5}));
    }

    @Test
    @DisplayName("A3: Umkehren – [7, 3] → [3, 7]")
    void umkehren_zwei() {
        assertArrayEquals(new int[]{3, 7},
                Lektion05_Aufgaben.umkehren(new int[]{7, 3}));
    }

    @Test
    @DisplayName("A3: Umkehren – einzelnes Element bleibt gleich")
    void umkehren_einzeln() {
        assertArrayEquals(new int[]{42},
                Lektion05_Aufgaben.umkehren(new int[]{42}));
    }

    @Test
    @DisplayName("A3: Umkehren – Original wird nicht verändert")
    void umkehren_originalUnveraendert() {
        int[] original = {1, 2, 3};
        Lektion05_Aufgaben.umkehren(original);
        assertArrayEquals(new int[]{1, 2, 3}, original,
                "Das Original-Array darf nicht verändert werden!");
    }

    // ============================================================
    //  Tests für Aufgabe 4: enthaelt
    // ============================================================

    @Test
    @DisplayName("A4: Enthält – vorhandenes Element")
    void enthaelt_gefunden() {
        assertTrue(Lektion05_Aufgaben.enthaelt(
                new String[]{"Apfel", "Banane", "Kirsche"}, "Banane"));
    }

    @Test
    @DisplayName("A4: Enthält – nicht vorhandenes Element")
    void enthaelt_nichtGefunden() {
        assertFalse(Lektion05_Aufgaben.enthaelt(
                new String[]{"Apfel", "Banane"}, "Mango"));
    }

    @Test
    @DisplayName("A4: Enthält – Gross-/Kleinschreibung wird unterschieden")
    void enthaelt_grossklein() {
        assertFalse(Lektion05_Aufgaben.enthaelt(
                new String[]{"Apfel", "Banane"}, "banane"),
                "Die Suche soll Gross/Klein unterscheiden");
    }

    @Test
    @DisplayName("A4: Enthält – leeres Array")
    void enthaelt_leer() {
        assertFalse(Lektion05_Aufgaben.enthaelt(new String[]{}, "Test"));
    }

    // ============================================================
    //  Tests für Aufgabe 5: summieren
    // ============================================================

    @Test
    @DisplayName("A5: Summieren – [1,2,3,4,5] = 15")
    void summieren_normal() {
        assertEquals(15, Lektion05_Aufgaben.summieren(new int[]{1, 2, 3, 4, 5}));
    }

    @Test
    @DisplayName("A5: Summieren – Summe 0 bei gemischten Vorzeichen")
    void summieren_gemischt() {
        assertEquals(0, Lektion05_Aufgaben.summieren(new int[]{-1, -2, 3}));
    }

    @Test
    @DisplayName("A5: Summieren – leeres Array = 0")
    void summieren_leer() {
        assertEquals(0, Lektion05_Aufgaben.summieren(new int[]{}));
    }

    // ============================================================
    //  Tests für Aufgabe 6: zeilenSumme
    // ============================================================

    @Test
    @DisplayName("A6: Zeilensumme – erste Zeile [1,2,3] = 6")
    void zeilenSumme_erste() {
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        assertEquals(6, Lektion05_Aufgaben.zeilenSumme(matrix, 0));
    }

    @Test
    @DisplayName("A6: Zeilensumme – mittlere Zeile [4,5,6] = 15")
    void zeilenSumme_mitte() {
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        assertEquals(15, Lektion05_Aufgaben.zeilenSumme(matrix, 1));
    }

    @Test
    @DisplayName("A6: Zeilensumme – letzte Zeile [7,8,9] = 24")
    void zeilenSumme_letzte() {
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        assertEquals(24, Lektion05_Aufgaben.zeilenSumme(matrix, 2));
    }
}

