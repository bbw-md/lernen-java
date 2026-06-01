package ch.diethelm.lektion10_exceptions;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Lektion 10 – Exception Handling")
class Lektion10Test {

    private static final double DELTA = 1e-6;

    // ============================================================
    //  Tests für Aufgabe 1: sicherTeilen
    // ============================================================

    @Test
    @DisplayName("A1: Sicher Teilen – korrekte Division")
    void sicherTeilen_korrekt() {
        assertEquals(5.0, Lektion10_Aufgaben.sicherTeilen(10.0, 2.0), DELTA);
        assertEquals(3.5, Lektion10_Aufgaben.sicherTeilen(7.0, 2.0), DELTA);
    }

    @Test
    @DisplayName("A1: Sicher Teilen – Division durch 0 wirft Exception")
    void sicherTeilen_durchNull() {
        assertThrows(IllegalArgumentException.class,
                () -> Lektion10_Aufgaben.sicherTeilen(5.0, 0.0),
                "Bei Division durch 0 muss eine IllegalArgumentException geworfen werden");
    }

    @Test
    @DisplayName("A1: Sicher Teilen – Fehlermeldung enthält Hinweis")
    void sicherTeilen_fehlermeldung() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> Lektion10_Aufgaben.sicherTeilen(1.0, 0.0));
        assertNotNull(ex.getMessage(), "Die Exception soll eine Nachricht haben");
    }

    // ============================================================
    //  Tests für Aufgabe 2: sicherParsen
    // ============================================================

    @Test
    @DisplayName("A2: Sicher Parsen – gültiger String")
    void sicherParsen_gueltig() {
        assertEquals(42, Lektion10_Aufgaben.sicherParsen("42", 0));
        assertEquals(-7, Lektion10_Aufgaben.sicherParsen("-7", 0));
    }

    @Test
    @DisplayName("A2: Sicher Parsen – ungültiger String → Standardwert")
    void sicherParsen_ungueltig() {
        assertEquals(0, Lektion10_Aufgaben.sicherParsen("abc", 0));
        assertEquals(-1, Lektion10_Aufgaben.sicherParsen("", -1));
        assertEquals(99, Lektion10_Aufgaben.sicherParsen("xyz", 99));
    }

    // ============================================================
    //  Tests für Aufgabe 3: sicherZugriff
    // ============================================================

    @Test
    @DisplayName("A3: Sicher Zugriff – gültiger Index")
    void sicherZugriff_gueltig() {
        int[] zahlen = {10, 20, 30};
        assertEquals(10, Lektion10_Aufgaben.sicherZugriff(zahlen, 0));
        assertEquals(20, Lektion10_Aufgaben.sicherZugriff(zahlen, 1));
        assertEquals(30, Lektion10_Aufgaben.sicherZugriff(zahlen, 2));
    }

    @Test
    @DisplayName("A3: Sicher Zugriff – ungültiger Index → -1")
    void sicherZugriff_ungueltig() {
        int[] zahlen = {10, 20, 30};
        assertEquals(-1, Lektion10_Aufgaben.sicherZugriff(zahlen, 5),
                "Index ausserhalb → -1 erwartert");
        assertEquals(-1, Lektion10_Aufgaben.sicherZugriff(zahlen, -1),
                "Negativer Index → -1 erwartet");
    }

    // ============================================================
    //  Tests für Aufgabe 4: alterValidieren
    // ============================================================

    @Test
    @DisplayName("A4: Alter validieren – gültige Alters")
    void alterValidieren_gueltig() {
        assertEquals(25, Lektion10_Aufgaben.alterValidieren(25));
        assertEquals(0, Lektion10_Aufgaben.alterValidieren(0));
        assertEquals(150, Lektion10_Aufgaben.alterValidieren(150));
    }

    @Test
    @DisplayName("A4: Alter validieren – negatives Alter → Exception")
    void alterValidieren_negativ() {
        assertThrows(IllegalArgumentException.class,
                () -> Lektion10_Aufgaben.alterValidieren(-1));
    }

    @Test
    @DisplayName("A4: Alter validieren – Alter > 150 → Exception")
    void alterValidieren_zuGross() {
        assertThrows(IllegalArgumentException.class,
                () -> Lektion10_Aufgaben.alterValidieren(151));
    }

    // ============================================================
    //  Tests für Aufgabe 5: kontoAbheben
    // ============================================================

    @Test
    @DisplayName("A5: Konto abheben – erfolgreich, Restguthaben korrekt")
    void kontoAbheben_erfolgreich() throws UnzureichendesGuthabenException {
        double rest = Lektion10_Aufgaben.kontoAbheben(500.0, 200.0);
        assertEquals(300.0, rest, DELTA);
    }

    @Test
    @DisplayName("A5: Konto abheben – zu wenig Guthaben → Exception")
    void kontoAbheben_zuWenig() {
        assertThrows(UnzureichendesGuthabenException.class,
                () -> Lektion10_Aufgaben.kontoAbheben(100.0, 200.0),
                "Bei unzureichendem Guthaben muss die Exception geworfen werden");
    }

    @Test
    @DisplayName("A5: Konto abheben – Exception enthält fehlenden Betrag")
    void kontoAbheben_fehlenderBetrag() {
        UnzureichendesGuthabenException ex = assertThrows(
                UnzureichendesGuthabenException.class,
                () -> Lektion10_Aufgaben.kontoAbheben(100.0, 200.0));
        assertEquals(100.0, ex.getFehlenderBetrag(), DELTA,
                "Der fehlende Betrag soll 100.0 CHF sein");
    }
}

