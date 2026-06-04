package ch.diethelm.lektion14_streams;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * ============================================================
 *  LEKTION 14 – Lambda-Ausdrücke & Streams
 * ============================================================
 *
 *  In dieser Lektion lernst du:
 *  - Lambda-Ausdrücke: Syntax und Einsatz
 *  - Funktionale Interfaces: Predicate, Function, Consumer, Supplier
 *  - Method References (Methodenreferenzen) mit ::
 *  - Stream-Pipeline: filter, map, sorted, distinct, limit, skip
 *  - Terminale Operationen: collect, count, sum, average, min, max
 *  - Collectors: toList, toSet, joining, groupingBy
 *  - Optional als sicherer Rückgabewert
 */
public class Lektion14_Streams {

    public static void main(String[] args) {
        starten();
    }

    public static void starten() {
        System.out.println("========================================");
        System.out.println("  LEKTION 14 – Lambda & Streams");
        System.out.println("========================================\n");

        lambdaDemo();
        funktionaleInterfacesDemo();
        methodReferenceDemo();
        streamGrundlagenDemo();
        streamOperationenDemo();
        collectorsDemo();
        optionalDemo();
    }

    // ============================================================
    //  1. LAMBDA-AUSDRÜCKE
    // ============================================================

    static void lambdaDemo() {
        System.out.println("--- 1. Lambda-Ausdrücke ---");
        System.out.println("  Ein Lambda ist eine anonyme Funktion: (Parameter) -> Ausdruck\n");

        // Vor Java 8: Anonyme innere Klasse
        Comparator<String> altesVerfahren = new Comparator<String>() {
            @Override
            public int compare(String a, String b) {
                return a.compareTo(b);
            }
        };

        // Mit Lambda (Java 8+): kürzer und lesbarer
        Comparator<String> lambdaVerfahren = (a, b) -> a.compareTo(b);

        // Noch kürzer mit Method Reference:
        Comparator<String> methodRef = String::compareTo;

        List<String> namen = new ArrayList<>(Arrays.asList("Charlie", "Alice", "Bob"));
        namen.sort(lambdaVerfahren);
        System.out.println("Sortiert mit Lambda:        " + namen);

        // Lambda-Syntax-Varianten:
        System.out.println("\nLambda-Syntax-Übersicht:");

        // Kein Parameter
        Runnable ohneParam = () -> System.out.println("  () -> ...           Kein Parameter");
        ohneParam.run();

        // Ein Parameter (Klammern optional)
        Consumer<String> einParam = s -> System.out.println("  s -> ...            Ein Parameter: " + s);
        einParam.accept("Hallo");

        // Mehrere Parameter
        BinaryOperator<Integer> mehrParam = (x, y) -> x + y;
        System.out.println("  (x, y) -> x + y    Mehrere Parameter: 3 + 4 = " + mehrParam.apply(3, 4));

        // Mehrere Anweisungen (Block-Body)
        Function<Integer, String> block = n -> {
            String resultat = n % 2 == 0 ? "gerade" : "ungerade";
            return n + " ist " + resultat;
        };
        System.out.println("  Block-Body:         " + block.apply(7));
        System.out.println();
    }

    // ============================================================
    //  2. FUNKTIONALE INTERFACES
    // ============================================================

    static void funktionaleInterfacesDemo() {
        System.out.println("--- 2. Funktionale Interfaces (java.util.function) ---");
        System.out.println("  Ein funktionales Interface hat genau EINE abstrakte Methode.\n");

        // Predicate<T>: T → boolean (Bedingung prüfen)
        Predicate<Integer> istGerade = n -> n % 2 == 0;
        Predicate<Integer> istPositiv = n -> n > 0;
        System.out.println("Predicate<Integer>:");
        System.out.println("  istGerade.test(4)    = " + istGerade.test(4));
        System.out.println("  istGerade.test(7)    = " + istGerade.test(7));
        // Predicates kombinieren: and(), or(), negate()
        Predicate<Integer> geradeUndPositiv = istGerade.and(istPositiv);
        System.out.println("  geradeUndPositiv(6)  = " + geradeUndPositiv.test(6));
        System.out.println("  geradeUndPositiv(-2) = " + geradeUndPositiv.test(-2));

        // Function<T, R>: T → R (Umwandlung)
        Function<String, Integer> laenge = s -> s.length();
        Function<Integer, String> verdoppeln = n -> "Ergebnis: " + (n * 2);
        // andThen(): Funktionen verketten
        Function<String, String> laengeVerdoppeln = laenge.andThen(verdoppeln);
        System.out.println("\nFunction<String, Integer>:");
        System.out.println("  laenge.apply(\"Java\")  = " + laenge.apply("Java"));
        System.out.println("  Verkettet (\"Hello\")   = " + laengeVerdoppeln.apply("Hello"));

        // Consumer<T>: T → void (Aktion ausführen)
        Consumer<String> drucken = s -> System.out.println("  >> " + s);
        System.out.println("\nConsumer<String>:");
        drucken.accept("Hallo Consumer!");

        // Supplier<T>: () → T (Wert liefern)
        Supplier<Double> zufallsZahl = () -> Math.random() * 100;
        System.out.println("\nSupplier<Double>:");
        System.out.printf("  Zufallszahl: %.2f%n", zufallsZahl.get());

        // BiFunction<T, U, R>: (T, U) → R
        BiFunction<String, Integer, String> wiederholen = (s, n) -> s.repeat(n);
        System.out.println("\nBiFunction<String, Integer, String>:");
        System.out.println("  \"Java\".repeat(3) = " + wiederholen.apply("Java! ", 3));
        System.out.println();
    }

    // ============================================================
    //  3. METHOD REFERENCES (Methodenreferenzen)
    // ============================================================

    static void methodReferenceDemo() {
        System.out.println("--- 3. Method References (Methodenreferenzen mit ::) ---");
        System.out.println("  Kurzschreibweise, wenn das Lambda nur eine Methode aufruft.\n");

        List<String> woerter = Arrays.asList("Java", "ist", "toll", "und", "modern");

        // Statische Methode: Klasse::methode
        System.out.println("Statische Methode (Integer::parseInt):");
        List<String> zahlenStr = Arrays.asList("5", "3", "8", "1");
        List<Integer> zahlen = zahlenStr.stream()
                .map(Integer::parseInt)   // statt: s -> Integer.parseInt(s)
                .toList();
        System.out.println("  " + zahlen);

        // Instanzmethode eines Typs: Typ::methode
        System.out.println("\nInstanzmethode eines Typs (String::toUpperCase):");
        List<String> gross = woerter.stream()
                .map(String::toUpperCase)  // statt: s -> s.toUpperCase()
                .toList();
        System.out.println("  " + gross);

        // Instanzmethode eines Objekts: objekt::methode
        System.out.println("\nInstanzmethode eines Objekts (System.out::println):");
        woerter.forEach(System.out::println);  // statt: s -> System.out.println(s)

        // Konstruktor-Referenz: Klasse::new
        System.out.println("\nKonstruktor-Referenz (ArrayList::new):");
        Supplier<List<String>> listFactory = ArrayList::new;
        List<String> neueListe = listFactory.get();
        neueListe.add("Element");
        System.out.println("  Neue Liste: " + neueListe);
        System.out.println();
    }

    // ============================================================
    //  4. STREAM-GRUNDLAGEN
    // ============================================================

    static void streamGrundlagenDemo() {
        System.out.println("--- 4. Stream-Grundlagen ---");
        System.out.println("  Ein Stream ist eine Folge von Elementen für Verarbeitungs-Pipelines.\n");
        System.out.println("  Aufbau: Quelle → [Zwischenoperationen] → Terminale Operation\n");

        List<Integer> zahlen = Arrays.asList(5, 2, 8, 1, 9, 3, 7, 4, 6, 10);

        // filter() – nur Elemente, die Bedingung erfüllen
        List<Integer> gradeZahlen = zahlen.stream()
                .filter(n -> n % 2 == 0)
                .toList();
        System.out.println("filter(gerade):   " + gradeZahlen);

        // map() – jedes Element transformieren
        List<Integer> verdoppelt = zahlen.stream()
                .map(n -> n * 2)
                .toList();
        System.out.println("map(* 2):         " + verdoppelt);

        // sorted() – sortieren
        List<Integer> sortiert = zahlen.stream()
                .sorted()
                .toList();
        System.out.println("sorted():         " + sortiert);

        // sorted(Comparator) – umgekehrt sortieren
        List<Integer> absteigend = zahlen.stream()
                .sorted(Comparator.reverseOrder())
                .toList();
        System.out.println("sorted(reverse):  " + absteigend);

        // distinct() – Duplikate entfernen
        List<Integer> mitDuplikaten = Arrays.asList(1, 2, 2, 3, 3, 3, 4);
        List<Integer> eindeutig = mitDuplikaten.stream()
                .distinct()
                .toList();
        System.out.println("distinct():       " + eindeutig);

        // limit() und skip() – begrenzen / überspringen
        List<Integer> ersteDrei = zahlen.stream().limit(3).toList();
        List<Integer> ohneDrei  = zahlen.stream().skip(3).toList();
        System.out.println("limit(3):         " + ersteDrei);
        System.out.println("skip(3):          " + ohneDrei);

        // Kombination mehrerer Operationen
        List<Integer> resultat = zahlen.stream()
                .filter(n -> n > 3)
                .map(n -> n * n)
                .sorted()
                .limit(4)
                .toList();
        System.out.println("\nfilter(>3) → map(^2) → sorted → limit(4): " + resultat);
        System.out.println();
    }

    // ============================================================
    //  5. TERMINALE STREAM-OPERATIONEN
    // ============================================================

    static void streamOperationenDemo() {
        System.out.println("--- 5. Terminale Operationen ---");

        List<Integer> zahlen = Arrays.asList(5, 2, 8, 1, 9, 3, 7, 4, 6, 10);

        // count() – Anzahl Elemente
        long anzahl = zahlen.stream().filter(n -> n > 5).count();
        System.out.println("count(> 5):    " + anzahl);

        // sum / average über IntStream
        int summe = zahlen.stream().mapToInt(Integer::intValue).sum();
        OptionalDouble avg = zahlen.stream().mapToInt(Integer::intValue).average();
        System.out.println("sum():         " + summe);
        System.out.printf ("average():     %.1f%n", avg.orElse(0));

        // min() und max()
        Optional<Integer> min = zahlen.stream().min(Comparator.naturalOrder());
        Optional<Integer> max = zahlen.stream().max(Comparator.naturalOrder());
        System.out.println("min():         " + min.orElse(-1));
        System.out.println("max():         " + max.orElse(-1));

        // anyMatch, allMatch, noneMatch
        boolean allePosisitiv = zahlen.stream().allMatch(n -> n > 0);
        boolean einerGroesser8 = zahlen.stream().anyMatch(n -> n > 8);
        boolean keinerNegativ  = zahlen.stream().noneMatch(n -> n < 0);
        System.out.println("allMatch(>0):  " + allePosisitiv);
        System.out.println("anyMatch(>8):  " + einerGroesser8);
        System.out.println("noneMatch(<0): " + keinerNegativ);

        // findFirst()
        Optional<Integer> erstegerader = zahlen.stream().filter(n -> n % 2 == 0).findFirst();
        System.out.println("findFirst(gerade): " + erstegerader.orElse(-1));

        // reduce() – Elemente zu einem Wert zusammenfassen
        int produkt = zahlen.stream().reduce(1, (a, b) -> a * b);
        System.out.println("reduce(*):     " + produkt);

        // forEach() – Aktion für jedes Element
        System.out.print("forEach:       ");
        zahlen.stream().filter(n -> n <= 3).forEach(n -> System.out.print(n + " "));
        System.out.println("\n");
    }

    // ============================================================
    //  6. COLLECTORS
    // ============================================================

    static void collectorsDemo() {
        System.out.println("--- 6. Collectors ---");

        List<String> namen = Arrays.asList(
                "Alice", "Bob", "Charlie", "Anna", "Bruno", "Clara");

        // toList() und toSet()
        List<String> mitA = namen.stream()
                .filter(n -> n.startsWith("A") || n.startsWith("B"))
                .collect(Collectors.toList());
        System.out.println("toList (A/B):     " + mitA);

        // joining() – Strings verbinden
        String verbunden = namen.stream().collect(Collectors.joining(", "));
        System.out.println("joining:          " + verbunden);

        String verbundenMitRahmen = namen.stream()
                .collect(Collectors.joining(", ", "[", "]"));
        System.out.println("joining (Rahmen): " + verbundenMitRahmen);

        // groupingBy() – nach Kriterium gruppieren
        Map<Integer, List<String>> nachLaenge = namen.stream()
                .collect(Collectors.groupingBy(String::length));
        System.out.println("\ngroupingBy(Länge):");
        new TreeMap<>(nachLaenge).forEach((len, liste) ->
                System.out.println("  Länge " + len + ": " + liste));

        // counting() – Anzahl pro Gruppe
        Map<Integer, Long> anzahlNachLaenge = namen.stream()
                .collect(Collectors.groupingBy(String::length, Collectors.counting()));
        System.out.println("\nAnzahl pro Länge:");
        new TreeMap<>(anzahlNachLaenge).forEach((len, count) ->
                System.out.println("  Länge " + len + ": " + count + "x"));

        // Streams mit eigenen Objekten
        System.out.println("\nStreams mit Objekten (record Person):");
        record Person(String name, int alter) {}
        List<Person> personen = List.of(
                new Person("Alice", 30),
                new Person("Bob", 25),
                new Person("Charlie", 35),
                new Person("Anna", 28)
        );

        // Durchschnittsalter
        double avgAlter = personen.stream()
                .mapToInt(Person::alter)
                .average().orElse(0);
        System.out.printf("  Durchschnittsalter: %.1f%n", avgAlter);

        // Älteste Person
        personen.stream()
                .max(Comparator.comparingInt(Person::alter))
                .ifPresent(p -> System.out.println("  Älteste Person: " + p.name()));

        // Namen aller Personen über 28, sortiert
        List<String> aeltere = personen.stream()
                .filter(p -> p.alter() > 28)
                .sorted(Comparator.comparing(Person::name))
                .map(Person::name)
                .toList();
        System.out.println("  Personen > 28 (sortiert): " + aeltere);
        System.out.println();
    }

    // ============================================================
    //  7. OPTIONAL
    // ============================================================

    static void optionalDemo() {
        System.out.println("--- 7. Optional<T> – Null-sichere Rückgabewerte ---");
        System.out.println("  Optional vermeidet NullPointerExceptions.\n");

        // Optional erstellen
        Optional<String> mitWert  = Optional.of("Hallo");
        Optional<String> leer     = Optional.empty();
        Optional<String> nullable = Optional.ofNullable(null);  // sicher für null

        // isPresent() und isEmpty()
        System.out.println("mitWert.isPresent()  : " + mitWert.isPresent());
        System.out.println("leer.isEmpty()       : " + leer.isEmpty());

        // get() – Wert holen (nur wenn vorhanden!)
        System.out.println("mitWert.get()        : " + mitWert.get());

        // orElse() – Standardwert wenn leer
        System.out.println("leer.orElse(\"Standard\"): " + leer.orElse("Standard"));

        // orElseGet() – Standardwert als Supplier
        System.out.println("leer.orElseGet(...)  : " + leer.orElseGet(() -> "Berechnet"));

        // map() – Wert transformieren wenn vorhanden
        Optional<Integer> laenge = mitWert.map(String::length);
        System.out.println("mitWert.map(length)  : " + laenge.orElse(0));

        // ifPresent() – Aktion wenn vorhanden
        System.out.print("ifPresent:           ");
        mitWert.ifPresent(s -> System.out.println(s + " (vorhanden!)"));

        // ifPresentOrElse() – Java 9+
        System.out.print("leer ifPresentOrElse: ");
        leer.ifPresentOrElse(
                s -> System.out.println("Vorhanden: " + s),
                () -> System.out.println("War leer!"));

        System.out.println();
        System.out.println("✅ Lektion 14 abgeschlossen!\n");
    }
}

