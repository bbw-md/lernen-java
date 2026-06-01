package ch.diethelm.lektion06_methoden;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Lektion 06 – Methoden")
class Lektion06Test {

    // ============================================================
    //  Tests für Aufgabe 1: istPalindrom
    // ============================================================

    @Test
    @DisplayName("A1: Palindrom – 'racecar' ist ein Palindrom")
    void palindrom_racecar() {
        assertTrue(Lektion06_Aufgaben.istPalindrom("racecar"));
    }

    @Test
    @DisplayName("A1: Palindrom – 'Anna' ist ein Palindrom (Gross/Klein egal)")
    void palindrom_anna() {
        assertTrue(Lektion06_Aufgaben.istPalindrom("Anna"));
    }

    @Test
    @DisplayName("A1: Palindrom – Satz mit Leerzeichen")
    void palindrom_satz() {
        assertTrue(Lektion06_Aufgaben.istPalindrom("A man a plan a canal Panama"));
    }

    @Test
    @DisplayName("A1: Palindrom – 'Hallo' ist kein Palindrom")
    void palindrom_hallo() {
        assertFalse(Lektion06_Aufgaben.istPalindrom("Hallo"));
    }

    @Test
    @DisplayName("A1: Palindrom – leerer String gilt als Palindrom")
    void palindrom_leer() {
        assertTrue(Lektion06_Aufgaben.istPalindrom(""));
    }

    // ============================================================
    //  Tests für Aufgabe 2: umkehren
    // ============================================================

    @Test
    @DisplayName("A2: Umkehren – 'Hallo' → 'ollaH'")
    void umkehren_hallo() {
        assertEquals("ollaH", Lektion06_Aufgaben.umkehren("Hallo"));
    }

    @Test
    @DisplayName("A2: Umkehren – 'Java' → 'avaJ'")
    void umkehren_java() {
        assertEquals("avaJ", Lektion06_Aufgaben.umkehren("Java"));
    }

    @Test
    @DisplayName("A2: Umkehren – leerer String bleibt leer")
    void umkehren_leer() {
        assertEquals("", Lektion06_Aufgaben.umkehren(""));
    }

    @Test
    @DisplayName("A2: Umkehren – einzelnes Zeichen bleibt gleich")
    void umkehren_einzeln() {
        assertEquals("a", Lektion06_Aufgaben.umkehren("a"));
    }

    // ============================================================
    //  Tests für Aufgabe 3: ggT
    // ============================================================

    @Test
    @DisplayName("A3: GGT – ggT(12, 8) = 4")
    void ggT_12_8() {
        assertEquals(4, Lektion06_Aufgaben.ggT(12, 8));
    }

    @Test
    @DisplayName("A3: GGT – ggT(9, 6) = 3")
    void ggT_9_6() {
        assertEquals(3, Lektion06_Aufgaben.ggT(9, 6));
    }

    @Test
    @DisplayName("A3: GGT – teilerfremd ergibt 1")
    void ggT_teilerfremd() {
        assertEquals(1, Lektion06_Aufgaben.ggT(7, 3));
    }

    @Test
    @DisplayName("A3: GGT – ggT(10, 5) = 5")
    void ggT_10_5() {
        assertEquals(5, Lektion06_Aufgaben.ggT(10, 5));
    }

    @Test
    @DisplayName("A3: GGT – Basisfall: ggT(15, 0) = 15")
    void ggT_basis() {
        assertEquals(15, Lektion06_Aufgaben.ggT(15, 0));
    }

    // ============================================================
    //  Tests für Aufgabe 4: potenz
    // ============================================================

    @Test
    @DisplayName("A4: Potenz – 2^0 = 1")
    void potenz_hoch0() {
        assertEquals(1L, Lektion06_Aufgaben.potenz(2, 0));
    }

    @Test
    @DisplayName("A4: Potenz – 2^10 = 1024")
    void potenz_2_10() {
        assertEquals(1024L, Lektion06_Aufgaben.potenz(2, 10));
    }

    @Test
    @DisplayName("A4: Potenz – 3^4 = 81")
    void potenz_3_4() {
        assertEquals(81L, Lektion06_Aufgaben.potenz(3, 4));
    }

    @Test
    @DisplayName("A4: Potenz – 5^3 = 125")
    void potenz_5_3() {
        assertEquals(125L, Lektion06_Aufgaben.potenz(5, 3));
    }

    // ============================================================
    //  Tests für Aufgabe 5: anzahlVokale
    // ============================================================

    @Test
    @DisplayName("A5: Vokale – 'Hallo' hat 2 Vokale")
    void vokale_hallo() {
        assertEquals(2, Lektion06_Aufgaben.anzahlVokale("Hallo"));
    }

    @Test
    @DisplayName("A5: Vokale – 'AEIOU' hat 5 Vokale (Grossbuchstaben)")
    void vokale_grossbuchstaben() {
        assertEquals(5, Lektion06_Aufgaben.anzahlVokale("AEIOU"));
    }

    @Test
    @DisplayName("A5: Vokale – 'Rhythmus' hat 1 Vokal")
    void vokale_wenige() {
        assertEquals(1, Lektion06_Aufgaben.anzahlVokale("Rhythmus"));
    }

    @Test
    @DisplayName("A5: Vokale – 'xyz' hat keine Vokale")
    void vokale_keine() {
        assertEquals(0, Lektion06_Aufgaben.anzahlVokale("xyz"));
    }

    // ============================================================
    //  Tests für Aufgabe 6: summe (Varargs)
    // ============================================================

    @Test
    @DisplayName("A6: Varargs-Summe – drei Parameter")
    void summe_drei() {
        assertEquals(6, Lektion06_Aufgaben.summe(1, 2, 3));
    }

    @Test
    @DisplayName("A6: Varargs-Summe – fünf Parameter")
    void summe_fuenf() {
        assertEquals(100, Lektion06_Aufgaben.summe(10, 20, 30, 40));
    }

    @Test
    @DisplayName("A6: Varargs-Summe – ein Parameter")
    void summe_einzeln() {
        assertEquals(5, Lektion06_Aufgaben.summe(5));
    }

    @Test
    @DisplayName("A6: Varargs-Summe – keine Parameter = 0")
    void summe_leer() {
        assertEquals(0, Lektion06_Aufgaben.summe());
    }
}

