package ch.diethelm.lektion11_collections;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Lektion 11 – Collections")
class Lektion11Test {

    // ============================================================
    //  Tests für Aufgabe 1: duplikateEntfernen
    // ============================================================

    @Test
    @DisplayName("A1: Duplikate entfernen – Duplikate werden entfernt")
    void duplikateEntfernen_mitDuplikaten() {
        List<Integer> ergebnis = Lektion11_Aufgaben.duplikateEntfernen(
                Arrays.asList(1, 2, 2, 3, 3, 3));
        assertEquals(3, ergebnis.size(), "Es sollen 3 eindeutige Elemente übrig bleiben");
        assertTrue(ergebnis.containsAll(Arrays.asList(1, 2, 3)));
    }

    @Test
    @DisplayName("A1: Duplikate entfernen – alle gleich → eines übrig")
    void duplikateEntfernen_alleGleich() {
        List<Integer> ergebnis = Lektion11_Aufgaben.duplikateEntfernen(
                Arrays.asList(5, 5, 5));
        assertEquals(1, ergebnis.size());
        assertTrue(ergebnis.contains(5));
    }

    @Test
    @DisplayName("A1: Duplikate entfernen – leere Liste")
    void duplikateEntfernen_leer() {
        List<Integer> ergebnis = Lektion11_Aufgaben.duplikateEntfernen(new ArrayList<>());
        assertTrue(ergebnis.isEmpty());
    }

    // ============================================================
    //  Tests für Aufgabe 2: woerterZaehlen
    // ============================================================

    @Test
    @DisplayName("A2: Wörter zählen – verschiedene Wörter")
    void woerterZaehlen_verschieden() {
        Map<String, Integer> map = Lektion11_Aufgaben.woerterZaehlen(
                Arrays.asList("Hallo", "Welt", "hallo"));
        assertEquals(2, map.get("hallo"), "hallo soll 2 Mal vorkommen");
        assertEquals(1, map.get("welt"), "welt soll 1 Mal vorkommen");
    }

    @Test
    @DisplayName("A2: Wörter zählen – Gross-/Kleinschreibung ignoriert")
    void woerterZaehlen_grossklein() {
        Map<String, Integer> map = Lektion11_Aufgaben.woerterZaehlen(
                Arrays.asList("Java", "java", "JAVA"));
        assertEquals(3, map.get("java"),
                "Alle Varianten sollen als 'java' gezählt werden");
    }

    @Test
    @DisplayName("A2: Wörter zählen – leere Liste")
    void woerterZaehlen_leer() {
        Map<String, Integer> map = Lektion11_Aufgaben.woerterZaehlen(new ArrayList<>());
        assertTrue(map.isEmpty());
    }

    // ============================================================
    //  Tests für Aufgabe 3: durchschnitt
    // ============================================================

    @Test
    @DisplayName("A3: Durchschnitt – [1,2,3,4,5] = 3.0")
    void durchschnitt_normal() {
        assertEquals(3.0, Lektion11_Aufgaben.durchschnitt(Arrays.asList(1, 2, 3, 4, 5)), 1e-6);
    }

    @Test
    @DisplayName("A3: Durchschnitt – [10, 20] = 15.0")
    void durchschnitt_zwei() {
        assertEquals(15.0, Lektion11_Aufgaben.durchschnitt(Arrays.asList(10, 20)), 1e-6);
    }

    @Test
    @DisplayName("A3: Durchschnitt – leere Liste = 0.0")
    void durchschnitt_leer() {
        assertEquals(0.0, Lektion11_Aufgaben.durchschnitt(new ArrayList<>()), 1e-6);
    }

    // ============================================================
    //  Tests für Aufgabe 4: schnittmenge
    // ============================================================

    @Test
    @DisplayName("A4: Schnittmenge – gemeinsame Elemente")
    void schnittmenge_gemeinsam() {
        Set<Integer> ergebnis = Lektion11_Aufgaben.schnittmenge(
                Arrays.asList(1, 2, 3, 4),
                Arrays.asList(3, 4, 5, 6));
        assertEquals(2, ergebnis.size());
        assertTrue(ergebnis.containsAll(Arrays.asList(3, 4)));
    }

    @Test
    @DisplayName("A4: Schnittmenge – keine gemeinsamen Elemente")
    void schnittmenge_keine() {
        Set<Integer> ergebnis = Lektion11_Aufgaben.schnittmenge(
                Arrays.asList(1, 2),
                Arrays.asList(3, 4));
        assertTrue(ergebnis.isEmpty());
    }

    @Test
    @DisplayName("A4: Schnittmenge – Duplikate in Input werden ignoriert")
    void schnittmenge_duplikate() {
        Set<Integer> ergebnis = Lektion11_Aufgaben.schnittmenge(
                Arrays.asList(1, 2, 2, 3),
                Arrays.asList(2, 2, 4));
        assertEquals(1, ergebnis.size());
        assertTrue(ergebnis.contains(2));
    }

    // ============================================================
    //  Tests für Aufgabe 5: telefonbuchErstellen
    // ============================================================

    @Test
    @DisplayName("A5: Telefonbuch – wird korrekt erstellt")
    void telefonbuch_erstellen() {
        Map<String, String> buch = Lektion11_Aufgaben.telefonbuchErstellen(
                Arrays.asList("Alice", "Bob"),
                Arrays.asList("079 111", "079 222"));
        assertEquals("079 111", buch.get("Alice"));
        assertEquals("079 222", buch.get("Bob"));
        assertEquals(2, buch.size());
    }

    @Test
    @DisplayName("A5: Telefonbuch – leere Listen")
    void telefonbuch_leer() {
        Map<String, String> buch = Lektion11_Aufgaben.telefonbuchErstellen(
                new ArrayList<>(), new ArrayList<>());
        assertTrue(buch.isEmpty());
    }

    // ============================================================
    //  Tests für Aufgabe 6: geradeSortiert
    // ============================================================

    @Test
    @DisplayName("A6: Gerade sortiert – filtert und sortiert korrekt")
    void geradeSortiert_normal() {
        List<Integer> ergebnis = Lektion11_Aufgaben.geradeSortiert(
                Arrays.asList(5, 2, 8, 1, 4, 6));
        assertEquals(Arrays.asList(2, 4, 6, 8), ergebnis,
                "Erwartete sortierte Liste mit geraden Zahlen: [2, 4, 6, 8]");
    }

    @Test
    @DisplayName("A6: Gerade sortiert – keine geraden Zahlen → leere Liste")
    void geradeSortiert_keineGeraden() {
        List<Integer> ergebnis = Lektion11_Aufgaben.geradeSortiert(
                Arrays.asList(1, 3, 5));
        assertTrue(ergebnis.isEmpty());
    }

    @Test
    @DisplayName("A6: Gerade sortiert – leere Liste")
    void geradeSortiert_leer() {
        List<Integer> ergebnis = Lektion11_Aufgaben.geradeSortiert(new ArrayList<>());
        assertTrue(ergebnis.isEmpty());
    }
}

