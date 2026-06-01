package ch.diethelm.lektion04_schleifen;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Lektion 04 – Schleifen")
class Lektion04Test {

    // ============================================================
    //  Tests für Aufgabe 1: summeBis
    // ============================================================

    @Test
    @DisplayName("A1: Summe – 1 bis 5 = 15")
    void summeBis_5() {
        assertEquals(15, Lektion04_Aufgaben.summeBis(5));
    }

    @Test
    @DisplayName("A1: Summe – 1 bis 10 = 55")
    void summeBis_10() {
        assertEquals(55, Lektion04_Aufgaben.summeBis(10));
    }

    @Test
    @DisplayName("A1: Summe – 0 = 0")
    void summeBis_0() {
        assertEquals(0, Lektion04_Aufgaben.summeBis(0));
    }

    @Test
    @DisplayName("A1: Summe – 1 bis 1 = 1")
    void summeBis_1() {
        assertEquals(1, Lektion04_Aufgaben.summeBis(1));
    }

    @Test
    @DisplayName("A1: Summe – 1 bis 100 = 5050")
    void summeBis_100() {
        assertEquals(5050, Lektion04_Aufgaben.summeBis(100));
    }

    // ============================================================
    //  Tests für Aufgabe 2: fakultaet
    // ============================================================

    @Test
    @DisplayName("A2: Fakultät – 0! = 1")
    void fakultaet_0() {
        assertEquals(1L, Lektion04_Aufgaben.fakultaet(0));
    }

    @Test
    @DisplayName("A2: Fakultät – 1! = 1")
    void fakultaet_1() {
        assertEquals(1L, Lektion04_Aufgaben.fakultaet(1));
    }

    @Test
    @DisplayName("A2: Fakultät – 5! = 120")
    void fakultaet_5() {
        assertEquals(120L, Lektion04_Aufgaben.fakultaet(5));
    }

    @Test
    @DisplayName("A2: Fakultät – 10! = 3628800")
    void fakultaet_10() {
        assertEquals(3628800L, Lektion04_Aufgaben.fakultaet(10));
    }

    // ============================================================
    //  Tests für Aufgabe 3: istPrimzahl
    // ============================================================

    @Test
    @DisplayName("A3: Primzahl – 2 ist eine Primzahl")
    void istPrimzahl_2() {
        assertTrue(Lektion04_Aufgaben.istPrimzahl(2));
    }

    @Test
    @DisplayName("A3: Primzahl – bekannte Primzahlen")
    void istPrimzahl_bekannte() {
        assertTrue(Lektion04_Aufgaben.istPrimzahl(7));
        assertTrue(Lektion04_Aufgaben.istPrimzahl(11));
        assertTrue(Lektion04_Aufgaben.istPrimzahl(13));
        assertTrue(Lektion04_Aufgaben.istPrimzahl(97));
    }

    @Test
    @DisplayName("A3: Primzahl – 1 ist keine Primzahl")
    void istPrimzahl_1() {
        assertFalse(Lektion04_Aufgaben.istPrimzahl(1));
    }

    @Test
    @DisplayName("A3: Primzahl – zusammengesetzte Zahlen")
    void istPrimzahl_zusammengesetzt() {
        assertFalse(Lektion04_Aufgaben.istPrimzahl(4));
        assertFalse(Lektion04_Aufgaben.istPrimzahl(9));
        assertFalse(Lektion04_Aufgaben.istPrimzahl(15));
        assertFalse(Lektion04_Aufgaben.istPrimzahl(100));
    }

    // ============================================================
    //  Tests für Aufgabe 4: fibonacci
    // ============================================================

    @Test
    @DisplayName("A4: Fibonacci – Basiswerte")
    void fibonacci_basis() {
        assertEquals(0L, Lektion04_Aufgaben.fibonacci(0));
        assertEquals(1L, Lektion04_Aufgaben.fibonacci(1));
    }

    @Test
    @DisplayName("A4: Fibonacci – fib(6) = 8")
    void fibonacci_6() {
        assertEquals(8L, Lektion04_Aufgaben.fibonacci(6));
    }

    @Test
    @DisplayName("A4: Fibonacci – fib(10) = 55")
    void fibonacci_10() {
        assertEquals(55L, Lektion04_Aufgaben.fibonacci(10));
    }

    @Test
    @DisplayName("A4: Fibonacci – fib(15) = 610")
    void fibonacci_15() {
        assertEquals(610L, Lektion04_Aufgaben.fibonacci(15));
    }

    // ============================================================
    //  Tests für Aufgabe 5: querSumme
    // ============================================================

    @Test
    @DisplayName("A5: Quersumme – 123 = 6")
    void querSumme_123() {
        assertEquals(6, Lektion04_Aufgaben.querSumme(123));
    }

    @Test
    @DisplayName("A5: Quersumme – 9999 = 36")
    void querSumme_9999() {
        assertEquals(36, Lektion04_Aufgaben.querSumme(9999));
    }

    @Test
    @DisplayName("A5: Quersumme – 0 = 0")
    void querSumme_0() {
        assertEquals(0, Lektion04_Aufgaben.querSumme(0));
    }

    @Test
    @DisplayName("A5: Quersumme – 100 = 1")
    void querSumme_100() {
        assertEquals(1, Lektion04_Aufgaben.querSumme(100));
    }

    // ============================================================
    //  Tests für Aufgabe 6: anzahlGerade
    // ============================================================

    @Test
    @DisplayName("A6: Anzahl Gerade – gemischtes Array")
    void anzahlGerade_gemischt() {
        assertEquals(3, Lektion04_Aufgaben.anzahlGerade(new int[]{1, 2, 3, 4, 5, 6}));
    }

    @Test
    @DisplayName("A6: Anzahl Gerade – keine geraden Zahlen")
    void anzahlGerade_keine() {
        assertEquals(0, Lektion04_Aufgaben.anzahlGerade(new int[]{1, 3, 5}));
    }

    @Test
    @DisplayName("A6: Anzahl Gerade – alle gerade")
    void anzahlGerade_alle() {
        assertEquals(4, Lektion04_Aufgaben.anzahlGerade(new int[]{2, 4, 6, 8}));
    }

    @Test
    @DisplayName("A6: Anzahl Gerade – leeres Array")
    void anzahlGerade_leer() {
        assertEquals(0, Lektion04_Aufgaben.anzahlGerade(new int[]{}));
    }
}

