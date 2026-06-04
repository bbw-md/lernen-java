package ch.diethelm.lektion19_unittesting;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * ============================================================
 *  LEKTION 19 – DEINE AUFGABE: Tests schreiben!
 * ============================================================
 *
 *  In dieser Datei bist DU dran: Schreibe vollständige JUnit-Tests
 *  für die Klasse Lektion19_Aufgaben.Textverarbeitung.
 *
 *  Die Klasse Textverarbeitung ist BEREITS IMPLEMENTIERT.
 *  Deine Aufgabe ist es, jeden TODO-Test sinnvoll zu befüllen.
 *
 *  Orientiere dich an Lektion19_BeispielTest.java als Vorlage!
 *
 *  Methoden der Klasse Textverarbeitung:
 *   - int   anzahlWoerter(String text)
 *   - String umkehren(String text)
 *   - boolean istPalindrom(String text)
 *   - int   zeichenVorkommen(String text, char zeichen)
 *   - String laengsesWort(String text)
 */
@DisplayName("Lektion 19 – Textverarbeitung (Deine Tests)")
class Lektion19Test {

    private Lektion19_Aufgaben.Textverarbeitung tv;

    @BeforeEach
    void setUp() {
        // TODO: Erstelle ein neues Textverarbeitung-Objekt
        //   tv = new Lektion19_Aufgaben.Textverarbeitung();
    }

    // ============================================================
    //  AUFGABE 1 – Tests für: anzahlWoerter(String text)
    // ============================================================

    @Test
    @DisplayName("A1: anzahlWoerter – 'Hallo Welt' hat 2 Wörter")
    void anzahlWoerter_zweiWorte() {
        // TODO: Arrange, Act, Assert
        //   Erwartetes Ergebnis: 2
        //   Tipp: assertEquals(erwartet, tv.anzahlWoerter("Hallo Welt"));
        fail("TODO: Test implementieren");
    }

    @Test
    @DisplayName("A1: anzahlWoerter – leerer String = 0")
    void anzahlWoerter_leerString() {
        // TODO: Teste mit leerem String ""
        fail("TODO: Test implementieren");
    }

    @Test
    @DisplayName("A1: anzahlWoerter – nur Leerzeichen = 0")
    void anzahlWoerter_nurLeerzeichen() {
        // TODO: Teste mit "   " (nur Leerzeichen)
        fail("TODO: Test implementieren");
    }

    @Test
    @DisplayName("A1: anzahlWoerter – extra Leerzeichen werden ignoriert")
    void anzahlWoerter_extraLeerzeichen() {
        // TODO: Teste mit "  Hallo   Welt  " → 2 Wörter
        fail("TODO: Test implementieren");
    }

    // ============================================================
    //  AUFGABE 2 – Tests für: umkehren(String text)
    // ============================================================

    @Test
    @DisplayName("A2: umkehren – 'Java' → 'avaJ'")
    void umkehren_normal() {
        // TODO: Teste das Umkehren eines Strings
        fail("TODO: Test implementieren");
    }

    @Test
    @DisplayName("A2: umkehren – leerer String bleibt leer")
    void umkehren_leerString() {
        // TODO: Teste mit ""
        fail("TODO: Test implementieren");
    }

    @Test
    @DisplayName("A2: umkehren – null → leerer String")
    void umkehren_null() {
        // TODO: Teste mit null als Eingabe
        fail("TODO: Test implementieren");
    }

    // ============================================================
    //  AUFGABE 3 – Tests für: istPalindrom(String text)
    // ============================================================

    @Test
    @DisplayName("A3: istPalindrom – 'racecar' ist Palindrom")
    void palindrom_racecar() {
        // TODO: Teste mit "racecar"
        fail("TODO: Test implementieren");
    }

    @Test
    @DisplayName("A3: istPalindrom – Gross-/Kleinschreibung egal")
    void palindrom_grossKlein() {
        // TODO: Teste mit "Racecar" oder "RACECAR"
        fail("TODO: Test implementieren");
    }

    @Test
    @DisplayName("A3: istPalindrom – 'Java' ist kein Palindrom")
    void palindrom_keinPalindrom() {
        // TODO: Teste mit einem Nicht-Palindrom
        fail("TODO: Test implementieren");
    }

    // Bonus: @ParameterizedTest für Palindrome
    @ParameterizedTest(name = "istPalindrom(\"{0}\") = true")
    @ValueSource(strings = { "a", "aa", "aba", "level", "madam", "racecar" })
    @DisplayName("A3: istPalindrom – bekannte Palindrome (@ParameterizedTest)")
    void palindrom_bekanntePalindrome(String wort) {
        // TODO: Ersetze fail() durch die korrekte Assertion
        fail("TODO: assertTrue(...) verwenden");
    }

    // ============================================================
    //  AUFGABE 4 – Tests für: zeichenVorkommen(String text, char zeichen)
    // ============================================================

    @Test
    @DisplayName("A4: zeichenVorkommen – 'l' in 'Hallo Welt' = 3")
    void vorkommen_l() {
        // TODO: Erwartetes Ergebnis: 3
        fail("TODO: Test implementieren");
    }

    @Test
    @DisplayName("A4: zeichenVorkommen – Zeichen nicht vorhanden = 0")
    void vorkommen_nichtVorhanden() {
        // TODO: Suche nach einem Zeichen das nicht vorkommt
        fail("TODO: Test implementieren");
    }

    @Test
    @DisplayName("A4: zeichenVorkommen – leerer String = 0")
    void vorkommen_leerString() {
        // TODO: Teste mit leerem String
        fail("TODO: Test implementieren");
    }

    // ============================================================
    //  AUFGABE 5 – Tests für: laengsesWort(String text)
    // ============================================================

    @Test
    @DisplayName("A5: laengsesWort – findet das längste Wort")
    void laengsesWort_normal() {
        // TODO: Teste mit "Java ist fantastisch" → "fantastisch"
        fail("TODO: Test implementieren");
    }

    @Test
    @DisplayName("A5: laengsesWort – einzelnes Wort")
    void laengsesWort_einzeln() {
        // TODO: Teste mit einem einzelnen Wort
        fail("TODO: Test implementieren");
    }

    @Test
    @DisplayName("A5: laengsesWort – leerer Text → leerer String")
    void laengsesWort_leer() {
        // TODO: Teste mit leerem String
        fail("TODO: Test implementieren");
    }

    // ============================================================
    //  BONUS: @Nested – Randwerte für Textverarbeitung
    // ============================================================

    @Nested
    @DisplayName("Randwerte und Spezialfälle")
    class Randwerte {

        @Test
        @DisplayName("Einzelnes Zeichen: anzahlWoerter = 1")
        void anzahlWoerter_einzelnesZeichen() {
            // TODO: Teste anzahlWoerter("x") → 1
            fail("TODO: Test implementieren");
        }

        @Test
        @DisplayName("Palindrom: einzelnes Zeichen ist immer Palindrom")
        void palindrom_einzelnesZeichen() {
            // TODO: Jedes einzelne Zeichen ist ein Palindrom
            fail("TODO: Test implementieren");
        }
    }
}

