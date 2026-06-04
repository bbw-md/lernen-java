package ch.diethelm.lektion17_generics;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Lektion 17 – Generics")
class Lektion17Test {

    // ============================================================
    //  Tests für Aufgabe 1: maximum
    // ============================================================

    @Test
    @DisplayName("A1: maximum – Integer: 3 und 7 → 7")
    void maximum_integer() {
        assertEquals(7, Lektion17_Aufgaben.maximum(3, 7));
    }

    @Test
    @DisplayName("A1: maximum – Integer: beide gleich")
    void maximum_gleich() {
        assertEquals(5, Lektion17_Aufgaben.maximum(5, 5));
    }

    @Test
    @DisplayName("A1: maximum – String: lexikografisch")
    void maximum_string() {
        assertEquals("Bea", Lektion17_Aufgaben.maximum("Anna", "Bea"));
    }

    @Test
    @DisplayName("A1: maximum – Double: 3.14 und 2.71")
    void maximum_double() {
        assertEquals(3.14, Lektion17_Aufgaben.maximum(3.14, 2.71), 1e-9);
    }

    // ============================================================
    //  Tests für Aufgabe 2: umkehren
    // ============================================================

    @Test
    @DisplayName("A2: umkehren – [1, 2, 3] → [3, 2, 1]")
    void umkehren_integer() {
        List<Integer> ergebnis = Lektion17_Aufgaben.umkehren(Arrays.asList(1, 2, 3));
        assertEquals(Arrays.asList(3, 2, 1), ergebnis);
    }

    @Test
    @DisplayName("A2: umkehren – Strings")
    void umkehren_string() {
        List<String> ergebnis = Lektion17_Aufgaben.umkehren(Arrays.asList("A", "B", "C"));
        assertEquals(Arrays.asList("C", "B", "A"), ergebnis);
    }

    @Test
    @DisplayName("A2: umkehren – leere Liste → leere Liste")
    void umkehren_leer() {
        List<Integer> ergebnis = Lektion17_Aufgaben.umkehren(List.of());
        assertTrue(ergebnis.isEmpty());
    }

    @Test
    @DisplayName("A2: umkehren – Original bleibt unverändert")
    void umkehren_originalUnveraendert() {
        List<Integer> original = new ArrayList<>(Arrays.asList(1, 2, 3));
        Lektion17_Aufgaben.umkehren(original);
        assertEquals(Arrays.asList(1, 2, 3), original,
                "Die Originalliste darf nicht verändert werden");
    }

    // ============================================================
    //  Tests für Aufgabe 3: erstesOderDefault
    // ============================================================

    @Test
    @DisplayName("A3: erstesOderDefault – gibt erstes Element zurück")
    void erstesOderDefault_vorhanden() {
        assertEquals(5, Lektion17_Aufgaben.erstesOderDefault(Arrays.asList(5, 2, 8), 0));
    }

    @Test
    @DisplayName("A3: erstesOderDefault – leere Liste → Standardwert")
    void erstesOderDefault_leer() {
        assertEquals(0, Lektion17_Aufgaben.erstesOderDefault(List.of(), 0));
    }

    @Test
    @DisplayName("A3: erstesOderDefault – String-Standardwert")
    void erstesOderDefault_stringDefault() {
        assertEquals("leer", Lektion17_Aufgaben.erstesOderDefault(
                new ArrayList<String>(), "leer"));
    }

    // ============================================================
    //  Tests für Aufgabe 4: summe
    // ============================================================

    @Test
    @DisplayName("A4: summe – Integer-Liste: [1, 2, 3, 4, 5] = 15.0")
    void summe_integer() {
        assertEquals(15.0, Lektion17_Aufgaben.summe(Arrays.asList(1, 2, 3, 4, 5)), 1e-9);
    }

    @Test
    @DisplayName("A4: summe – Double-Liste: [1.5, 2.5, 3.0] = 7.0")
    void summe_double() {
        assertEquals(7.0, Lektion17_Aufgaben.summe(Arrays.asList(1.5, 2.5, 3.0)), 1e-9);
    }

    @Test
    @DisplayName("A4: summe – leere Liste = 0.0")
    void summe_leer() {
        assertEquals(0.0, Lektion17_Aufgaben.summe(List.of()), 1e-9);
    }

    // ============================================================
    //  Tests für Aufgabe 5: Stack<T>
    // ============================================================

    @Test
    @DisplayName("A5: Stack – push und pop (LIFO-Reihenfolge)")
    void stack_pushPop() {
        Lektion17_Aufgaben.Stack<Integer> stack = new Lektion17_Aufgaben.Stack<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        assertEquals(3, stack.pop(), "pop() soll das zuletzt eingefügte Element liefern");
        assertEquals(2, stack.pop());
        assertEquals(1, stack.pop());
    }

    @Test
    @DisplayName("A5: Stack – peek ändert die Grösse nicht")
    void stack_peek() {
        Lektion17_Aufgaben.Stack<String> stack = new Lektion17_Aufgaben.Stack<>();
        stack.push("A");
        stack.push("B");
        assertEquals("B", stack.peek(), "peek() soll das oberste Element zeigen");
        assertEquals(2, stack.size(), "Nach peek() darf die Grösse nicht kleiner werden");
    }

    @Test
    @DisplayName("A5: Stack – isEmpty und size")
    void stack_isEmptyUndSize() {
        Lektion17_Aufgaben.Stack<Double> stack = new Lektion17_Aufgaben.Stack<>();
        assertTrue(stack.isEmpty(), "Neuer Stack ist leer");
        assertEquals(0, stack.size());

        stack.push(1.0);
        assertFalse(stack.isEmpty());
        assertEquals(1, stack.size());

        stack.push(2.0);
        assertEquals(2, stack.size());
    }

    @Test
    @DisplayName("A5: Stack – pop auf leerem Stack → null")
    void stack_popLeer() {
        Lektion17_Aufgaben.Stack<Integer> stack = new Lektion17_Aufgaben.Stack<>();
        assertNull(stack.pop(), "pop() auf leerem Stack soll null zurückgeben");
    }

    @Test
    @DisplayName("A5: Stack – peek auf leerem Stack → null")
    void stack_peekLeer() {
        Lektion17_Aufgaben.Stack<Integer> stack = new Lektion17_Aufgaben.Stack<>();
        assertNull(stack.peek(), "peek() auf leerem Stack soll null zurückgeben");
    }

    // ============================================================
    //  Tests für Aufgabe 6: mapUmkehren
    // ============================================================

    @Test
    @DisplayName("A6: mapUmkehren – Schlüssel und Werte werden getauscht")
    void mapUmkehren_normal() {
        Map<String, Integer> original = new LinkedHashMap<>();
        original.put("a", 1);
        original.put("b", 2);

        Map<Integer, String> umgekehrt = Lektion17_Aufgaben.mapUmkehren(original);

        assertEquals(2, umgekehrt.size());
        assertEquals("a", umgekehrt.get(1));
        assertEquals("b", umgekehrt.get(2));
    }

    @Test
    @DisplayName("A6: mapUmkehren – einzelner Eintrag")
    void mapUmkehren_einzeln() {
        Map<Integer, String> original = Map.of(42, "Antwort");
        Map<String, Integer> umgekehrt = Lektion17_Aufgaben.mapUmkehren(original);
        assertEquals(42, umgekehrt.get("Antwort"));
    }

    @Test
    @DisplayName("A6: mapUmkehren – leere Map bleibt leer")
    void mapUmkehren_leer() {
        Map<String, Integer> leer = Map.of();
        Map<Integer, String> ergebnis = Lektion17_Aufgaben.mapUmkehren(leer);
        assertTrue(ergebnis.isEmpty());
    }
}

