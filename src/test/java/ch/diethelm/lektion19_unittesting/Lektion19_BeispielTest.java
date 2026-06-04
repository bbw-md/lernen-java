package ch.diethelm.lektion19_unittesting;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * ============================================================
 *  LEKTION 19 – BEISPIEL: Vollständige JUnit-5-Testklasse
 * ============================================================
 *
 *  Diese Testklasse dient als LERNBEISPIEL.
 *  Sie testet Lektion19_Aufgaben.Rechner und zeigt dabei
 *  alle wichtigen JUnit-5-Features.
 *
 *  Alle Tests hier sind bereits vollständig implementiert
 *  und sollten GRÜN sein. Lies sie sorgfältig!
 */
@DisplayName("📚 Lernbeispiel: Vollständiger JUnit-5-Test für Rechner")
class Lektion19_BeispielTest {

    // ============================================================
    //  @BeforeEach und @AfterEach
    // ============================================================

    // Das Rechner-Objekt für alle Tests
    private Lektion19_Aufgaben.Rechner rechner;

    @BeforeEach
    void setUp() {
        // Wird VOR JEDEM einzelnen Test ausgeführt.
        // Jeder Test bekommt so ein frisches Objekt → keine Abhängigkeiten!
        rechner = new Lektion19_Aufgaben.Rechner();
        // System.out.println("  [setUp] Neues Rechner-Objekt erstellt");
    }

    @AfterEach
    void tearDown() {
        // Wird NACH JEDEM einzelnen Test ausgeführt.
        // Hier könnte man Ressourcen freigeben (z.B. Dateien schliessen).
        rechner = null;
    }

    // ============================================================
    //  @BeforeAll und @AfterAll (statisch, laufen einmal pro Klasse)
    // ============================================================

    @BeforeAll
    static void klasseStarten() {
        System.out.println("  [BeforeAll] Testklasse wird gestartet...");
    }

    @AfterAll
    static void klasseBeenden() {
        System.out.println("  [AfterAll] Alle Tests abgeschlossen.");
    }

    // ============================================================
    //  Einfache Tests mit AAA-Muster
    // ============================================================

    @Test
    @DisplayName("addieren: 3 + 4 = 7")
    void addieren_positiveZahlen() {
        // 🔵 Arrange – Testdaten vorbereiten
        int a = 3;
        int b = 4;
        int erwartet = 7;

        // 🟡 Act – Methode aufrufen
        int ergebnis = rechner.addieren(a, b);

        // 🔴 Assert – Ergebnis prüfen
        assertEquals(erwartet, ergebnis,
                "3 + 4 soll 7 ergeben");
    }

    @Test
    @DisplayName("addieren: negative Zahlen")
    void addieren_negativeZahlen() {
        assertEquals(-3, rechner.addieren(-5, 2));
    }

    @Test
    @DisplayName("addieren: Null addieren")
    void addieren_mitNull() {
        assertEquals(5, rechner.addieren(5, 0));
    }

    @Test
    @DisplayName("subtrahieren: 10 - 4 = 6")
    void subtrahieren_normal() {
        assertEquals(6, rechner.subtrahieren(10, 4));
    }

    @Test
    @DisplayName("multiplizieren: 3 × 4 = 12")
    void multiplizieren_normal() {
        assertEquals(12, rechner.multiplizieren(3, 4));
    }

    // ============================================================
    //  assertThrows – Exceptions testen
    // ============================================================

    @Test
    @DisplayName("dividieren: Division durch Null → ArithmeticException")
    void dividieren_durchNull() {
        // assertThrows prüft, dass eine bestimmte Exception geworfen wird
        ArithmeticException ex = assertThrows(
                ArithmeticException.class,
                () -> rechner.dividieren(10, 0),
                "Division durch 0 soll ArithmeticException werfen"
        );

        // Optional: auch die Fehlermeldung prüfen
        assertTrue(ex.getMessage().contains("Null"),
                "Fehlermeldung soll 'Null' enthalten");
    }

    @Test
    @DisplayName("ggt: negative Zahl → IllegalArgumentException")
    void ggt_negativeZahl() {
        assertThrows(IllegalArgumentException.class,
                () -> rechner.ggt(-1, 5));
    }

    // ============================================================
    //  assertAll – Mehrere Assertions als Gruppe
    // ============================================================

    @Test
    @DisplayName("dividieren: verschiedene Divisionen")
    void dividieren_verschiedene() {
        // assertAll führt ALLE Assertions aus, auch wenn eine fehlschlägt.
        // So sieht man alle Fehler auf einmal!
        assertAll("Divisionen",
                () -> assertEquals(2.0,  rechner.dividieren(10, 5), 1e-9),
                () -> assertEquals(0.5,  rechner.dividieren(1, 2),  1e-9),
                () -> assertEquals(-3.0, rechner.dividieren(-6, 2), 1e-9)
        );
    }

    // ============================================================
    //  assertTrue / assertFalse / assertNull / assertNotNull
    // ============================================================

    @Test
    @DisplayName("istPrimzahl: verschiedene Prüfungen")
    void istPrimzahl_assertions() {
        assertTrue(rechner.istPrimzahl(2),  "2 ist eine Primzahl");
        assertTrue(rechner.istPrimzahl(7),  "7 ist eine Primzahl");
        assertTrue(rechner.istPrimzahl(97), "97 ist eine Primzahl");

        assertFalse(rechner.istPrimzahl(0),  "0 ist keine Primzahl");
        assertFalse(rechner.istPrimzahl(1),  "1 ist keine Primzahl");
        assertFalse(rechner.istPrimzahl(9),  "9 ist keine Primzahl (3×3)");
        assertFalse(rechner.istPrimzahl(-5), "Negative Zahlen sind keine Primzahlen");
    }

    // ============================================================
    //  @ParameterizedTest – viele Werte testen, ein Test-Code
    // ============================================================

    @ParameterizedTest(name = "istPrimzahl({0}) = true")
    @ValueSource(ints = { 2, 3, 5, 7, 11, 13, 17, 19, 23 })
    @DisplayName("istPrimzahl – bekannte Primzahlen")
    void istPrimzahl_bekanntePrimzahlen(int zahl) {
        // Dieser Test läuft für JEDEN Wert in @ValueSource einmal!
        assertTrue(rechner.istPrimzahl(zahl),
                zahl + " muss eine Primzahl sein");
    }

    @ParameterizedTest(name = "istPrimzahl({0}) = false")
    @ValueSource(ints = { 0, 1, 4, 6, 8, 9, 10, 15 })
    @DisplayName("istPrimzahl – keine Primzahlen")
    void istPrimzahl_keinePrimzahlen(int zahl) {
        assertFalse(rechner.istPrimzahl(zahl),
                zahl + " darf keine Primzahl sein");
    }

    @ParameterizedTest(name = "ggt({0}, {1}) = {2}")
    @CsvSource({
            "12, 8,  4",
            "15, 10, 5",
            "7,  13, 1",    // Teilerfremd → GGT = 1
            "100, 25, 25"
    })
    @DisplayName("ggt – bekannte Ergebnisse")
    void ggt_bekannteFaelle(int a, int b, int erwartet) {
        // @CsvSource liefert mehrere Parameter pro Testfall
        assertEquals(erwartet, rechner.ggt(a, b),
                "ggt(" + a + ", " + b + ") soll " + erwartet + " sein");
    }

    // ============================================================
    //  @Nested – Testklassen strukturieren
    // ============================================================

    @Nested
    @DisplayName("addieren – Randwerte")
    class AddierenRandwerte {

        @Test
        @DisplayName("Maximaler Integer-Wert (Integer.MAX_VALUE)")
        void addieren_maxValue() {
            // Integer.MAX_VALUE + 1 → Overflow (Java wraps around)
            int ergebnis = rechner.addieren(Integer.MAX_VALUE, 1);
            assertEquals(Integer.MIN_VALUE, ergebnis,
                    "Integer-Overflow ist bekanntes Verhalten");
        }

        @Test
        @DisplayName("Zwei negative Zahlen")
        void addieren_beidNegativ() {
            assertEquals(-7, rechner.addieren(-3, -4));
        }

        @Test
        @DisplayName("0 + 0 = 0")
        void addieren_beidNull() {
            assertEquals(0, rechner.addieren(0, 0));
        }
    }

    @Nested
    @DisplayName("ggt – Spezialfälle")
    class GgtSpezialfaelle {

        @Test
        @DisplayName("ggt einer Zahl mit sich selbst")
        void ggt_mitSichSelbst() {
            assertEquals(12, rechner.ggt(12, 12));
        }

        @Test
        @DisplayName("ggt von 1 mit beliebiger Zahl = 1")
        void ggt_mitEins() {
            assertEquals(1, rechner.ggt(1, 17));
            assertEquals(1, rechner.ggt(13, 1));
        }
    }
}

