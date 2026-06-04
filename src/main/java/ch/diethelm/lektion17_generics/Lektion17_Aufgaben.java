package ch.diethelm.lektion17_generics;

import java.util.*;

/**
 * ============================================================
 *  AUFGABEN – Lektion 17: Generics
 * ============================================================
 *
 *  Implementiere alle Methoden und Klassen korrekt.
 *  Verwende generische Typparameter statt Object.
 *  Alle Methoden sollen typsicher sein (kein roher Cast auf Object).
 */
public class Lektion17_Aufgaben {

    // ============================================================
    //  AUFGABE 1 – Maximum zweier Werte
    // ============================================================

    /**
     * Gibt den grösseren der beiden Werte zurück.
     * Funktioniert mit jedem Typ, der Comparable implementiert
     * (Integer, Double, String, ...).
     *
     * Beispiele:
     *   maximum(3, 7)            → 7
     *   maximum("Anna", "Bea")   → "Bea"  (lexikografisch)
     *   maximum(3.14, 2.71)      → 3.14
     *
     * Tipp: Deklariere <T extends Comparable<T>> vor dem Rückgabetyp.
     *       Verwende a.compareTo(b) um zu vergleichen.
     *
     * @param a Erster Wert
     * @param b Zweiter Wert
     * @return Der grössere der beiden Werte
     */
    public static <T extends Comparable<T>> T maximum(T a, T b) {
        //  Gib den grösseren Wert zurück
        return a.compareTo(b) > 0 ? a : b;
    }

    // ============================================================
    //  AUFGABE 2 – Liste umkehren
    // ============================================================

    /**
     * Gibt eine neue Liste zurück, die alle Elemente der Eingabeliste
     * in umgekehrter Reihenfolge enthält.
     * Die Originalliste wird NICHT verändert.
     *
     * Beispiele:
     *   umkehren([1, 2, 3])         → [3, 2, 1]
     *   umkehren(["A", "B", "C"])   → ["C", "B", "A"]
     *   umkehren([])                → []
     *
     * Tipp: Erstelle eine neue ArrayList und füge Elemente von hinten ein.
     *       Typparameter: <T>
     *
     * @param liste Die Eingabeliste
     * @return Eine neue Liste in umgekehrter Reihenfolge
     */
    public static <T> List<T> umkehren(List<T> liste) {
        //  Erstelle eine neue, umgekehrte Liste
         ArrayList<T> newList = new ArrayList<>(liste);
         Collections.reverse(newList);
         return newList;
    }

    // ============================================================
    //  AUFGABE 3 – Erstes Element oder Standardwert
    // ============================================================

    /**
     * Gibt das erste Element der Liste zurück.
     * Wenn die Liste leer ist, wird der Standardwert zurückgegeben.
     *
     * Beispiele:
     *   erstesOderDefault([5, 2, 8], 0)   → 5
     *   erstesOderDefault([], 0)           → 0
     *   erstesOderDefault([], "leer")      → "leer"
     *
     * @param liste     Die Eingabeliste
     * @param standard  Rückgabewert wenn die Liste leer ist
     * @return Das erste Element oder den Standardwert
     */
    public static <T> T erstesOderDefault(List<T> liste, T standard) {
        //  Gib das erste Element zurück, oder standard wenn leer
        ArrayList<T> newList = new ArrayList<>(liste);

        return newList.isEmpty() ? standard : newList.getFirst();
    }

    // ============================================================
    //  AUFGABE 4 – Summe beliebiger Zahlen
    // ============================================================

    /**
     * Berechnet die Summe aller Zahlen in der Liste.
     * Funktioniert mit Integer, Double, Long oder anderen Number-Unterklassen.
     *
     * Beispiele:
     *   summe([1, 2, 3, 4, 5])       → 15.0  (Integer-Liste)
     *   summe([1.5, 2.5, 3.0])       → 7.0   (Double-Liste)
     *   summe([])                    → 0.0
     *
     * Tipp: Verwende <T extends Number> und rufe .doubleValue() auf.
     *
     * @param zahlen Liste von Number-Unterklassen
     * @return Die Summe als double
     */
    public static <T extends Number> double summe(List<T> zahlen) {
        // Summiere alle Zahlen via .doubleValue()
        return zahlen.stream().mapToDouble(Number::doubleValue).sum();
    }

    // ============================================================
    //  AUFGABE 5 – Generische Stack-Klasse
    // ============================================================

    /**
     * Implementiere eine generische Stack-Klasse (Stapel / LIFO-Prinzip).
     *
     * Der Stack soll folgende Methoden haben:
     *   - push(T element) – Element oben auf den Stapel legen
     *   - pop()           – Oberstes Element entfernen und zurückgeben
     *                       (null zurückgeben wenn leer)
     *   - peek()          – Oberstes Element ANSEHEN ohne zu entfernen
     *                       (null zurückgeben wenn leer)
     *   - isEmpty()       – true wenn der Stack leer ist
     *   - size()          – Anzahl Elemente
     *
     * Verwendung:
     *   Stack<Integer> stack = new Stack<>();
     *   stack.push(1); stack.push(2); stack.push(3);
     *   stack.pop()  → 3  (letztes zuerst raus: LIFO)
     *   stack.peek() → 2  (nur ansehen)
     *   stack.size() → 2
     *
     * Tipp: Intern eine ArrayList<T> verwenden.
     *       Das letzte Element der ArrayList ist das oberste des Stacks.
     */
    public static class Stack<T> {

        //  Füge ein Feld private List<T> elemente hinzu
            private List<T> elemente = new ArrayList<>();

        public void push(T element) {
            //  Element am Ende der Liste hinzufügen
            elemente.add(element);
        }

        public T pop() {
            //  Letztes Element entfernen und zurückgeben (null wenn leer)
            return elemente.isEmpty() ? null : elemente.removeLast();
        }

        public T peek() {
            //  Letztes Element zurückgeben ohne es zu entfernen (null wenn leer)
            return elemente.isEmpty() ? null : elemente.getLast();
        }

        public boolean isEmpty() {
            //  true zurückgeben wenn keine Elemente vorhanden
            return elemente.isEmpty();
        }

        public int size() {
            //  Anzahl der Elemente zurückgeben
            return elemente.size();
        }
    }

    // ============================================================
    //  AUFGABE 6 – Map umkehren
    // ============================================================

    /**
     * Kehrt eine Map um: Schlüssel werden zu Werten und umgekehrt.
     * Gibt eine neue Map<V, K> zurück.
     *
     * Annahme: Alle Werte der ursprünglichen Map sind eindeutig.
     *
     * Beispiele:
     *   mapUmkehren({"a" → 1, "b" → 2})  →  {1 → "a", 2 → "b"}
     *   mapUmkehren({1 → "Eins"})         →  {"Eins" → 1}
     *
     * Tipp: Erstelle neue HashMap<V, K> und iteriere mit entrySet().
     *       Typparameter: <K, V>
     *
     * @param map Die umzukehrende Map
     * @return Neue Map mit vertauschten Schlüsseln und Werten
     */
    public static <K, V> Map<V, K> mapUmkehren(Map<K, V> map) {
        // TODO: Erstelle eine neue Map mit vertauschten Schlüsseln/Werten
            Map<V, K> umgekehrt = new HashMap<>();
            for (Map.Entry<K, V> entry : map.entrySet()) {
                umgekehrt.put(entry.getValue(), entry.getKey());
            }
            return umgekehrt;
    }
}

