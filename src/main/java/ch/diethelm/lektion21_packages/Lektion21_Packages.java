package ch.diethelm.lektion21_packages;

// ─────────────────────────────────────────────────────────────────
//  IMPORT-ANWEISUNGEN
//
//  1) Einzelklassen-Import → importiert genau EINE Klasse:
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import java.math.RoundingMode;

//  2) Wildcard-Import → importiert ALLE öffentlichen Klassen eines Packages:
import java.net.*;

//  3) Wildcard-Import von java.util:
import java.util.*;

//  4) Einzelimporte für Sub-Packages (werden NICHT von java.util.* erfasst!):
import java.util.regex.Matcher;
import java.util.regex.Pattern;

//  5) java.text – Textformatierung:
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.MessageFormat;
import java.text.NumberFormat;

//  6) Static Import → importiert statische Member direkt (kein Klassenname nötig):
import static java.lang.Math.PI;
import static java.lang.Math.sqrt;
import static java.util.Collections.unmodifiableList;
// ─────────────────────────────────────────────────────────────────

/**
 * ============================================================
 *  LEKTION 21 – Java Packages (Built-in Packages)
 * ============================================================
 *
 *  In dieser Lektion lernst du:
 *
 *  WAS SIND PACKAGES?
 *  → Ein Package ist ein Namensraum (Namespace), der zusammengehörige
 *    Java-Klassen und -Interfaces gruppiert.
 *  → Packages verhindern Namenskollisionen (z.B. zwei Klassen namens "List"
 *    in unterschiedlichen Packages: java.util.List und java.awt.List).
 *  → Namenskonvention: umgekehrter Domainname in Kleinbuchstaben
 *    z.B. com.google.guava, ch.diethelm.lektion21_packages
 *
 *  PACKAGE-DEKLARATION (erste Zeile einer Java-Datei):
 *    package ch.diethelm.lektion21_packages;
 *
 *  DIE WICHTIGSTEN BUILT-IN PACKAGES:
 *
 *  A) java.lang   – Basisklassen (AUTOMATISCH importiert, kein import nötig!)
 *     → Math, String, Integer, Double, Long, Boolean, Character
 *     → StringBuilder, StringBuffer, Object, Enum, System
 *     → Exception, Error, Thread, Runtime
 *
 *  B) java.util   – Utility-Klassen
 *     → Collections-Framework: ArrayList, HashMap, HashSet, LinkedList, TreeMap
 *     → Hilfsklassen: Collections, Arrays, Optional, Objects
 *     → Zufallszahlen: Random
 *     → Datum/Zeit (alt): Date, Calendar (→ Lektion 15 nutzt java.time!)
 *
 *  C) java.math   – Präzise Arithmetik
 *     → BigDecimal: exakte Dezimalrechnung ohne Floating-Point-Fehler
 *     → BigInteger: beliebig grosse ganze Zahlen
 *     → RoundingMode, MathContext: Rundungsregeln
 *
 *  D) java.net    – Netzwerkprogrammierung
 *     → InetAddress: IP-Adressen und Hostnamen auflösen
 *     → URI / URL: Web-Adressen verarbeiten
 *     → HttpURLConnection: einfache HTTP-Anfragen
 *
 *  E) java.util.regex – Reguläre Ausdrücke
 *     → Pattern: kompiliertes Regex-Muster
 *     → Matcher: wendet Muster auf Text an (find, group, replaceAll, split)
 *     ⚠ Sub-Package! NICHT durch java.util.* abgedeckt → eigener Import nötig!
 *
 *  F) java.text   – Textformatierung
 *     → DecimalFormat: Zahlenformatierung nach Muster ("0.00", "#,###", "0.0%")
 *     → NumberFormat: locale-bewusste Währungs- und Prozentformatierung
 *     → MessageFormat: Nachrichtenvorlagen mit {0}, {1}, {2} Platzhaltern
 *
 *  G) java.io     – Ein-/Ausgabe (→ siehe Lektion 16)
 *     → File, InputStream, OutputStream, Reader, Writer
 *
 *  H) java.time   – Datum und Zeit (→ siehe Lektion 15)
 *     → LocalDate, LocalTime, LocalDateTime, ZonedDateTime, Duration, Period
 *
 *  I) java.nio    – New I/O (→ siehe Lektion 16)
 *     → Path, Files, Channels, Buffers
 *
 *  J) java.sql    – Datenbankzugriff
 *     → Connection, Statement, ResultSet, PreparedStatement
 *
 *  HINWEIS: Diese Datei zeigt FERTIGE BEISPIELE.
 *           Deine Aufgaben findest du in Lektion21_Aufgaben.java.
 *           Die Tests sind in Lektion21Test.java.
 */
public class Lektion21_Packages {

    public static void main(String[] args) throws Exception {
        starten();
    }

    public static void starten() throws Exception {
        System.out.println("========================================");
        System.out.println("  LEKTION 21 – Java Packages");
        System.out.println("========================================\n");

        demoPackageKonzept();
        demoJavaLang();
        demoJavaUtil();
        demoJavaMath();
        demoJavaNet();
        demoJavaRegex();
        demoJavaText();
        demoImportAnweisungen();

        System.out.println("\n✅ Lektion 21 – alle Demos abgeschlossen!");
        System.out.println("→ Öffne Lektion21_Aufgaben.java für deine Übungen.");
        System.out.println("→ Führe Lektion21Test.java aus um deine Lösungen zu testen.");
    }

    // ============================================================
    //  PACKAGE-KONZEPT – Was ist ein Package?
    // ============================================================

    public static void demoPackageKonzept() {
        System.out.println("─────────────────────────────────────────");
        System.out.println("  PACKAGE-KONZEPT");
        System.out.println("─────────────────────────────────────────\n");

        System.out.println("Dieses Package: ch.diethelm.lektion21_packages");
        System.out.println("Aufgebaut aus:  ch / diethelm / lektion21_packages");
        System.out.println("Ordnerstruktur: src/main/java/ch/diethelm/lektion21_packages/\n");

        System.out.println("Wichtige Built-in Packages:");
        System.out.println("  java.lang        → automatisch importiert (String, Math, Integer, ...)");
        System.out.println("  java.util        → Collections, Arrays, Optional, Random, ...");
        System.out.println("  java.util.regex  → Pattern, Matcher  (Sub-Package! Eigener Import nötig)");
        System.out.println("  java.math        → BigDecimal, BigInteger");
        System.out.println("  java.net         → InetAddress, URI, URL");
        System.out.println("  java.text        → DecimalFormat, NumberFormat, MessageFormat");
        System.out.println("  java.io          → File, InputStream, OutputStream (→ Lektion 16)");
        System.out.println("  java.time        → LocalDate, LocalDateTime      (→ Lektion 15)");
        System.out.println("  java.nio         → Path, Files                   (→ Lektion 16)");
        System.out.println("  java.sql         → Connection, ResultSet\n");

        System.out.println("Namenskollision ohne Packages – Beispiel:");
        System.out.println("  java.util.List  ≠  java.awt.List");
        System.out.println("  Bei Konflikt: vollqualifizierten Namen verwenden:");
        System.out.println("  java.util.List<String> meineListe = new java.util.ArrayList<>();\n");
    }

    // ============================================================
    //  A) java.lang – Automatisch importiert
    //     Enthält: Math, Integer, Double, Long, Boolean, Character,
    //              String, StringBuilder, Object, System, Thread, ...
    // ============================================================

    public static void demoJavaLang() {
        System.out.println("─────────────────────────────────────────");
        System.out.println("  A) java.lang – Automatisch importiert");
        System.out.println("─────────────────────────────────────────\n");

        // ── java.lang.Math ──────────────────────────────────────
        System.out.println("--- java.lang.Math ---");

        // Konstanten
        System.out.printf("Math.PI    = %.10f%n", Math.PI);      // 3.1415926536
        System.out.printf("Math.E     = %.10f%n", Math.E);       // 2.7182818285

        // Grundoperationen
        System.out.println("Math.abs(-42)       = " + Math.abs(-42));         // 42
        System.out.println("Math.abs(-3.14)     = " + Math.abs(-3.14));       // 3.14
        System.out.printf ("Math.pow(2, 10)     = %.0f%n", Math.pow(2, 10));  // 1024
        System.out.printf ("Math.sqrt(144)      = %.1f%n", Math.sqrt(144));   // 12.0
        System.out.printf ("Math.cbrt(27)       = %.1f%n", Math.cbrt(27));    // 3.0 (Kubikwurzel)

        // Runden
        System.out.println("Math.floor(3.9)     = " + Math.floor(3.9));       // 3.0
        System.out.println("Math.ceil(3.1)      = " + Math.ceil(3.1));        // 4.0
        System.out.println("Math.round(3.5)     = " + Math.round(3.5));       // 4
        System.out.println("Math.round(3.4)     = " + Math.round(3.4));       // 3

        // Vergleich
        System.out.println("Math.max(17, 42)    = " + Math.max(17, 42));      // 42
        System.out.println("Math.min(17, 42)    = " + Math.min(17, 42));      // 17

        // Logarithmen und Trigonometrie
        System.out.printf ("Math.log(Math.E)    = %.1f%n", Math.log(Math.E)); // 1.0 (ln(e))
        System.out.printf ("Math.log10(1000)    = %.1f%n", Math.log10(1000)); // 3.0
        System.out.printf ("Math.sin(PI/2)      = %.1f%n", Math.sin(PI/2));   // 1.0
        System.out.printf ("Math.cos(0)         = %.1f%n", Math.cos(0));      // 1.0

        // Zufallszahl (0.0 bis < 1.0)
        System.out.printf ("Math.random()       = %.4f (zufällig)%n", Math.random());

        // Static Import – PI und sqrt direkt verwendbar (ohne Math.):
        double kreisFlaeche = PI * 5 * 5;
        System.out.printf ("Kreisfläche r=5:    = %.4f (mit static import PI)%n", kreisFlaeche);
        System.out.printf ("sqrt(16) direkt     = %.1f  (mit static import sqrt)%n", sqrt(16));

        System.out.println();

        // ── java.lang.Integer (und andere Wrapper-Klassen) ──────
        System.out.println("--- java.lang.Integer (Wrapper-Klassen) ---");

        // Umwandlung String ↔ int
        int zahl = Integer.parseInt("42");
        System.out.println("Integer.parseInt(\"42\")       = " + zahl);

        // Achtung: wirft NumberFormatException bei ungültigem String!
        try {
            Integer.parseInt("abc");
        } catch (NumberFormatException e) {
            System.out.println("parseInt(\"abc\")              → NumberFormatException: " + e.getMessage());
        }

        // Konstanten
        System.out.println("Integer.MAX_VALUE            = " + Integer.MAX_VALUE);   // 2.147.483.647
        System.out.println("Integer.MIN_VALUE            = " + Integer.MIN_VALUE);   // -2.147.483.648
        System.out.println("Long.MAX_VALUE               = " + Long.MAX_VALUE);      // 9.223.372.036.854.775.807
        System.out.println("Double.MAX_VALUE             = " + Double.MAX_VALUE);

        // Basis-Umwandlungen
        System.out.println("Integer.toBinaryString(42)   = " + Integer.toBinaryString(42));  // 101010
        System.out.println("Integer.toHexString(255)     = " + Integer.toHexString(255));    // ff
        System.out.println("Integer.toOctalString(8)     = " + Integer.toOctalString(8));    // 10

        // Vergleich
        System.out.println("Integer.compare(5, 10)       = " + Integer.compare(5, 10));      // -1 (5 < 10)
        System.out.println("Integer.compare(10, 10)      = " + Integer.compare(10, 10));     // 0
        System.out.println("Integer.sum(3, 4)            = " + Integer.sum(3, 4));           // 7
        System.out.println("Integer.max(3, 7)            = " + Integer.max(3, 7));           // 7

        // Bit-Operationen
        System.out.println("Integer.bitCount(255)        = " + Integer.bitCount(255));       // 8 (acht 1-Bits)
        System.out.println("Integer.highestOneBit(100)   = " + Integer.highestOneBit(100)); // 64

        // Double-Wrapper
        System.out.println("Double.parseDouble(\"3.14\")   = " + Double.parseDouble("3.14"));
        System.out.println("Double.isNaN(0.0/0.0)        = " + Double.isNaN(0.0 / 0.0));    // true
        System.out.println("Double.isInfinite(1.0/0.0)   = " + Double.isInfinite(1.0 / 0.0)); // true

        // Character-Wrapper
        System.out.println("Character.isLetter('A')      = " + Character.isLetter('A'));     // true
        System.out.println("Character.isDigit('7')       = " + Character.isDigit('7'));      // true
        System.out.println("Character.toUpperCase('a')   = " + Character.toUpperCase('a')); // A
        System.out.println("Character.toLowerCase('Z')   = " + Character.toLowerCase('Z')); // z
        System.out.println("Character.isWhitespace(' ')  = " + Character.isWhitespace(' ')); // true

        System.out.println();

        // ── java.lang.StringBuilder ─────────────────────────────
        System.out.println("--- java.lang.StringBuilder ---");
        System.out.println("(effiziente Alternative zu String-Konkatenation mit +)\n");

        StringBuilder sb = new StringBuilder();

        // append – verschiedene Typen anhängen
        sb.append("Java");
        sb.append(" ist ");
        sb.append(25);
        sb.append(" Jahre alt!");
        System.out.println("append: " + sb);  // Java ist 25 Jahre alt!

        // insert – an bestimmter Position einfügen
        sb.insert(0, "Achtung: ");
        System.out.println("insert(0, ...): " + sb);

        // delete – Zeichen löschen
        sb.delete(0, 9);  // "Achtung: " entfernen
        System.out.println("delete(0,9): " + sb);

        // replace – Teilstring ersetzen
        sb.replace(0, 4, "Kotlin");
        System.out.println("replace(0,4,'Kotlin'): " + sb);  // Kotlin ist 25 Jahre alt!

        // reverse – umkehren
        StringBuilder sbRev = new StringBuilder("Hello");
        System.out.println("reverse('Hello'): " + sbRev.reverse());  // olleH

        // length, charAt, indexOf, substring
        StringBuilder sbInfo = new StringBuilder("Programmieren macht Spass");
        System.out.println("length(): " + sbInfo.length());            // 24
        System.out.println("charAt(0): " + sbInfo.charAt(0));          // P
        System.out.println("indexOf('macht'): " + sbInfo.indexOf("macht")); // 15
        System.out.println("substring(0, 13): " + sbInfo.substring(0, 13)); // Programmieren

        // toString – zum normalen String konvertieren
        String ergebnis = sbInfo.toString();
        System.out.println("toString(): " + ergebnis + "\n");

        // Performance-Vergleich (Konzept):
        System.out.println("Warum StringBuilder statt + ?");
        System.out.println("  String s = \"\";");
        System.out.println("  for (int i = 0; i < 1000; i++) s += i;   // ❌ langsam: 1000 neue String-Objekte!");
        System.out.println("  StringBuilder sb = new StringBuilder();");
        System.out.println("  for (int i = 0; i < 1000; i++) sb.append(i); // ✅ schnell: ein Objekt");
        System.out.println();
    }

    // ============================================================
    //  B) java.util – Utility-Klassen
    //     Enthält: Collections, Arrays, Optional, Random, ...
    // ============================================================

    public static void demoJavaUtil() {
        System.out.println("─────────────────────────────────────────");
        System.out.println("  B) java.util – Utility-Klassen");
        System.out.println("─────────────────────────────────────────\n");

        // ── java.util.Collections ───────────────────────────────
        System.out.println("--- java.util.Collections (Hilfsklasse für Listen) ---");

        List<Integer> zahlen = new ArrayList<>(Arrays.asList(5, 3, 8, 1, 9, 2, 7, 4, 6));
        System.out.println("Original:   " + zahlen);

        // sort – aufsteigend sortieren (verändert Liste!)
        Collections.sort(zahlen);
        System.out.println("sort():     " + zahlen);  // [1, 2, 3, 4, 5, 6, 7, 8, 9]

        // reverse – umkehren
        Collections.reverse(zahlen);
        System.out.println("reverse():  " + zahlen);  // [9, 8, 7, 6, 5, 4, 3, 2, 1]

        // shuffle – zufällig mischen (Reihenfolge nicht vorhersagbar)
        Collections.shuffle(zahlen, new Random(42));  // Seed für Reproduzierbarkeit
        System.out.println("shuffle():  " + zahlen);

        // min, max
        Collections.sort(zahlen);
        System.out.println("min(): " + Collections.min(zahlen));  // 1
        System.out.println("max(): " + Collections.max(zahlen));  // 9

        // frequency – Häufigkeit eines Elements
        List<String> texte = Arrays.asList("Java", "Python", "Java", "Go", "Java");
        System.out.println("frequency('Java'): " + Collections.frequency(texte, "Java"));  // 3

        // nCopies – Liste mit n gleichen Elementen
        List<String> dreimal = Collections.nCopies(3, "Hallo");
        System.out.println("nCopies(3, 'Hallo'): " + dreimal);  // [Hallo, Hallo, Hallo]

        // unmodifiableList – unveränderliche Ansicht (static import!)
        List<Integer> sortiert = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        List<Integer> unveraenderlich = unmodifiableList(sortiert);
        System.out.println("unmodifiableList: " + unveraenderlich);
        try {
            unveraenderlich.add(6);
        } catch (UnsupportedOperationException e) {
            System.out.println("  → add() wirft UnsupportedOperationException ✓");
        }

        // disjoint – haben zwei Listen gemeinsame Elemente?
        List<Integer> a = Arrays.asList(1, 2, 3);
        List<Integer> b = Arrays.asList(4, 5, 6);
        List<Integer> c = Arrays.asList(3, 7, 8);
        System.out.println("disjoint([1,2,3], [4,5,6]): " + Collections.disjoint(a, b)); // true (keine Gemeinsamkeit)
        System.out.println("disjoint([1,2,3], [3,7,8]): " + Collections.disjoint(a, c)); // false (3 gemeinsam)

        // binarySearch – Binärsuche (Liste muss sortiert sein!)
        List<Integer> sList = new ArrayList<>(Arrays.asList(10, 20, 30, 40, 50));
        int idx = Collections.binarySearch(sList, 30);
        System.out.println("binarySearch([10,20,30,40,50], 30): Index " + idx);  // 2

        // singletonList – unveränderliche Liste mit genau einem Element
        List<String> einzel = Collections.singletonList("nur ich");
        System.out.println("singletonList: " + einzel + "\n");

        // ── java.util.Arrays ────────────────────────────────────
        System.out.println("--- java.util.Arrays (Hilfsklasse für Arrays) ---");

        int[] arr = {5, 3, 8, 1, 9, 2, 7, 4, 6};
        System.out.println("Original:     " + Arrays.toString(arr));

        // sort – Array sortieren
        int[] sortArr = arr.clone();
        Arrays.sort(sortArr);
        System.out.println("sort():       " + Arrays.toString(sortArr));  // [1, 2, 3, 4, 5, 6, 7, 8, 9]

        // binarySearch – Binärsuche im sortierten Array
        int pos = Arrays.binarySearch(sortArr, 7);
        System.out.println("binarySearch(sortArr, 7): Index " + pos);  // 6

        // fill – alle Elemente füllen
        int[] gefuellt = new int[5];
        Arrays.fill(gefuellt, 99);
        System.out.println("fill(arr, 99):  " + Arrays.toString(gefuellt));  // [99, 99, 99, 99, 99]

        // copyOf – Kopie mit neuer Länge
        int[] kopie = Arrays.copyOf(sortArr, 5);
        System.out.println("copyOf(n=5):    " + Arrays.toString(kopie));  // [1, 2, 3, 4, 5]
        int[] groesser = Arrays.copyOf(sortArr, 12);
        System.out.println("copyOf(n=12):   " + Arrays.toString(groesser));  // [..., 0, 0, 0] (aufgefüllt mit 0)

        // copyOfRange – Teilkopie
        int[] teil = Arrays.copyOfRange(sortArr, 2, 6);
        System.out.println("copyOfRange(2,6): " + Arrays.toString(teil));  // [3, 4, 5, 6]

        // equals – Inhaltsvergleich
        int[] x = {1, 2, 3};
        int[] y = {1, 2, 3};
        int[] z = {1, 2, 4};
        System.out.println("equals([1,2,3], [1,2,3]): " + Arrays.equals(x, y));  // true
        System.out.println("equals([1,2,3], [1,2,4]): " + Arrays.equals(x, z));  // false

        // asList – Array zu List konvertieren
        String[] namen = {"Anna", "Bob", "Clara"};
        List<String> namenListe = Arrays.asList(namen);
        System.out.println("asList: " + namenListe);

        // deepToString – für mehrdimensionale Arrays
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        System.out.println("deepToString (2D): " + Arrays.deepToString(matrix) + "\n");

        // ── java.util.Optional ──────────────────────────────────
        System.out.println("--- java.util.Optional (null-sicherer Container) ---");
        System.out.println("Problem: Methoden geben oft null zurück → NullPointerException!");
        System.out.println("Lösung: Optional macht den möglichen null-Fall explizit.\n");

        // Optional erstellen
        Optional<String> vorhanden = Optional.of("Java");
        Optional<String> leer      = Optional.empty();
        Optional<String> vielleicht = Optional.ofNullable(null);     // leer
        Optional<String> vielleicht2 = Optional.ofNullable("Hallo"); // vorhanden

        // isPresent / isEmpty
        System.out.println("vorhanden.isPresent()  = " + vorhanden.isPresent());  // true
        System.out.println("leer.isEmpty()         = " + leer.isEmpty());          // true

        // get – Wert holen (nur wenn vorhanden!)
        System.out.println("vorhanden.get()        = " + vorhanden.get());

        // orElse – Standardwert wenn leer
        System.out.println("leer.orElse('Default') = " + leer.orElse("Default"));  // Default
        System.out.println("vorhanden.orElse('D')  = " + vorhanden.orElse("D"));   // Java

        // orElseGet – Standardwert per Supplier-Funktion (lazy!)
        System.out.println("leer.orElseGet(...)    = " + leer.orElseGet(() -> "Berechnet"));

        // orElseThrow – Exception werfen wenn leer
        try {
            leer.orElseThrow(() -> new RuntimeException("Kein Wert!"));
        } catch (RuntimeException e) {
            System.out.println("leer.orElseThrow()     → " + e.getMessage());
        }

        // map – Wert transformieren (wenn vorhanden)
        Optional<Integer> laenge = vorhanden.map(String::length);
        System.out.println("vorhanden.map(length)  = " + laenge);  // Optional[4]

        Optional<Integer> leerMap = leer.map(String::length);
        System.out.println("leer.map(length)       = " + leerMap);  // Optional.empty

        // filter – Wert prüfen
        Optional<String> gefiltert = vorhanden.filter(s -> s.startsWith("J"));
        System.out.println("vorhanden.filter('J'): = " + gefiltert);  // Optional[Java]
        Optional<String> weggefiltert = vorhanden.filter(s -> s.startsWith("Z"));
        System.out.println("vorhanden.filter('Z'): = " + weggefiltert);  // Optional.empty

        // ifPresent – Aktion ausführen wenn vorhanden
        vorhanden.ifPresent(s -> System.out.println("ifPresent:             = " + s.toUpperCase()));

        // Typischer Anwendungsfall
        System.out.println("\nTypischer Anwendungsfall:");
        String[] daten = {"Anna", null, "Clara", null, "Eva"};
        for (String d : daten) {
            String result = Optional.ofNullable(d)
                    .map(String::toUpperCase)
                    .orElse("(kein Name)");
            System.out.println("  " + result);
        }
        System.out.println();

        // ── java.util.Random ────────────────────────────────────
        System.out.println("--- java.util.Random ---");

        Random rng = new Random(123); // Seed → reproduzierbar
        System.out.println("nextInt():         " + rng.nextInt());          // beliebige int
        System.out.println("nextInt(100):      " + rng.nextInt(100));       // 0..99
        System.out.println("nextInt(1, 7):     " + rng.nextInt(1, 7));      // 1..6 (Würfel)
        System.out.printf ("nextDouble():      %.4f%n", rng.nextDouble());  // 0.0..< 1.0
        System.out.println("nextBoolean():     " + rng.nextBoolean());
        System.out.println("nextLong():        " + rng.nextLong());

        // Stream von Zufallszahlen
        System.out.print("ints(5, 1, 7):     ");
        rng.ints(5, 1, 7).forEach(i -> System.out.print(i + " "));
        System.out.println("\n");
    }

    // ============================================================
    //  C) java.math – Präzise Arithmetik
    //     BigDecimal: exakte Dezimalrechnung (für Finanzen!)
    //     BigInteger: beliebig grosse ganze Zahlen
    // ============================================================

    public static void demoJavaMath() {
        System.out.println("─────────────────────────────────────────");
        System.out.println("  C) java.math – Präzise Arithmetik");
        System.out.println("─────────────────────────────────────────\n");

        // ── java.math.BigDecimal ────────────────────────────────
        System.out.println("--- java.math.BigDecimal ---");
        System.out.println("Problem mit double:");
        System.out.println("  0.1 + 0.2 = " + (0.1 + 0.2));  // 0.30000000000000004 !!
        System.out.println("Lösung mit BigDecimal:");

        BigDecimal zehntel = new BigDecimal("0.1");
        BigDecimal zwanzigtel = new BigDecimal("0.2");
        System.out.println("  new BigDecimal(\"0.1\") + new BigDecimal(\"0.2\")");
        System.out.println("  = " + zehntel.add(zwanzigtel));  // 0.3 ✓

        System.out.println();

        // Grundoperationen
        BigDecimal a = new BigDecimal("10.50");
        BigDecimal b = new BigDecimal("3.25");

        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("a.add(b)         = " + a.add(b));         // 13.75
        System.out.println("a.subtract(b)    = " + a.subtract(b));    // 7.25
        System.out.println("a.multiply(b)    = " + a.multiply(b));    // 34.1250
        System.out.println("a.negate()       = " + a.negate());       // -10.50
        System.out.println("a.abs()          = " + a.negate().abs()); // 10.50

        // Division mit Rundung (IMMER RoundingMode angeben bei Divisionen!)
        BigDecimal zehn = new BigDecimal("10");
        BigDecimal drei = new BigDecimal("3");
        // Ohne RoundingMode würde 10 / 3 eine ArithmeticException werfen!
        BigDecimal division = zehn.divide(drei, 4, RoundingMode.HALF_UP);
        System.out.println("10 / 3 (4 Stellen): " + division);  // 3.3333

        // Verschiedene RoundingMode:
        BigDecimal wert = new BigDecimal("2.345");
        System.out.println("\nRundungsarten für 2.345 auf 2 Stellen:");
        System.out.println("  HALF_UP:   " + wert.setScale(2, RoundingMode.HALF_UP));   // 2.35
        System.out.println("  HALF_DOWN: " + wert.setScale(2, RoundingMode.HALF_DOWN)); // 2.34
        System.out.println("  CEILING:   " + wert.setScale(2, RoundingMode.CEILING));   // 2.35
        System.out.println("  FLOOR:     " + wert.setScale(2, RoundingMode.FLOOR));     // 2.34
        System.out.println("  UP:        " + wert.setScale(2, RoundingMode.UP));        // 2.35
        System.out.println("  DOWN:      " + wert.setScale(2, RoundingMode.DOWN));      // 2.34

        // Vergleich (equals ist scale-sensitiv! → besser compareTo!)
        BigDecimal eins     = new BigDecimal("1.0");
        BigDecimal einsNull = new BigDecimal("1.00");
        System.out.println("\neins.equals(einsNull):      " + eins.equals(einsNull));       // false! (1.0 ≠ 1.00)
        System.out.println("eins.compareTo(einsNull):   " + eins.compareTo(einsNull));     // 0 ✓

        // stripTrailingZeros – unnötige Nullen entfernen
        System.out.println("einsNull.stripTrailingZeros().toPlainString(): "
                + einsNull.stripTrailingZeros().toPlainString());  // 1

        // Wichtige Methoden
        BigDecimal preis = new BigDecimal("19.95");
        System.out.println("\npreis = " + preis);
        System.out.println("scale():          " + preis.scale());                    // 2
        System.out.println("precision():      " + preis.precision());                // 4
        System.out.println("intValue():       " + preis.intValue());                 // 19
        System.out.println("doubleValue():    " + preis.doubleValue());              // 19.95
        System.out.println("toPlainString():  " + preis.toPlainString());            // 19.95
        System.out.println("signum():         " + preis.signum());                   // 1 (positiv)
        System.out.println("max(19.95, 24.99): " + preis.max(new BigDecimal("24.99"))); // 24.99
        System.out.println("min(19.95, 24.99): " + preis.min(new BigDecimal("24.99"))); // 19.95

        // Praxisbeispiel: Kassensystem
        System.out.println("\n--- Praxisbeispiel: Kassensystem ---");
        BigDecimal preis1 = new BigDecimal("12.99");
        BigDecimal preis2 = new BigDecimal("4.50");
        BigDecimal preis3 = new BigDecimal("7.45");
        BigDecimal mwstSatz = new BigDecimal("0.077"); // 7.7% MWST

        BigDecimal subtotal = preis1.add(preis2).add(preis3);
        BigDecimal mwst = subtotal.multiply(mwstSatz).setScale(2, RoundingMode.HALF_UP);
        BigDecimal total = subtotal.add(mwst);

        System.out.println("  Artikel 1:  CHF " + preis1);
        System.out.println("  Artikel 2:  CHF " + preis2);
        System.out.println("  Artikel 3:  CHF " + preis3);
        System.out.println("  Subtotal:   CHF " + subtotal);
        System.out.println("  MWST 7.7%:  CHF " + mwst);
        System.out.println("  TOTAL:      CHF " + total);
        System.out.println();

        // ── java.math.BigInteger ────────────────────────────────
        System.out.println("--- java.math.BigInteger ---");
        System.out.println("Problem mit long: Überlauf bei sehr grossen Zahlen!");
        System.out.println("  Long.MAX_VALUE = " + Long.MAX_VALUE);
        System.out.println("  Long.MAX_VALUE + 1 = " + (Long.MAX_VALUE + 1) + " ← Überlauf!");
        System.out.println("Lösung: BigInteger – beliebig grosse Zahlen\n");

        BigInteger bi1 = new BigInteger("12345678901234567890");
        BigInteger bi2 = new BigInteger("98765432109876543210");

        System.out.println("bi1 = " + bi1);
        System.out.println("bi2 = " + bi2);
        System.out.println("bi1.add(bi2)      = " + bi1.add(bi2));
        System.out.println("bi2.subtract(bi1) = " + bi2.subtract(bi1));
        System.out.println("bi1.multiply(bi2) = " + bi1.multiply(bi2));

        // GGT (Grösster gemeinsamer Teiler)
        BigInteger g1 = new BigInteger("120");
        BigInteger g2 = new BigInteger("45");
        System.out.println("\ngcd(120, 45) = " + g1.gcd(g2));  // 15

        // Potenz
        BigInteger basis = BigInteger.valueOf(2);
        System.out.println("2^100 = " + basis.pow(100));

        // Primzahltest
        BigInteger primzahl    = new BigInteger("982451653");
        BigInteger keinePrimzahl = new BigInteger("982451654");
        System.out.println("982451653 ist Primzahl: " + primzahl.isProbablePrime(10));     // true
        System.out.println("982451654 ist Primzahl: " + keinePrimzahl.isProbablePrime(10)); // false

        // Konstanten
        System.out.println("BigInteger.ZERO: " + BigInteger.ZERO);
        System.out.println("BigInteger.ONE:  " + BigInteger.ONE);
        System.out.println("BigInteger.TEN:  " + BigInteger.TEN);

        // Praxisbeispiel: Fakultät von 50 (zu gross für long!)
        System.out.println("\n--- Praxisbeispiel: Fakultät ---");
        BigInteger fakultaet = BigInteger.ONE;
        for (int i = 2; i <= 30; i++) {
            fakultaet = fakultaet.multiply(BigInteger.valueOf(i));
        }
        System.out.println("30! = " + fakultaet);
        System.out.println("(hat " + fakultaet.toString().length() + " Stellen)\n");

        // MathContext – Präzision und Rundung zusammen
        System.out.println("--- java.math.MathContext ---");
        BigDecimal pi = new BigDecimal("3.14159265358979323846");
        BigDecimal piGekuerzt = pi.round(new MathContext(5));
        System.out.println("PI auf 5 signifikante Stellen: " + piGekuerzt + "\n");
    }

    // ============================================================
    //  D) java.net – Netzwerkprogrammierung
    //     InetAddress: IP-Adressen / Hostnamen
    //     URI: URIs verarbeiten und parsen
    // ============================================================

    public static void demoJavaNet() throws Exception {
        System.out.println("─────────────────────────────────────────");
        System.out.println("  D) java.net – Netzwerk");
        System.out.println("─────────────────────────────────────────\n");

        // ── java.net.InetAddress ────────────────────────────────
        System.out.println("--- java.net.InetAddress ---");

        // Localhost / eigener Rechner
        InetAddress localhost = InetAddress.getLocalHost();
        System.out.println("Lokaler Hostname:      " + localhost.getHostName());
        System.out.println("Lokale IP-Adresse:     " + localhost.getHostAddress());

        // Loopback-Adresse (immer verfügbar, kein Netzwerk nötig)
        InetAddress loopback = InetAddress.getByName("127.0.0.1");
        System.out.println("Loopback-Hostname:     " + loopback.getHostName());
        System.out.println("Loopback-IP:           " + loopback.getHostAddress());
        System.out.println("isLoopbackAddress():   " + loopback.isLoopbackAddress());  // true

        // IP-Adresse direkt angeben (kein DNS-Lookup nötig)
        InetAddress ip = InetAddress.getByName("8.8.8.8");
        System.out.println("\nIP 8.8.8.8:");
        System.out.println("  getHostAddress():    " + ip.getHostAddress());   // 8.8.8.8
        System.out.println("  isLoopbackAddress(): " + ip.isLoopbackAddress()); // false

        // Alle IPs eines Hosts (bei DNS round-robin mehrere möglich)
        System.out.println("\nInetAddress.getAllByName(\"www.example.com\"):");
        try {
            InetAddress[] alle = InetAddress.getAllByName("www.example.com");
            for (InetAddress adresse : alle) {
                System.out.println("  " + adresse.getHostAddress());
            }
        } catch (UnknownHostException e) {
            System.out.println("  → Kein Netzwerk verfügbar: " + e.getMessage());
        }
        System.out.println();

        // ── java.net.URI ────────────────────────────────────────
        System.out.println("--- java.net.URI ---");
        System.out.println("URI = Uniform Resource Identifier");
        System.out.println("Format: schema://benutzer@host:port/pfad?anfrage#fragment\n");

        URI uri = new URI("https://www.example.com:8080/api/daten?suche=java&seite=1#ergebnisse");

        System.out.println("URI:            " + uri);
        System.out.println("getScheme():    " + uri.getScheme());    // https
        System.out.println("getHost():      " + uri.getHost());      // www.example.com
        System.out.println("getPort():      " + uri.getPort());      // 8080
        System.out.println("getPath():      " + uri.getPath());      // /api/daten
        System.out.println("getQuery():     " + uri.getQuery());     // suche=java&seite=1
        System.out.println("getFragment():  " + uri.getFragment());  // ergebnisse

        // URI mit Benutzer
        URI mitBenutzer = new URI("ftp://admin:passwort@ftp.example.com/dateien");
        System.out.println("\nFTP-URI:         " + mitBenutzer);
        System.out.println("getUserInfo():   " + mitBenutzer.getUserInfo());  // admin:passwort
        System.out.println("getScheme():     " + mitBenutzer.getScheme());    // ftp
        System.out.println("getHost():       " + mitBenutzer.getHost());      // ftp.example.com

        // URI-Vergleich
        URI uri1 = new URI("https://www.example.com/pfad");
        URI uri2 = new URI("https://www.example.com/pfad");
        System.out.println("\nuri1.equals(uri2): " + uri1.equals(uri2));  // true

        // Relative URI auflösen
        URI basis = new URI("https://www.example.com/api/");
        URI relativ = new URI("benutzer/profil");
        URI absolut = basis.resolve(relativ);
        System.out.println("resolve(relativ): " + absolut);  // https://www.example.com/api/benutzer/profil

        // URI normalisieren
        URI unnormal = new URI("https://www.example.com/api/../daten/./info");
        System.out.println("normalize(): " + unnormal.normalize() + "\n");
    }

    // ============================================================
    //  E) java.util.regex – Reguläre Ausdrücke
    //     Pattern: kompiliertes Regex-Muster (thread-safe, wiederverwendbar)
    //     Matcher: wendet Pattern auf einen Text an
    //
    //  ⚠ java.util.regex ist ein SUB-PACKAGE von java.util.
    //    import java.util.* importiert es NICHT!
    //    Eigene Imports nötig:
    //      import java.util.regex.Pattern;
    //      import java.util.regex.Matcher;
    // ============================================================

    public static void demoJavaRegex() {
        System.out.println("─────────────────────────────────────────");
        System.out.println("  E) java.util.regex – Reguläre Ausdrücke");
        System.out.println("─────────────────────────────────────────\n");

        System.out.println("Reguläre Ausdrücke (Regex) beschreiben Suchmuster für Texte.\n");

        System.out.println("Wichtige Regex-Symbole:");
        System.out.println("  \\d     – Ziffer (0–9)");
        System.out.println("  \\w     – Wortzeichen (a–z, A–Z, 0–9, _)");
        System.out.println("  \\s     – Whitespace (Leerzeichen, Tab, Zeilenumbruch)");
        System.out.println("  .      – beliebiges Zeichen (ausser Zeilenumbruch)");
        System.out.println("  +      – ein oder mehrere Male");
        System.out.println("  *      – null oder mehrere Male");
        System.out.println("  ?      – null oder ein Mal (optional)");
        System.out.println("  {n,m}  – n bis m Male");
        System.out.println("  ^      – Anfang des Textes  / $ – Ende des Textes");
        System.out.println("  [abc]  – Zeichenklasse: a, b oder c");
        System.out.println("  (xy)   – Capturing Group (mit group(1) abrufbar)\n");

        // ── Pattern.matches() / String.matches() ─────────────────
        System.out.println("--- Pattern.matches() / String.matches() ---");
        System.out.println("→ Prüft ob der GESAMTE Text dem Muster entspricht\n");

        System.out.println("Pattern.matches(\"\\\\d+\", \"12345\")          = "
                + Pattern.matches("\\d+", "12345"));        // true
        System.out.println("Pattern.matches(\"\\\\d+\", \"abc123\")         = "
                + Pattern.matches("\\d+", "abc123"));       // false (Buchstaben stören)
        System.out.println("\"12345\".matches(\"\\\\d+\")                   = "
                + "12345".matches("\\d+"));                 // true  (Kurzform)

        System.out.println("\nHäufige Muster:");
        String[][] beispiele = {
            {"test@example.com",  "[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}", "E-Mail"},
            {"079 123 45 67",     "\\d{3} \\d{3} \\d{2} \\d{2}",                     "Telefon CH"},
            {"2024-06-04",        "\\d{4}-\\d{2}-\\d{2}",                             "Datum ISO"},
            {"CHF 29.90",         "CHF \\d+\\.\\d{2}",                                "Preis CHF"},
            {"abc123xyz",         ".*\\d+.*",                                          "enthält Ziffern"},
        };
        for (String[] b : beispiele) {
            System.out.printf("  %-22s → %-20s: %s%n",
                "\"" + b[0] + "\"", b[2],
                Pattern.matches(b[1], b[0]) ? "✓ passt" : "✗ passt nicht");
        }

        // ── Pattern.compile + Matcher.find() ─────────────────────
        System.out.println("\n--- Pattern.compile() + Matcher.find() ---");
        System.out.println("→ find() sucht IRGENDWO im Text (kein vollständiger Match nötig)\n");

        String text = "Artikel 1 kostet CHF 12.50 und Artikel 2 kostet CHF 249.00";
        Pattern preisPattern = Pattern.compile("CHF (\\d+\\.\\d{2})");
        Matcher m = preisPattern.matcher(text);

        System.out.println("Text:    \"" + text + "\"");
        System.out.println("Muster:  \"CHF (\\\\d+\\\\.\\\\d{2})\"");
        System.out.print("Treffer: ");
        while (m.find()) {
            System.out.printf("[match=\"%s\" gruppe1=\"%s\"] ", m.group(0), m.group(1));
        }
        System.out.println();

        // ── matches() vs find() ───────────────────────────────────
        System.out.println("\n--- matches() vs find() ---");
        Pattern p = Pattern.compile("\\d+");
        System.out.println("p.matcher(\"123\").matches()     = " + p.matcher("123").matches());    // true
        System.out.println("p.matcher(\"abc123\").matches()  = " + p.matcher("abc123").matches()); // false (abc stört)
        System.out.println("p.matcher(\"abc123\").find()     = " + p.matcher("abc123").find());    // true  (findet 123)

        // ── Capturing Groups ──────────────────────────────────────
        System.out.println("\n--- Capturing Groups ---");
        String datum = "Heute ist der 04.06.2024";
        Pattern datumPattern = Pattern.compile("(\\d{2})\\.(\\d{2})\\.(\\d{4})");
        Matcher dm = datumPattern.matcher(datum);
        if (dm.find()) {
            System.out.println("Text:       \"" + datum + "\"");
            System.out.println("group(0) = " + dm.group(0) + "  (gesamter Match)");
            System.out.println("group(1) = " + dm.group(1) + "  (Tag)");
            System.out.println("group(2) = " + dm.group(2) + "  (Monat)");
            System.out.println("group(3) = " + dm.group(3) + "  (Jahr)");
        }

        // ── replaceAll / replaceFirst ─────────────────────────────
        System.out.println("\n--- replaceAll / replaceFirst ---");
        String satz = "Java 8, Java 11 und Java 21 sind LTS-Versionen";
        System.out.println("Original:     " + satz);
        System.out.println("replaceAll:   " + satz.replaceAll("Java \\d+", "Java X"));
        System.out.println("replaceFirst: " + satz.replaceFirst("Java \\d+", "Java X"));

        // ── split() ──────────────────────────────────────────────
        System.out.println("\n--- split() ---");
        String csv = "Java,Python,Go,Rust,C++";
        System.out.print("\"" + csv + "\".split(\",\"):    ");
        for (String s : csv.split(",")) System.out.print("[" + s + "]");
        System.out.println();

        String leerzeichen = "eins   zwei  drei";
        System.out.print("\"" + leerzeichen + "\".split(\"\\\\s+\"): ");
        for (String s : leerzeichen.split("\\s+")) System.out.print("[" + s + "]");
        System.out.println("\n");
    }

    // ============================================================
    //  F) java.text – Textformatierung
    //     DecimalFormat:  Zahlen nach einem Muster formatieren
    //     NumberFormat:   locale-bewusste Zahlen-/Währungsformatierung
    //     MessageFormat:  Nachrichtenvorlagen mit Platzhaltern {0}, {1}, ...
    // ============================================================

    public static void demoJavaText() {
        System.out.println("─────────────────────────────────────────");
        System.out.println("  F) java.text – Textformatierung");
        System.out.println("─────────────────────────────────────────\n");

        // ── DecimalFormat ─────────────────────────────────────────
        System.out.println("--- java.text.DecimalFormat ---");
        System.out.println("Formatiert Zahlen nach einem selbst definierten Muster.\n");

        System.out.println("Muster-Zeichen:");
        System.out.println("  0  – Pflicht-Stelle (als '0' angezeigt, falls kein Wert)");
        System.out.println("  #  – Optionale Stelle (weggelassen, falls kein Wert / null)");
        System.out.println("  .  – Dezimaltrennzeichen");
        System.out.println("  ,  – Gruppentrennzeichen (Tausender)");
        System.out.println("  %  – multipliziert mit 100 und hängt %-Zeichen an\n");

        DecimalFormatSymbols us = DecimalFormatSymbols.getInstance(Locale.US);
        double zahl = 1234567.891;
        System.out.println("Zahl: " + zahl);
        String[][] muster = {
            {"#,###.00",  "Tausender + 2 Dezimalstellen"},
            {"0.00",      "mind. 1 Stelle + 2 Dezimalstellen"},
            {"#.##",      "optionale Stellen (keine führende 0)"},
            {"000.000",   "führende Nullen erzwingen"},
            {"#,###",     "Ganzzahl mit Tausendertrennzeichen"},
            {"0.00E0",    "wissenschaftliche Notation"},
        };
        for (String[] mt : muster) {
            DecimalFormat df = new DecimalFormat(mt[0], us);
            System.out.printf("  %-10s → %-18s (%s)%n", mt[0], df.format(zahl), mt[1]);
        }

        // Rundungsmodi
        System.out.println("\nRundungsmodi mit DecimalFormat:");
        double rund = 2.345;
        System.out.println("Wert: " + rund + " (auf 2 Stellen):");
        for (RoundingMode rm : new RoundingMode[]{
                RoundingMode.HALF_UP, RoundingMode.HALF_DOWN,
                RoundingMode.CEILING, RoundingMode.FLOOR}) {
            DecimalFormat df = new DecimalFormat("0.00", us);
            df.setRoundingMode(rm);
            System.out.printf("  %-12s → %s%n", rm, df.format(rund));
        }

        // Prozent
        System.out.println("\nProzent-Formatierung (% multipliziert mit 100):");
        double[] anteile = {0.75, 0.333, 1.0, 0.005};
        for (double anteil : anteile) {
            DecimalFormat pct = new DecimalFormat("0.0%", us);
            System.out.printf("  %-5s → %s%n", anteil, pct.format(anteil));
        }

        // ── NumberFormat ──────────────────────────────────────────
        System.out.println("\n--- java.text.NumberFormat ---");
        System.out.println("Locale-bewusste Formatierung (Währung, Prozent, Zahl)\n");

        NumberFormat prozentUS = NumberFormat.getPercentInstance(Locale.US);
        prozentUS.setMaximumFractionDigits(2);
        System.out.println("Prozent (US):       " + prozentUS.format(0.1234));       // 12.34%

        NumberFormat waehrungUS = NumberFormat.getCurrencyInstance(Locale.US);
        System.out.println("Währung (US):       " + waehrungUS.format(1234.56));     // $1,234.56

        NumberFormat waehrungDE = NumberFormat.getCurrencyInstance(Locale.GERMANY);
        System.out.println("Währung (DE):       " + waehrungDE.format(1234.56));     // 1.234,56 €

        NumberFormat integer = NumberFormat.getIntegerInstance(Locale.US);
        System.out.println("Integer (US):       " + integer.format(9876543));        // 9,876,543

        // ── MessageFormat ─────────────────────────────────────────
        System.out.println("\n--- java.text.MessageFormat ---");
        System.out.println("Erstellt formatierte Texte mit Platzhaltern {0}, {1}, ...\n");

        Object[][] beispieleMsg = {
            new Object[]{"Hallo, {0}!",                 new Object[]{"Welt"}},
            new Object[]{"{0} + {1} = {2}",             new Object[]{"2", "3", "5"}},
            new Object[]{"Guten {0}, {1}!",             new Object[]{"Morgen", "Anna"}},
            new Object[]{"{0} von {1} Tests bestanden", new Object[]{"8", "10"}},
            new Object[]{"Fehler in Zeile {0}: {1}",   new Object[]{"42", "Variable nicht deklariert"}},
        };
        for (Object[] b : beispieleMsg) {
            System.out.println("  Vorlage:  \"" + b[0] + "\"");
            System.out.println("  Ergebnis: \"" + MessageFormat.format((String) b[0], (Object[]) b[1]) + "\"\n");
        }
    }

    // ============================================================
    //  G) Import-Anweisungen – Arten und Unterschiede
    // ============================================================

    public static void demoImportAnweisungen() {
        System.out.println("─────────────────────────────────────────");
        System.out.println("  G) Import-Anweisungen");
        System.out.println("─────────────────────────────────────────\n");

        System.out.println("1) KEIN IMPORT NÖTIG – java.lang wird automatisch importiert:");
        System.out.println("   String, Math, Integer, Double, Long, Boolean, Character,");
        System.out.println("   StringBuilder, System, Object, Exception, Thread, ...\n");

        System.out.println("2) EINZELKLASSEN-IMPORT – importiert genau eine Klasse:");
        System.out.println("   import java.math.BigDecimal;           // nur BigDecimal");
        System.out.println("   import java.util.ArrayList;            // nur ArrayList");
        System.out.println("   import java.util.regex.Pattern;        // nur Pattern\n");

        System.out.println("3) WILDCARD-IMPORT – importiert alle Klassen eines Packages:");
        System.out.println("   import java.util.*;            // ArrayList, HashMap, Optional, ...");
        System.out.println("   import java.math.*;            // BigDecimal, BigInteger, ...");
        System.out.println("   ⚠ Importiert KEINE Sub-Packages:");
        System.out.println("     import java.util.*;  deckt java.util.regex.* NICHT ab!");
        System.out.println("     import java.util.*;  deckt java.util.logging.* NICHT ab!\n");

        System.out.println("4) STATIC IMPORT – importiert statische Member direkt:");
        System.out.println("   import static java.lang.Math.PI;");
        System.out.println("   import static java.lang.Math.sqrt;");
        System.out.println("   import static java.util.Collections.unmodifiableList;");
        System.out.println("   → Dann verwendbar ohne Klassenname: PI statt Math.PI\n");

        System.out.println("5) NAMENSKOLLISION – zwei Klassen gleichen Namens:");
        System.out.println("   import java.util.List;");
        System.out.println("   // java.awt.List → vollqualifizierter Name nötig:");
        System.out.println("   java.awt.List awtListe = new java.awt.List();\n");

        System.out.println("6) VOLLQUALIFIZIERTER NAME – ohne jeglichen Import:");
        System.out.println("   java.util.ArrayList<String> liste = new java.util.ArrayList<>();");
        System.out.println("   → Umständlich, aber manchmal bei Konflikten nötig.\n");

        // Demo: static import bereits oben definiert
        System.out.println("Demo static import (PI und sqrt):");
        System.out.printf("  PI          = %.5f%n", PI);             // direkt, kein Math.PI
        System.out.printf("  sqrt(2)     = %.5f%n", sqrt(2));       // direkt, kein Math.sqrt
        System.out.printf("  Kreis r=7:  %.4f%n", PI * 7 * 7);
        System.out.println();
    }
}

