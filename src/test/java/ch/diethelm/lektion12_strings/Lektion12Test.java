package ch.diethelm.lektion12_strings;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Lektion 12 – Strings & String-Methoden")
class Lektion12Test {

    // ============================================================
    //  Tests für Aufgabe 1: anzahlWoerter
    // ============================================================

    @Test
    @DisplayName("A1: Wörter zählen – 'Hallo Welt' = 2")
    void anzahlWoerter_zwei() {
        assertEquals(2, Lektion12_Aufgaben.anzahlWoerter("Hallo Welt"));
    }

    @Test
    @DisplayName("A1: Wörter zählen – drei Wörter")
    void anzahlWoerter_drei() {
        assertEquals(3, Lektion12_Aufgaben.anzahlWoerter("Java ist toll"));
    }

    @Test
    @DisplayName("A1: Wörter zählen – mit extra Leerzeichen")
    void anzahlWoerter_leerzeichen() {
        assertEquals(2, Lektion12_Aufgaben.anzahlWoerter("  Hallo   Welt  "),
                "Extra Leerzeichen sollen korrekt behandelt werden");
    }

    @Test
    @DisplayName("A1: Wörter zählen – leerer String = 0")
    void anzahlWoerter_leer() {
        assertEquals(0, Lektion12_Aufgaben.anzahlWoerter(""));
    }

    @Test
    @DisplayName("A1: Wörter zählen – nur Leerzeichen = 0")
    void anzahlWoerter_nurLeerzeichen() {
        assertEquals(0, Lektion12_Aufgaben.anzahlWoerter("   "));
    }

    // ============================================================
    //  Tests für Aufgabe 2: ersterGross
    // ============================================================

    @Test
    @DisplayName("A2: Erster gross – 'hallo' → 'Hallo'")
    void ersterGross_klein() {
        assertEquals("Hallo", Lektion12_Aufgaben.ersterGross("hallo"));
    }

    @Test
    @DisplayName("A2: Erster gross – 'JAVA' → 'Java'")
    void ersterGross_allGross() {
        assertEquals("Java", Lektion12_Aufgaben.ersterGross("JAVA"));
    }

    @Test
    @DisplayName("A2: Erster gross – einzelnes Zeichen")
    void ersterGross_einzeln() {
        assertEquals("A", Lektion12_Aufgaben.ersterGross("a"));
    }

    @Test
    @DisplayName("A2: Erster gross – leerer String bleibt leer")
    void ersterGross_leer() {
        assertEquals("", Lektion12_Aufgaben.ersterGross(""));
    }

    // ============================================================
    //  Tests für Aufgabe 3: istGueltigeEmail
    // ============================================================

    @Test
    @DisplayName("A3: E-Mail gültig – Standard-Adressen")
    void email_gueltig() {
        assertTrue(Lektion12_Aufgaben.istGueltigeEmail("user@example.com"));
        assertTrue(Lektion12_Aufgaben.istGueltigeEmail("name@firma.ch"));
        assertTrue(Lektion12_Aufgaben.istGueltigeEmail("test.test@domain.org"));
    }

    @Test
    @DisplayName("A3: E-Mail ungültig – fehlendes @")
    void email_keinAt() {
        assertFalse(Lektion12_Aufgaben.istGueltigeEmail("keinAtZeichen"));
    }

    @Test
    @DisplayName("A3: E-Mail ungültig – @ am Anfang")
    void email_atAmAnfang() {
        assertFalse(Lektion12_Aufgaben.istGueltigeEmail("@domain.com"));
    }

    @Test
    @DisplayName("A3: E-Mail ungültig – kein Domain-Teil")
    void email_ohneKeinDomain() {
        assertFalse(Lektion12_Aufgaben.istGueltigeEmail("user@"));
    }

    // ============================================================
    //  Tests für Aufgabe 4: anzahlVorkommen
    // ============================================================

    @Test
    @DisplayName("A4: Vorkommen – 'l' in 'Hallo Welt' = 3")
    void vorkommen_l() {
        assertEquals(3, Lektion12_Aufgaben.anzahlVorkommen("Hallo Welt", 'l'));
    }

    @Test
    @DisplayName("A4: Vorkommen – 'a' in 'aababc' = 3")
    void vorkommen_a() {
        assertEquals(3, Lektion12_Aufgaben.anzahlVorkommen("aababc", 'a'));
    }

    @Test
    @DisplayName("A4: Vorkommen – 'z' nicht vorhanden = 0")
    void vorkommen_nichtVorhanden() {
        assertEquals(0, Lektion12_Aufgaben.anzahlVorkommen("Java", 'z'));
    }

    @Test
    @DisplayName("A4: Vorkommen – leerer String = 0")
    void vorkommen_leer() {
        assertEquals(0, Lektion12_Aufgaben.anzahlVorkommen("", 'a'));
    }

    // ============================================================
    //  Tests für Aufgabe 5: umkehrenMitSB
    // ============================================================

    @Test
    @DisplayName("A5: Umkehren mit SB – 'Hallo' → 'ollaH'")
    void umkehren_hallo() {
        assertEquals("ollaH", Lektion12_Aufgaben.umkehrenMitSB("Hallo"));
    }

    @Test
    @DisplayName("A5: Umkehren mit SB – 'Java' → 'avaJ'")
    void umkehren_java() {
        assertEquals("avaJ", Lektion12_Aufgaben.umkehrenMitSB("Java"));
    }

    @Test
    @DisplayName("A5: Umkehren mit SB – leerer String bleibt leer")
    void umkehren_leer() {
        assertEquals("", Lektion12_Aufgaben.umkehrenMitSB(""));
    }

    // ============================================================
    //  Tests für Aufgabe 6: csvParsen
    // ============================================================

    @Test
    @DisplayName("A6: CSV-Parsen – Werte werden korrekt getrennt")
    void csv_dreispaltig() {
        String[] ergebnis = Lektion12_Aufgaben.csvParsen("Alice, 30, Zürich");
        assertEquals(3, ergebnis.length);
        assertEquals("Alice", ergebnis[0]);
        assertEquals("30", ergebnis[1]);
        assertEquals("Zürich", ergebnis[2]);
    }

    @Test
    @DisplayName("A6: CSV-Parsen – ohne Leerzeichen")
    void csv_ohneLeerzeichen() {
        String[] ergebnis = Lektion12_Aufgaben.csvParsen("Java,Python,C++");
        assertEquals(3, ergebnis.length);
        assertEquals("Java", ergebnis[0]);
        assertEquals("Python", ergebnis[1]);
        assertEquals("C++", ergebnis[2]);
    }

    @Test
    @DisplayName("A6: CSV-Parsen – einzelner Wert")
    void csv_einzeln() {
        String[] ergebnis = Lektion12_Aufgaben.csvParsen("Einzelwert");
        assertEquals(1, ergebnis.length);
        assertEquals("Einzelwert", ergebnis[0]);
    }
}

