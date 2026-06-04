package ch.diethelm.lektion17_generics;

import java.util.*;
import java.util.function.Predicate;

/**
 * ============================================================
 *  LEKTION 17 – Generics (Generische Typen)
 * ============================================================
 *
 *  In dieser Lektion lernst du:
 *  - Warum Generics? (Typsicherheit, kein Casting)
 *  - Generische Klassen: class Box<T>
 *  - Generische Methoden: <T> T methode(T param)
 *  - Mehrere Typparameter: class Pair<A, B>
 *  - Bounded Type Parameters: <T extends Comparable<T>>
 *  - Wildcards: <?>, <? extends T>, <? super T>
 *  - Zusammenhang mit Collections und Streams
 */
public class Lektion17_Generics {

    public static void main(String[] args) {
        starten();
    }

    public static void starten() {
        System.out.println("========================================");
        System.out.println("  LEKTION 17 – Generics");
        System.out.println("========================================\n");

        motivationDemo();
        generischeKlasseDemo();
        generischeMethodeDemo();
        mehrereTypparameterDemo();
        boundedTypesDemo();
        wildcardDemo();
    }

    // ============================================================
    //  1. MOTIVATION – Warum Generics?
    // ============================================================

    static void motivationDemo() {
        System.out.println("--- 1. Motivation – Warum Generics? ---");
        System.out.println();

        // OHNE Generics: Alles ist Object → unsicher, Casting nötig
        System.out.println("Ohne Generics (Object-basiert):");
        List ohneGenerics = new ArrayList();    // Raw Type – nicht empfohlen!
        ohneGenerics.add("Hallo");
        ohneGenerics.add(42);                   // Keine Fehlermeldung!
        // Beim Lesen: explizites Casting nötig, kann zur Laufzeit crashen
        String s = (String) ohneGenerics.get(0);  // OK
        // String fehler = (String) ohneGenerics.get(1); // ClassCastException zur Laufzeit!
        System.out.println("  Wert 0 (mit Cast): " + s);
        System.out.println("  Problem: Typ-Fehler erst zur Laufzeit sichtbar!\n");

        // MIT Generics: Typsicher, kein Casting
        System.out.println("Mit Generics (typsicher):");
        List<String> mitGenerics = new ArrayList<>();
        mitGenerics.add("Hallo");
        // mitGenerics.add(42);  // COMPILER-FEHLER! Sofort erkennbar.
        String wert = mitGenerics.get(0);       // Kein Cast nötig!
        System.out.println("  Wert 0 (ohne Cast): " + wert);
        System.out.println("  Vorteil: Fehler schon beim Kompilieren gefunden!\n");
    }

    // ============================================================
    //  2. GENERISCHE KLASSEN
    // ============================================================

    // Eine generische Klasse verwendet einen Typparameter <T>.
    // T ist ein Platzhalter für den konkreten Typ beim Erstellen.
    // Konvention: T = Type, E = Element, K = Key, V = Value, N = Number

    static class Box<T> {
        private T inhalt;

        public Box(T inhalt) {
            this.inhalt = inhalt;
        }

        public T getInhalt() { return inhalt; }
        public void setInhalt(T inhalt) { this.inhalt = inhalt; }
        public boolean istLeer() { return inhalt == null; }

        @Override
        public String toString() {
            return "Box[" + inhalt + "]";
        }
    }

    static void generischeKlasseDemo() {
        System.out.println("--- 2. Generische Klassen: Box<T> ---");

        // Gleiche Klasse, verschiedene Typen:
        Box<String>  stringBox  = new Box<>("Hallo Java");
        Box<Integer> intBox     = new Box<>(42);
        Box<Double>  doubleBox  = new Box<>(3.14);

        System.out.println("stringBox  : " + stringBox   + "  → " + stringBox.getInhalt().getClass().getSimpleName());
        System.out.println("intBox     : " + intBox      + "  → " + intBox.getInhalt().getClass().getSimpleName());
        System.out.println("doubleBox  : " + doubleBox   + "  → " + doubleBox.getInhalt().getClass().getSimpleName());

        // Typ-Sicherheit: Compiler erkennt falsche Zuweisung
        stringBox.setInhalt("Neuer Inhalt");
        // stringBox.setInhalt(99);  // FEHLER! Box<String> akzeptiert nur String
        System.out.println("Nach setInhalt: " + stringBox);

        Box<String> leereBox = new Box<>(null);
        System.out.println("Leere Box: istLeer() = " + leereBox.istLeer());
        System.out.println();
    }

    // ============================================================
    //  3. GENERISCHE METHODEN
    // ============================================================

    // Eine generische Methode deklariert ihren Typparameter VOR dem Rückgabetyp.

    // Tauscht zwei Elemente in einer Liste
    public static <T> void tauschen(List<T> liste, int i, int j) {
        T temp = liste.get(i);
        liste.set(i, liste.get(j));
        liste.set(j, temp);
    }

    // Sucht ein Element und gibt seinen Index zurück (-1 wenn nicht gefunden)
    public static <T> int suchen(List<T> liste, T ziel) {
        for (int i = 0; i < liste.size(); i++) {
            if (liste.get(i).equals(ziel)) return i;
        }
        return -1;
    }

    // Gibt das letzte Element zurück
    public static <T> T letztes(List<T> liste) {
        if (liste.isEmpty()) return null;
        return liste.get(liste.size() - 1);
    }

    // Filtert nach einer Bedingung
    public static <T> List<T> filtern(List<T> liste, Predicate<T> bedingung) {
        List<T> ergebnis = new ArrayList<>();
        for (T element : liste) {
            if (bedingung.test(element)) ergebnis.add(element);
        }
        return ergebnis;
    }

    static void generischeMethodeDemo() {
        System.out.println("--- 3. Generische Methoden ---");

        List<Integer> zahlen = new ArrayList<>(Arrays.asList(5, 2, 8, 1, 9));
        System.out.println("Original:          " + zahlen);

        tauschen(zahlen, 0, 4);
        System.out.println("tauschen(0, 4):    " + zahlen);

        System.out.println("suchen(8):         Index " + suchen(zahlen, 8));
        System.out.println("letztes():         " + letztes(zahlen));

        List<Integer> groesserAls4 = filtern(zahlen, n -> n > 4);
        System.out.println("filtern(> 4):      " + groesserAls4);

        // Dieselben Methoden mit Strings!
        List<String> namen = new ArrayList<>(Arrays.asList("Charlie", "Alice", "Bob"));
        System.out.println("\nString-Liste:      " + namen);
        tauschen(namen, 0, 2);
        System.out.println("tauschen(0, 2):    " + namen);
        System.out.println("suchen(\"Alice\"):   Index " + suchen(namen, "Alice"));
        System.out.println("letztes():         " + letztes(namen));
        System.out.println();
    }

    // ============================================================
    //  4. MEHRERE TYPPARAMETER
    // ============================================================

    static class Pair<A, B> {
        private final A erster;
        private final B zweiter;

        public Pair(A erster, B zweiter) {
            this.erster  = erster;
            this.zweiter = zweiter;
        }

        public A getErster()  { return erster; }
        public B getZweiter() { return zweiter; }

        // Paar tauschen: gibt Pair<B, A> zurück
        public Pair<B, A> getauscht() {
            return new Pair<>(zweiter, erster);
        }

        @Override
        public String toString() {
            return "(" + erster + ", " + zweiter + ")";
        }
    }

    // Hilfsmethode: Map aus Liste von Paaren erstellen
    public static <K, V> Map<K, V> paarListeZuMap(List<Pair<K, V>> paare) {
        Map<K, V> map = new LinkedHashMap<>();
        for (Pair<K, V> paar : paare) {
            map.put(paar.getErster(), paar.getZweiter());
        }
        return map;
    }

    static void mehrereTypparameterDemo() {
        System.out.println("--- 4. Mehrere Typparameter: Pair<A, B> ---");

        Pair<String, Integer> nameAlter = new Pair<>("Alice", 30);
        Pair<String, Double>  preisEuro = new Pair<>("Kaffee", 4.50);
        Pair<Integer, Boolean> ergebnis = new Pair<>(42, true);

        System.out.println("Name–Alter:    " + nameAlter);
        System.out.println("Preis:         " + preisEuro);
        System.out.println("Ergebnis:      " + ergebnis);

        Pair<Integer, String> getauscht = nameAlter.getauscht();
        System.out.println("Getauscht:     " + getauscht + "  (Typen sind auch getauscht!)");

        List<Pair<String, Integer>> liste = Arrays.asList(
                new Pair<>("Apfel", 3),
                new Pair<>("Banane", 5),
                new Pair<>("Kirsche", 12));
        Map<String, Integer> map = paarListeZuMap(liste);
        System.out.println("Paarliste→Map: " + map);
        System.out.println();
    }

    // ============================================================
    //  5. BOUNDED TYPE PARAMETERS (begrenzte Typparameter)
    // ============================================================

    // <T extends Comparable<T>>: T muss Comparable implementieren
    // → dann kann man compareTo() aufrufen!

    public static <T extends Comparable<T>> T maximum(T a, T b) {
        return a.compareTo(b) >= 0 ? a : b;
    }

    public static <T extends Comparable<T>> T minimum(T a, T b) {
        return a.compareTo(b) <= 0 ? a : b;
    }

    public static <T extends Comparable<T>> void sortieren(List<T> liste) {
        // Einfache BubbleSort-Implementierung mit Generics
        for (int i = 0; i < liste.size() - 1; i++) {
            for (int j = 0; j < liste.size() - 1 - i; j++) {
                if (liste.get(j).compareTo(liste.get(j + 1)) > 0) {
                    tauschen(liste, j, j + 1);
                }
            }
        }
    }

    // <T extends Number>: T muss Number (oder Unterklasse) sein
    // → dann kann man doubleValue(), intValue() etc. aufrufen
    public static <T extends Number> double summe(List<T> zahlen) {
        double gesamt = 0;
        for (T z : zahlen) gesamt += z.doubleValue();
        return gesamt;
    }

    static void boundedTypesDemo() {
        System.out.println("--- 5. Bounded Type Parameters ---");

        // maximum() funktioniert mit allem, das Comparable implementiert
        System.out.println("maximum(3, 7)         = " + maximum(3, 7));
        System.out.println("maximum(\"Anna\",\"Bea\") = " + maximum("Anna", "Bea"));
        System.out.println("maximum(3.14, 2.71)   = " + maximum(3.14, 2.71));

        List<Integer> zahlen = new ArrayList<>(Arrays.asList(5, 2, 8, 1, 9, 3));
        sortieren(zahlen);
        System.out.println("sortieren([5,2,8,1,9,3]) → " + zahlen);

        List<String> namen = new ArrayList<>(Arrays.asList("Charlie", "Alice", "Bob"));
        sortieren(namen);
        System.out.println("sortieren(namen)         → " + namen);

        // summe() mit Integer und Double (beide sind Number)
        List<Integer> ints    = Arrays.asList(1, 2, 3, 4, 5);
        List<Double>  doubles = Arrays.asList(1.1, 2.2, 3.3);
        System.out.println("summe([1,2,3,4,5])       = " + summe(ints));
        System.out.println("summe([1.1,2.2,3.3])     = " + summe(doubles));
        System.out.println();
    }

    // ============================================================
    //  6. WILDCARDS
    // ============================================================

    static void wildcardDemo() {
        System.out.println("--- 6. Wildcards ---");

        // <?> – unbekannter Typ: NUR LESEN, nicht schreiben
        List<Integer> ints    = Arrays.asList(1, 2, 3);
        List<Double>  doubles = Arrays.asList(1.1, 2.2, 3.3);
        List<String>  strings = Arrays.asList("a", "b", "c");

        System.out.println("<?> – beliebige Liste drucken:");
        drucken(ints);
        drucken(doubles);
        drucken(strings);

        // <? extends Number> – Producer: lesen von Number und Unterklassen
        System.out.println("\n<? extends Number> – Summe berechnen:");
        System.out.println("  summeWildcard(ints)    = " + summeWildcard(ints));
        System.out.println("  summeWildcard(doubles) = " + summeWildcard(doubles));

        // <? super Integer> – Consumer: Integer und Basisklassen empfangen
        List<Number>  numListe = new ArrayList<>();
        fuelleIntegerHinein(numListe);
        System.out.println("\n<? super Integer> – Liste befüllen: " + numListe);

        System.out.println();
        System.out.println("✅ Lektion 17 abgeschlossen!\n");
    }

    // <?> – unbekannter Typ
    static void drucken(List<?> liste) {
        System.out.print("  ");
        for (Object o : liste) System.out.print(o + " ");
        System.out.println();
    }

    // <? extends Number> – Obergrenze: akzeptiert Number, Integer, Double, ...
    static double summeWildcard(List<? extends Number> zahlen) {
        double gesamt = 0;
        for (Number n : zahlen) gesamt += n.doubleValue();
        return gesamt;
    }

    // <? super Integer> – Untergrenze: akzeptiert Integer, Number, Object
    static void fuelleIntegerHinein(List<? super Integer> liste) {
        liste.add(10);
        liste.add(20);
        liste.add(30);
    }
}

