package ch.diethelm.lektion20_libraries;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import com.google.common.collect.*;
import com.google.common.base.*;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.*;
import org.apache.commons.lang3.math.NumberUtils;
import org.apache.commons.math3.stat.StatUtils;
import org.apache.commons.math3.stat.descriptive.moment.StandardDeviation;
import org.apache.commons.math3.stat.descriptive.rank.Percentile;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * ============================================================
 *  LEKTION 20 – Externe Libraries (Bibliotheken)
 * ============================================================
 *
 *  In dieser Lektion lernst du:
 *
 *  Was sind externe Libraries?
 *  → Bibliotheken, die du per Maven/Gradle einbindest.
 *  → Sie lösen häufige Probleme, die Java selbst nicht abdeckt.
 *  → Du sparst viel Zeit – kein Rad neu erfinden!
 *
 *  Welche Libraries lernst du kennen?
 *
 *  A) Apache Commons Lang 3
 *     → StringUtils, NumberUtils, ArrayUtils, RandomStringUtils
 *     → Hilfsmethoden für Strings, Zahlen und Arrays
 *
 *  B) Google Guava
 *     → ImmutableList, Multiset, BiMap, Joiner, Splitter, Strings
 *     → Erweiterte Collections und String-Utilities
 *
 *  C) Jackson (JSON)
 *     → ObjectMapper, JsonNode
 *     → Java-Objekte ↔ JSON konvertieren
 *
 *  D) Apache Commons Math
 *     → StatUtils, StandardDeviation, Percentile
 *     → Statistische und mathematische Berechnungen
 *
 *  E) Apache Commons IO
 *     → IOUtils
 *     → Streams und Strings einfach konvertieren
 *
 *  F) SLF4J + Logback
 *     → Logger
 *     → Professionelles Logging statt System.out.println
 *
 *  HINWEIS: Diese Datei zeigt FERTIGE BEISPIELE.
 *           Deine Aufgaben findest du in Lektion20_Aufgaben.java.
 *           Die Tests sind in Lektion20Test.java.
 */
public class Lektion20_Libraries {

    // SLF4J Logger – professionelles Logging
    private static final Logger log = LoggerFactory.getLogger(Lektion20_Libraries.class);

    public static void main(String[] args) throws Exception {
        starten();
    }

    public static void starten() throws Exception {
        System.out.println("========================================");
        System.out.println("  LEKTION 20 – Externe Libraries");
        System.out.println("========================================\n");

        demoCommonsLang();
        demoGuava();
        demoJackson();
        demoCommonsMath();
        demoCommonsIo();
        demoLogging();

        System.out.println("\n✅ Lektion 20 – alle Demos abgeschlossen!");
        System.out.println("→ Öffne Lektion20_Aufgaben.java für deine Übungen.");
        System.out.println("→ Führe Lektion20Test.java aus um deine Lösungen zu testen.");
    }

    // ============================================================
    //  A) Apache Commons Lang 3
    //     Maven: org.apache.commons:commons-lang3:3.14.0
    // ============================================================

    public static void demoCommonsLang() {
        System.out.println("─────────────────────────────────────────");
        System.out.println("  A) Apache Commons Lang 3");
        System.out.println("─────────────────────────────────────────\n");

        // --- StringUtils ---
        System.out.println("--- StringUtils ---");

        // isBlank: true für null, leer und nur-Leerzeichen
        System.out.println("isBlank(null)   = " + StringUtils.isBlank(null));   // true
        System.out.println("isBlank(\"  \")   = " + StringUtils.isBlank("  ")); // true
        System.out.println("isBlank(\"Hi\")   = " + StringUtils.isBlank("Hi")); // false

        // isEmpty vs isBlank
        System.out.println("isEmpty(\" \")    = " + StringUtils.isEmpty(" "));  // false (Leerzeichen zählt!)
        System.out.println("isBlank(\" \")    = " + StringUtils.isBlank(" "));  // true

        // reverse
        System.out.println("reverse(\"Java\") = " + StringUtils.reverse("Java")); // avaJ

        // capitalize / uncapitalize
        System.out.println("capitalize(\"hallo\")     = " + StringUtils.capitalize("hallo"));       // Hallo
        System.out.println("uncapitalize(\"HALLO\")   = " + StringUtils.uncapitalize("HALLO"));     // hALLO

        // abbreviate – kürzt auf max. Länge mit "..."
        System.out.println("abbreviate(\"Hallo Welt\", 8) = " + StringUtils.abbreviate("Hallo Welt", 8)); // "Hallo..."

        // repeat
        System.out.println("repeat(\"Ha\", 3)   = " + StringUtils.repeat("Ha", 3)); // HaHaHa

        // center, leftPad, rightPad
        System.out.println("center(\"Hi\", 10)  = |" + StringUtils.center("Hi", 10) + "|");
        System.out.println("leftPad(\"7\", 3, '0') = " + StringUtils.leftPad("7", 3, '0')); // 007
        System.out.println("rightPad(\"A\", 4, '-') = " + StringUtils.rightPad("A", 4, '-')); // A---

        // countMatches
        System.out.println("countMatches(\"banana\", \"a\") = " + StringUtils.countMatches("banana", "a")); // 3

        // defaultIfBlank / defaultString
        System.out.println("defaultIfBlank(null, \"Standard\") = " + StringUtils.defaultIfBlank(null, "Standard"));
        System.out.println("defaultIfBlank(\"  \", \"Standard\") = " + StringUtils.defaultIfBlank("  ", "Standard"));

        // contains, containsIgnoreCase
        System.out.println("containsIgnoreCase(\"Java\", \"java\") = " + StringUtils.containsIgnoreCase("Java", "java")); // true

        // --- NumberUtils ---
        System.out.println("\n--- NumberUtils ---");

        // Sicher zu int konvertieren (kein try-catch nötig!)
        System.out.println("toInt(\"42\")         = " + NumberUtils.toInt("42"));          // 42
        System.out.println("toInt(\"abc\", -1)    = " + NumberUtils.toInt("abc", -1));     // -1
        System.out.println("toInt(null, 0)       = " + NumberUtils.toInt(null, 0));        // 0

        // isDigits – nur Ziffern?
        System.out.println("isDigits(\"12345\")   = " + NumberUtils.isDigits("12345"));    // true
        System.out.println("isDigits(\"12.5\")    = " + NumberUtils.isDigits("12.5"));     // false

        // isCreatable – gültige Zahl?
        System.out.println("isCreatable(\"3.14\") = " + NumberUtils.isCreatable("3.14"));  // true
        System.out.println("isCreatable(\"0xFF\") = " + NumberUtils.isCreatable("0xFF"));  // true (Hex!)

        // --- ArrayUtils ---
        System.out.println("\n--- ArrayUtils ---");

        int[] zahlen = {5, 3, 1, 4, 2};
        System.out.println("Original: " + Arrays.toString(zahlen));

        int[] kopie = ArrayUtils.clone(zahlen);
        ArrayUtils.reverse(kopie);
        System.out.println("Umgekehrt (Kopie): " + Arrays.toString(kopie));

        System.out.println("contains([5,3,1,4,2], 3) = " + ArrayUtils.contains(zahlen, 3)); // true
        System.out.println("contains([5,3,1,4,2], 9) = " + ArrayUtils.contains(zahlen, 9)); // false

        String[] namen = {"Anna", "Bob", "Clara"};
        String[] erweiterert = ArrayUtils.add(namen, "David");
        System.out.println("add(namen, 'David') = " + Arrays.toString(erweiterert));

        int[] ohneErsten = ArrayUtils.remove(zahlen, 0); // Index 0 entfernen
        System.out.println("remove(index=0): " + Arrays.toString(ohneErsten));

        // --- RandomStringUtils ---
        System.out.println("\n--- RandomStringUtils ---");
        System.out.println("randomAlphanumeric(10) = " + RandomStringUtils.randomAlphanumeric(10));
        System.out.println("randomAlphabetic(8)    = " + RandomStringUtils.randomAlphabetic(8));
        System.out.println("randomNumeric(6)       = " + RandomStringUtils.randomNumeric(6));

        System.out.println();
    }

    // ============================================================
    //  B) Google Guava
    //     Maven: com.google.guava:guava:33.2.0-jre
    // ============================================================

    public static void demoGuava() {
        System.out.println("─────────────────────────────────────────");
        System.out.println("  B) Google Guava");
        System.out.println("─────────────────────────────────────────\n");

        // --- Immutable Collections ---
        System.out.println("--- Immutable Collections ---");

        ImmutableList<String> sprachen = ImmutableList.of("Java", "Python", "Go", "Rust");
        System.out.println("ImmutableList: " + sprachen);
        // sprachen.add("C++"); // → UnsupportedOperationException!

        ImmutableMap<String, Integer> noten = ImmutableMap.of("Mathe", 5, "Deutsch", 4, "Englisch", 6);
        System.out.println("ImmutableMap: " + noten);

        ImmutableSet<String> staedte = ImmutableSet.of("Bern", "Zürich", "Basel");
        System.out.println("ImmutableSet: " + staedte);

        // --- Strings (Guava) ---
        System.out.println("\n--- Strings (Guava) ---");

        System.out.println("isNullOrEmpty(null)  = " + Strings.isNullOrEmpty(null));  // true
        System.out.println("isNullOrEmpty(\"\")    = " + Strings.isNullOrEmpty(""));   // true
        System.out.println("isNullOrEmpty(\"Hi\")  = " + Strings.isNullOrEmpty("Hi")); // false

        System.out.println("padStart(\"7\", 3, '0')    = " + Strings.padStart("7", 3, '0'));      // 007
        System.out.println("padEnd(\"Hi\", 5, '.')     = " + Strings.padEnd("Hi", 5, '.'));       // Hi...
        System.out.println("repeat(\"=-\", 5)          = " + Strings.repeat("=-", 5));            // =-=-=-=-

        System.out.println("nullToEmpty(null)          = \"" + Strings.nullToEmpty(null) + "\""); // ""
        System.out.println("emptyToNull(\"\")            = " + Strings.emptyToNull(""));          // null

        // --- Joiner ---
        System.out.println("\n--- Joiner ---");
        List<String> items = List.of("Apfel", "Banane", "Kirsche");
        String verbunden = Joiner.on(", ").join(items);
        System.out.println("Joiner: " + verbunden); // Apfel, Banane, Kirsche

        // skipNulls: null-Werte überspringen
        List<String> mitNull = Arrays.asList("Apfel", null, "Kirsche", null, "Mango");
        System.out.println("Joiner (skipNulls): " + Joiner.on(" | ").skipNulls().join(mitNull));

        // useForNull: Platzhalter für null
        System.out.println("Joiner (useForNull): " + Joiner.on(", ").useForNull("(leer)").join(mitNull));

        // --- Splitter ---
        System.out.println("\n--- Splitter ---");
        String csv = "  Java,  Python ,  Go  ,  ";
        List<String> geteilt = Splitter.on(",")
                .trimResults()
                .omitEmptyStrings()
                .splitToList(csv);
        System.out.println("Splitter: " + geteilt); // [Java, Python, Go]

        // Splitter mit fixer Länge
        List<String> chunked = Splitter.fixedLength(3).splitToList("ABCDEFGHI");
        System.out.println("fixedLength(3): " + chunked); // [ABC, DEF, GHI]

        // --- Multiset ---
        System.out.println("\n--- Multiset (Häufigkeitszähler) ---");
        List<String> worte = List.of("Java", "Python", "Java", "Go", "Java", "Python");
        Multiset<String> haeufigkeit = HashMultiset.create(worte);
        System.out.println("Java   kommt " + haeufigkeit.count("Java")   + "x vor");
        System.out.println("Python kommt " + haeufigkeit.count("Python") + "x vor");
        System.out.println("Go     kommt " + haeufigkeit.count("Go")     + "x vor");
        System.out.println("C++    kommt " + haeufigkeit.count("C++")    + "x vor (nicht in Liste → 0)");

        // --- BiMap (Bidirektionale Map) ---
        System.out.println("\n--- BiMap (bidirektionale Map) ---");
        BiMap<String, String> hauptstaedte = HashBiMap.create();
        hauptstaedte.put("Schweiz", "Bern");
        hauptstaedte.put("Deutschland", "Berlin");
        hauptstaedte.put("Frankreich", "Paris");

        System.out.println("Land → Hauptstadt: Schweiz → " + hauptstaedte.get("Schweiz"));
        System.out.println("Hauptstadt → Land: Bern → " + hauptstaedte.inverse().get("Bern")); // Schweiz!

        // --- Lists.partition ---
        System.out.println("\n--- Lists.partition ---");
        List<Integer> nummern = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<List<Integer>> partitionen = Lists.partition(nummern, 3);
        System.out.println("Partitionen (3er-Gruppen): " + partitionen);
        // [[1, 2, 3], [4, 5, 6], [7, 8, 9], [10]]

        // --- Table (2D-Map) ---
        System.out.println("\n--- Table (Zeile × Spalte) ---");
        Table<String, String, Integer> noten2D = HashBasedTable.create();
        noten2D.put("Anna", "Mathe", 6);
        noten2D.put("Anna", "Deutsch", 5);
        noten2D.put("Bob",  "Mathe", 4);
        noten2D.put("Bob",  "Deutsch", 6);
        System.out.println("Anna/Mathe: " + noten2D.get("Anna", "Mathe"));
        System.out.println("Bob/Deutsch: " + noten2D.get("Bob", "Deutsch"));
        System.out.println("Alle Noten von Anna: " + noten2D.row("Anna"));

        System.out.println();
    }

    // ============================================================
    //  C) Jackson (JSON)
    //     Maven: com.fasterxml.jackson.core:jackson-databind:2.17.1
    // ============================================================

    public static void demoJackson() throws Exception {
        System.out.println("─────────────────────────────────────────");
        System.out.println("  C) Jackson – JSON");
        System.out.println("─────────────────────────────────────────\n");

        ObjectMapper mapper = new ObjectMapper();

        // --- Objekt → JSON (Serialisierung) ---
        System.out.println("--- Objekt → JSON (Serialisierung) ---");

        Lektion20_Aufgaben.Person person = new Lektion20_Aufgaben.Person("Anna Müller", 28, "anna@example.com");
        String json = mapper.writeValueAsString(person);
        System.out.println("JSON: " + json);

        // Schön formatierter JSON
        String schoenJson = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(person);
        System.out.println("Formatierter JSON:\n" + schoenJson);

        // --- JSON → Objekt (Deserialisierung) ---
        System.out.println("--- JSON → Objekt (Deserialisierung) ---");
        String inputJson = "{\"name\":\"Bob Schmid\",\"alter\":35,\"email\":\"bob@example.com\"}";
        Lektion20_Aufgaben.Person gelesen = mapper.readValue(inputJson, Lektion20_Aufgaben.Person.class);
        System.out.println("Name: " + gelesen.name);
        System.out.println("Alter: " + gelesen.alter);
        System.out.println("Email: " + gelesen.email);

        // --- JSON-Liste ---
        System.out.println("\n--- JSON-Liste ---");
        List<Lektion20_Aufgaben.Person> personen = List.of(
                new Lektion20_Aufgaben.Person("Clara", 22, "clara@example.com"),
                new Lektion20_Aufgaben.Person("David", 45, "david@example.com")
        );
        String listenJson = mapper.writeValueAsString(personen);
        System.out.println("Liste als JSON: " + listenJson);

        // Liste zurücklesen
        List<Lektion20_Aufgaben.Person> gelesen2 = mapper.readValue(listenJson,
                mapper.getTypeFactory().constructCollectionType(List.class, Lektion20_Aufgaben.Person.class));
        gelesen2.forEach(p -> System.out.println("  → " + p));

        // --- JsonNode (flexibles Lesen) ---
        System.out.println("\n--- JsonNode (flexibles Lesen) ---");
        String komplexJson = """
                {
                  "name": "Eva",
                  "alter": 30,
                  "adresse": {
                    "strasse": "Bahnhofstrasse 1",
                    "ort": "Zürich"
                  },
                  "hobbys": ["Lesen", "Sport", "Programmieren"]
                }
                """;

        JsonNode root = mapper.readTree(komplexJson);
        System.out.println("Name:    " + root.get("name").asText());
        System.out.println("Alter:   " + root.get("alter").asInt());
        System.out.println("Strasse: " + root.path("adresse").path("strasse").asText());
        System.out.println("Erstes Hobby: " + root.path("hobbys").get(0).asText());

        // Alle Hobbys ausgeben
        System.out.print("Alle Hobbys: ");
        root.path("hobbys").forEach(h -> System.out.print(h.asText() + " "));
        System.out.println();

        System.out.println();
    }

    // ============================================================
    //  D) Apache Commons Math
    //     Maven: org.apache.commons:commons-math3:3.6.1
    // ============================================================

    public static void demoCommonsMath() {
        System.out.println("─────────────────────────────────────────");
        System.out.println("  D) Apache Commons Math");
        System.out.println("─────────────────────────────────────────\n");

        double[] noten = {4.5, 5.0, 3.5, 6.0, 4.0, 5.5, 4.5, 3.0, 5.0, 4.5};

        System.out.println("Datensatz: " + Arrays.toString(noten));
        System.out.printf("Mittelwert:        %.2f%n", StatUtils.mean(noten));
        System.out.printf("Varianz:           %.2f%n", StatUtils.variance(noten));
        System.out.printf("Standardabw.:      %.2f%n", new StandardDeviation().evaluate(noten));
        System.out.printf("Minimum:           %.2f%n", StatUtils.min(noten));
        System.out.printf("Maximum:           %.2f%n", StatUtils.max(noten));
        System.out.printf("Summe:             %.2f%n", StatUtils.sum(noten));
        System.out.printf("Median (50. Pz.):  %.2f%n", new Percentile().evaluate(noten, 50));
        System.out.printf("25. Perzentile:    %.2f%n", new Percentile().evaluate(noten, 25));
        System.out.printf("75. Perzentile:    %.2f%n", new Percentile().evaluate(noten, 75));

        // Häufigkeitstabelle mit Guava + Statistik
        System.out.println("\n--- Geometrischer Mittelwert ---");
        double[] positiveWerte = {2.0, 8.0, 32.0}; // geo. Mittelwert = 8
        System.out.printf("Geo. Mittelwert: %.2f%n", StatUtils.geometricMean(positiveWerte));

        System.out.println();
    }

    // ============================================================
    //  E) Apache Commons IO
    //     Maven: commons-io:commons-io:2.16.1
    // ============================================================

    public static void demoCommonsIo() throws Exception {
        System.out.println("─────────────────────────────────────────");
        System.out.println("  E) Apache Commons IO");
        System.out.println("─────────────────────────────────────────\n");

        // --- String → InputStream → String ---
        System.out.println("--- String ↔ InputStream ---");
        String originalText = "Hallo Welt!\nDies ist Apache Commons IO.\nEinfach und praktisch.";

        // String zu InputStream
        InputStream is = IOUtils.toInputStream(originalText, StandardCharsets.UTF_8);

        // InputStream zurück zu String
        String gelesenerText = IOUtils.toString(is, StandardCharsets.UTF_8);
        System.out.println("Rückgelesen: " + gelesenerText.substring(0, 11) + "...");

        // --- Zeilenweise lesen ---
        System.out.println("\n--- Zeilenweise lesen ---");
        InputStream is2 = IOUtils.toInputStream(originalText, StandardCharsets.UTF_8);
        List<String> zeilen = IOUtils.readLines(is2, StandardCharsets.UTF_8);
        System.out.println("Anzahl Zeilen: " + zeilen.size());
        zeilen.forEach(z -> System.out.println("  > " + z));

        // --- InputStream kopieren ---
        System.out.println("\n--- Streams kopieren ---");
        String quellText = "Zu kopierende Daten...";
        InputStream quelle = IOUtils.toInputStream(quellText, StandardCharsets.UTF_8);
        ByteArrayOutputStream ziel = new ByteArrayOutputStream();
        long byteKopiert = IOUtils.copy(quelle, ziel);
        System.out.println("Bytes kopiert: " + byteKopiert);
        System.out.println("Inhalt Ziel: " + ziel.toString(StandardCharsets.UTF_8));

        // --- contentEquals ---
        System.out.println("\n--- contentEquals ---");
        InputStream a = IOUtils.toInputStream("Gleicher Text", StandardCharsets.UTF_8);
        InputStream b = IOUtils.toInputStream("Gleicher Text", StandardCharsets.UTF_8);
        InputStream c = IOUtils.toInputStream("Anderer Text", StandardCharsets.UTF_8);
        System.out.println("a == b: " + IOUtils.contentEquals(a, b)); // true
        // Streams wurden verbraucht, neue erstellen
        InputStream d = IOUtils.toInputStream("Gleicher Text", StandardCharsets.UTF_8);
        System.out.println("d == c: " + IOUtils.contentEquals(d, c)); // false

        System.out.println();
    }

    // ============================================================
    //  F) SLF4J + Logback
    //     Maven: org.slf4j:slf4j-api + ch.qos.logback:logback-classic
    // ============================================================

    public static void demoLogging() {
        System.out.println("─────────────────────────────────────────");
        System.out.println("  F) SLF4J + Logback – Professionelles Logging");
        System.out.println("─────────────────────────────────────────\n");

        System.out.println("Warum Logging statt System.out.println?");
        System.out.println("  → Log-Level (TRACE, DEBUG, INFO, WARN, ERROR) steuerbar");
        System.out.println("  → Zeitstempel und Klasse automatisch");
        System.out.println("  → In Produktion ohne Code-Änderung abschaltbar");
        System.out.println("  → Ausgabe in Datei, Konsole oder Cloud möglich\n");

        // Verschiedene Log-Level
        log.trace("TRACE: Sehr detaillierte Debug-Info (meist ausgeblendet)");
        log.debug("DEBUG: Entwickler-Info für Fehlersuche");
        log.info("INFO:  Wichtige Systemereignisse – Application gestartet, Daten geladen...");
        log.warn("WARN:  Warnung – etwas ist seltsam, funktioniert aber noch");
        log.error("ERROR: Fehler – etwas ist schiefgelaufen!");

        // Mit Parametern (kein String-Concatenation nötig → performant!)
        String name = "Anna";
        int alter = 28;
        log.info("Benutzer {} ist {} Jahre alt", name, alter);

        // Exception loggen
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            log.error("Division durch Null aufgetreten: {}", e.getMessage(), e);
        }

        System.out.println("\n→ Konfiguriere Logback in src/main/resources/logback.xml");
        System.out.println("→ Dann kannst du das Log-Level global steuern.\n");
    }
}

