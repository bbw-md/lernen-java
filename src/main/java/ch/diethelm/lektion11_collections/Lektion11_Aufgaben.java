package ch.diethelm.lektion11_collections;

import java.util.*;

/**
 * ============================================================
 *  AUFGABEN – Lektion 11: Collections
 * ============================================================
 *
 *  Implementiere alle Methoden mit ArrayList, HashSet oder HashMap.
 *  Wähle jeweils die geeignetste Collection-Klasse für die Aufgabe.
 */
public class Lektion11_Aufgaben {

    // ============================================================
    //  AUFGABE 1 – Duplikate entfernen
    // ============================================================

    /**
     * Entfernt alle Duplikate aus einer Liste und gibt eine neue Liste zurück.
     * Die Reihenfolge der Elemente wird dabei NICHT garantiert.
     *
     * Tipp: Verwende ein HashSet (speichert keine Duplikate automatisch)
     *       und wandle es anschliessend in eine ArrayList um.
     *
     * Beispiele:
     *   duplikateEntfernen([1,2,2,3,3,3]) → Liste mit [1,2,3] (Reihenfolge egal)
     *   duplikateEntfernen([5,5,5])       → Liste mit [5]
     *   duplikateEntfernen([])            → leere Liste
     *
     * @param liste Die Liste mit möglichen Duplikaten
     * @return Eine neue Liste ohne Duplikate
     */
    public static List<Integer> duplikateEntfernen(List<Integer> liste) {
        // TODO: Entferne Duplikate mit einem HashSet

        return new ArrayList<>();
    }

    // ============================================================
    //  AUFGABE 2 – Wörter zählen
    // ============================================================

    /**
     * Zählt, wie oft jedes Wort in einer Liste vorkommt.
     * Gibt eine Map zurück mit Wort → Anzahl.
     *
     * Gross-/Kleinschreibung wird IGNORIERT (alle in Kleinbuchstaben).
     *
     * Beispiele:
     *   woerterZaehlen(["Hallo", "Welt", "hallo"])
     *     → {"hallo": 2, "welt": 1}
     *
     *   woerterZaehlen(["Java", "java", "JAVA"])
     *     → {"java": 3}
     *
     * Tipp: Verwende HashMap<String, Integer>.
     *       Nutze map.getOrDefault(key, 0) um den aktuellen Zähler zu holen.
     *
     * @param woerter Liste von Wörtern
     * @return Map mit Wort (Kleinbuchstaben) → Häufigkeit
     */
    public static Map<String, Integer> woerterZaehlen(List<String> woerter) {
        // TODO: Zähle jedes Wort mit einer HashMap
        return new HashMap<>();
    }

    // ============================================================
    //  AUFGABE 3 – Durchschnitt einer Liste
    // ============================================================

    /**
     * Berechnet den Durchschnitt aller Zahlen in einer Liste.
     *
     * Sonderfall: Falls die Liste leer ist, gib 0.0 zurück.
     *
     * Beispiele:
     *   durchschnitt([1, 2, 3, 4, 5]) → 3.0
     *   durchschnitt([10, 20])        → 15.0
     *   durchschnitt([])              → 0.0
     *
     * @param zahlen Liste mit Zahlen
     * @return Der Durchschnitt oder 0.0 wenn die Liste leer ist
     */
    public static double durchschnitt(List<Integer> zahlen) {
        // TODO: Berechne den Durchschnitt
        return 0.0;
    }

    // ============================================================
    //  AUFGABE 4 – Gemeinsame Elemente (Schnittmenge)
    // ============================================================

    /**
     * Gibt alle Elemente zurück, die in BEIDEN Listen vorkommen (Schnittmenge).
     *
     * Beispiele:
     *   schnittmenge([1,2,3,4], [3,4,5,6]) → Set mit {3,4}
     *   schnittmenge([1,2], [3,4])         → leeres Set
     *   schnittmenge([1,2,2,3], [2,2,4])   → Set mit {2} (keine Duplikate im Set)
     *
     * Tipp: Erstelle je ein HashSet aus den Listen und verwende retainAll().
     *
     * @param liste1 Erste Liste
     * @param liste2 Zweite Liste
     * @return Ein Set mit allen gemeinsamen Elementen
     */
    public static Set<Integer> schnittmenge(List<Integer> liste1, List<Integer> liste2) {
        // TODO: Berechne die Schnittmenge mit HashSet und retainAll()
        return new HashSet<>();
    }

    // ============================================================
    //  AUFGABE 5 – Telefonbuch-Verwaltung
    // ============================================================

    /**
     * Erstellt ein Telefonbuch aus zwei parallelen Listen.
     *
     * namen[0] → nummern[0], namen[1] → nummern[1], usw.
     *
     * Beispiele:
     *   telefonbuchErstellen(["Alice","Bob"], ["079 111","079 222"])
     *     → {"Alice": "079 111", "Bob": "079 222"}
     *
     * Annahme: Beide Listen haben die gleiche Länge.
     *
     * @param namen   Liste der Namen
     * @param nummern Liste der Telefonnummern (gleiche Länge wie namen)
     * @return HashMap mit Name → Nummer
     */
    public static Map<String, String> telefonbuchErstellen(
            List<String> namen, List<String> nummern) {
        // TODO: Erstelle die HashMap aus den parallelen Listen
        return new HashMap<>();
    }

    // ============================================================
    //  AUFGABE 6 – Liste sortieren und filtern
    // ============================================================

    /**
     * Gibt eine neue sortierte Liste zurück, die nur die geraden Zahlen enthält.
     *
     * Beispiele:
     *   geradeSortiert([5, 2, 8, 1, 4, 6]) → [2, 4, 6, 8]
     *   geradeSortiert([1, 3, 5])           → []
     *   geradeSortiert([])                  → []
     *
     * Tipp:
     *   1. Erstelle eine neue ArrayList
     *   2. Füge nur gerade Zahlen hinzu (% 2 == 0)
     *   3. Sortiere mit Collections.sort()
     *
     * @param zahlen Die Eingabeliste
     * @return Sortierte Liste mit nur geraden Zahlen
     */
    public static List<Integer> geradeSortiert(List<Integer> zahlen) {
        // TODO: Filtere und sortiere die geraden Zahlen
        return new ArrayList<>();
    }
}

