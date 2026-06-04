package ch.diethelm.lektion14_streams;

import java.util.*;
import java.util.stream.*;

/**
 * ============================================================
 *  AUFGABEN – Lektion 14: Lambda & Streams
 * ============================================================
 *
 *  Implementiere alle Methoden mit Streams und Lambda-Ausdrücken.
 *  Vermeide klassische for-Schleifen – nutze die Stream-API.
 */
public class Lektion14_Aufgaben {

    // ============================================================
    //  AUFGABE 1 – Gerade Zahlen filtern
    // ============================================================

    /**
     * Gibt eine neue Liste zurück, die nur die geraden Zahlen enthält.
     * Die Reihenfolge der Elemente bleibt erhalten.
     *
     * Beispiele:
     *   filterGerade([1, 2, 3, 4, 5, 6]) → [2, 4, 6]
     *   filterGerade([1, 3, 5])          → []
     *   filterGerade([])                 → []
     *
     * Tipp: stream().filter(n -> ...).toList()
     *
     * @param zahlen Liste von Ganzzahlen
     * @return Neue Liste mit nur den geraden Zahlen
     */
    public static List<Integer> filterGerade(List<Integer> zahlen) {
        // Verwende stream().filter() um nur gerade Zahlen zurückzugeben
        return zahlen.stream()
                .filter(n -> n % 2 == 0) // Filtert nur gerade Zahlen
                .toList(); // Sammelt die Ergebnisse in einer neuen Liste;
    }

    // ============================================================
    //  AUFGABE 2 – Alle Werte verdoppeln
    // ============================================================

    /**
     * Gibt eine neue Liste zurück, in der alle Zahlen verdoppelt wurden.
     *
     * Beispiele:
     *   verdoppeln([1, 2, 3])    → [2, 4, 6]
     *   verdoppeln([5])          → [10]
     *   verdoppeln([])           → []
     *
     * Tipp: stream().map(n -> n * 2).toList()
     *
     * @param zahlen Liste von Ganzzahlen
     * @return Neue Liste mit verdoppelten Werten
     */
    public static List<Integer> verdoppeln(List<Integer> zahlen) {
        // TODO: Verwende stream().map() um alle Werte zu verdoppeln
        return zahlen.stream()
                .filter(n -> n * 2 >= 0) // Filtert nur Werte, die verdoppelt nicht negativ werden (optional, da alle Werte verdoppelt werden sollen);
                .toList();
    }

    // ============================================================
    //  AUFGABE 3 – Strings länger als Minimum zählen
    // ============================================================

    /**
     * Zählt, wie viele Strings in der Liste länger als minLaenge Zeichen sind.
     *
     * Beispiele:
     *   anzahlLaengerAls(["Hi", "Hallo", "Welt", "Java"], 3)  → 3  (Hallo, Welt, Java)
     *   anzahlLaengerAls(["A", "BB", "CCC"], 5)               → 0
     *   anzahlLaengerAls([], 3)                                → 0
     *
     * Tipp: stream().filter(s -> s.length() > minLaenge).count()
     *
     * @param woerter    Liste von Strings
     * @param minLaenge  Minimale Länge (exklusiv)
     * @return Anzahl der Strings, die länger als minLaenge sind
     */
    public static long anzahlLaengerAls(List<String> woerter, int minLaenge) {
        // TODO: Verwende stream().filter().count()
        return 0;
    }

    // ============================================================
    //  AUFGABE 4 – Namen sortieren und in Grossbuchstaben
    // ============================================================

    /**
     * Gibt eine neue, alphabetisch sortierte Liste zurück,
     * in der alle Namen in Grossbuchstaben umgewandelt sind.
     *
     * Beispiele:
     *   sortiertGross(["Charlie", "Alice", "Bob"])
     *     → ["ALICE", "BOB", "CHARLIE"]
     *
     *   sortiertGross([]) → []
     *
     * Tipp: stream().sorted().map(String::toUpperCase).toList()
     *
     * @param namen Liste von Namen
     * @return Sortierte Liste mit Grossbuchstaben-Namen
     */
    public static List<String> sortiertGross(List<String> namen) {
        // TODO: Verwende stream().sorted().map().toList()
        return List.of();
    }

    // ============================================================
    //  AUFGABE 5 – Durchschnitt berechnen
    // ============================================================

    /**
     * Berechnet den Durchschnitt aller Zahlen in der Liste.
     * Bei einer leeren Liste wird 0.0 zurückgegeben.
     *
     * Beispiele:
     *   durchschnitt([1.0, 2.0, 3.0])  → 2.0
     *   durchschnitt([10.0, 20.0])     → 15.0
     *   durchschnitt([])               → 0.0
     *
     * Tipp: stream().mapToDouble(Double::doubleValue).average().orElse(0.0)
     *
     * @param zahlen Liste von Dezimalzahlen
     * @return Durchschnittswert oder 0.0 bei leerer Liste
     */
    public static double durchschnitt(List<Double> zahlen) {
        // TODO: Verwende stream().mapToDouble().average()
        return 0.0;
    }

    // ============================================================
    //  AUFGABE 6 – Nach Länge gruppieren
    // ============================================================

    /**
     * Gruppiert die Strings nach ihrer Länge.
     * Gibt eine Map zurück: Länge → Liste der Strings mit dieser Länge.
     *
     * Beispiele:
     *   gruppiereNachLaenge(["Hi", "Du", "Java", "ist", "toll"])
     *     → { 2: ["Hi", "Du"], 3: ["ist"], 4: ["Java", "toll"] }
     *
     *   gruppiereNachLaenge([]) → {}
     *
     * Tipp: stream().collect(Collectors.groupingBy(String::length))
     *
     * @param woerter Liste von Strings
     * @return Map: Länge → Liste der Strings mit dieser Länge
     */
    public static Map<Integer, List<String>> gruppiereNachLaenge(List<String> woerter) {
        // TODO: Verwende Collectors.groupingBy(String::length)
        return Map.of();
    }
}

