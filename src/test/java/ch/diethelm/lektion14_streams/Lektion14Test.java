package ch.diethelm.lektion14_streams;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Lektion 14 – Lambda & Streams")
class Lektion14Test {

    // ============================================================
    //  Tests für Aufgabe 1: filterGerade
    // ============================================================

    @Test
    @DisplayName("A1: filterGerade – gerade Zahlen werden zurückgegeben")
    void filterGerade_normal() {
        List<Integer> ergebnis = Lektion14_Aufgaben.filterGerade(
                Arrays.asList(1, 2, 3, 4, 5, 6));
        assertEquals(Arrays.asList(2, 4, 6), ergebnis);
    }

    @Test
    @DisplayName("A1: filterGerade – keine geraden Zahlen → leere Liste")
    void filterGerade_keineGeraden() {
        List<Integer> ergebnis = Lektion14_Aufgaben.filterGerade(
                Arrays.asList(1, 3, 5));
        assertTrue(ergebnis.isEmpty());
    }

    @Test
    @DisplayName("A1: filterGerade – leere Liste → leere Liste")
    void filterGerade_leer() {
        List<Integer> ergebnis = Lektion14_Aufgaben.filterGerade(List.of());
        assertTrue(ergebnis.isEmpty());
    }

    // ============================================================
    //  Tests für Aufgabe 2: verdoppeln
    // ============================================================

    @Test
    @DisplayName("A2: verdoppeln – alle Werte werden verdoppelt")
    void verdoppeln_normal() {
        List<Integer> ergebnis = Lektion14_Aufgaben.verdoppeln(
                Arrays.asList(1, 2, 3));
        assertEquals(Arrays.asList(2, 4, 6), ergebnis);
    }

    @Test
    @DisplayName("A2: verdoppeln – einzelner Wert")
    void verdoppeln_einzeln() {
        List<Integer> ergebnis = Lektion14_Aufgaben.verdoppeln(List.of(5));
        assertEquals(List.of(10), ergebnis);
    }

    @Test
    @DisplayName("A2: verdoppeln – leere Liste → leere Liste")
    void verdoppeln_leer() {
        List<Integer> ergebnis = Lektion14_Aufgaben.verdoppeln(List.of());
        assertTrue(ergebnis.isEmpty());
    }

    // ============================================================
    //  Tests für Aufgabe 3: anzahlLaengerAls
    // ============================================================

    @Test
    @DisplayName("A3: anzahlLaengerAls – 3 Strings länger als 3")
    void anzahlLaengerAls_normal() {
        long anzahl = Lektion14_Aufgaben.anzahlLaengerAls(
                Arrays.asList("Hi", "Hallo", "Welt", "Java"), 3);
        assertEquals(3L, anzahl, "Hallo (5), Welt (4), Java (4) sind länger als 3");
    }

    @Test
    @DisplayName("A3: anzahlLaengerAls – keiner länger als 5 → 0")
    void anzahlLaengerAls_keiner() {
        long anzahl = Lektion14_Aufgaben.anzahlLaengerAls(
                Arrays.asList("A", "BB", "CCC"), 5);
        assertEquals(0L, anzahl);
    }

    @Test
    @DisplayName("A3: anzahlLaengerAls – leere Liste → 0")
    void anzahlLaengerAls_leer() {
        long anzahl = Lektion14_Aufgaben.anzahlLaengerAls(List.of(), 3);
        assertEquals(0L, anzahl);
    }

    // ============================================================
    //  Tests für Aufgabe 4: sortiertGross
    // ============================================================

    @Test
    @DisplayName("A4: sortiertGross – alphabetisch sortiert und in Großbuchstaben")
    void sortiertGross_normal() {
        List<String> ergebnis = Lektion14_Aufgaben.sortiertGross(
                Arrays.asList("Charlie", "Alice", "Bob"));
        assertEquals(Arrays.asList("ALICE", "BOB", "CHARLIE"), ergebnis);
    }

    @Test
    @DisplayName("A4: sortiertGross – bereits sortiert bleibt korrekt")
    void sortiertGross_bereits() {
        List<String> ergebnis = Lektion14_Aufgaben.sortiertGross(
                Arrays.asList("Anna", "Bea", "Clara"));
        assertEquals(Arrays.asList("ANNA", "BEA", "CLARA"), ergebnis);
    }

    @Test
    @DisplayName("A4: sortiertGross – leere Liste → leere Liste")
    void sortiertGross_leer() {
        List<String> ergebnis = Lektion14_Aufgaben.sortiertGross(List.of());
        assertTrue(ergebnis.isEmpty());
    }

    // ============================================================
    //  Tests für Aufgabe 5: durchschnitt
    // ============================================================

    @Test
    @DisplayName("A5: durchschnitt – [1.0, 2.0, 3.0] = 2.0")
    void durchschnitt_drei() {
        assertEquals(2.0, Lektion14_Aufgaben.durchschnitt(
                Arrays.asList(1.0, 2.0, 3.0)), 1e-9);
    }

    @Test
    @DisplayName("A5: durchschnitt – [10.0, 20.0] = 15.0")
    void durchschnitt_zwei() {
        assertEquals(15.0, Lektion14_Aufgaben.durchschnitt(
                Arrays.asList(10.0, 20.0)), 1e-9);
    }

    @Test
    @DisplayName("A5: durchschnitt – leere Liste = 0.0")
    void durchschnitt_leer() {
        assertEquals(0.0, Lektion14_Aufgaben.durchschnitt(List.of()), 1e-9);
    }

    // ============================================================
    //  Tests für Aufgabe 6: gruppiereNachLaenge
    // ============================================================

    @Test
    @DisplayName("A6: gruppiereNachLaenge – korrekte Gruppierung")
    void gruppiereNachLaenge_normal() {
        Map<Integer, List<String>> ergebnis = Lektion14_Aufgaben.gruppiereNachLaenge(
                Arrays.asList("Hi", "Du", "Java", "ist", "toll"));
        assertEquals(2, ergebnis.get(2).size(), "2 Wörter mit Länge 2");
        assertTrue(ergebnis.get(2).containsAll(Arrays.asList("Hi", "Du")));
        assertEquals(1, ergebnis.get(3).size(), "1 Wort mit Länge 3");
        assertTrue(ergebnis.get(3).contains("ist"));
        assertEquals(2, ergebnis.get(4).size(), "2 Wörter mit Länge 4");
        assertTrue(ergebnis.get(4).containsAll(Arrays.asList("Java", "toll")));
    }

    @Test
    @DisplayName("A6: gruppiereNachLaenge – alle gleich lang")
    void gruppiereNachLaenge_gleichLang() {
        Map<Integer, List<String>> ergebnis = Lektion14_Aufgaben.gruppiereNachLaenge(
                Arrays.asList("abc", "def", "ghi"));
        assertEquals(1, ergebnis.size(), "Nur eine Gruppe (Länge 3)");
        assertEquals(3, ergebnis.get(3).size());
    }

    @Test
    @DisplayName("A6: gruppiereNachLaenge – leere Liste → leere Map")
    void gruppiereNachLaenge_leer() {
        Map<Integer, List<String>> ergebnis = Lektion14_Aufgaben.gruppiereNachLaenge(List.of());
        assertTrue(ergebnis.isEmpty());
    }
}

