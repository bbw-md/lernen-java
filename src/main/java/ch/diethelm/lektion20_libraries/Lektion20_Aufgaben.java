package ch.diethelm.lektion20_libraries;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.common.base.Joiner;
import com.google.common.base.Splitter;
import com.google.common.base.Strings;
import com.google.common.collect.*;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.*;
import org.apache.commons.lang3.math.NumberUtils;
import org.apache.commons.math3.stat.StatUtils;
import org.apache.commons.math3.stat.descriptive.moment.StandardDeviation;
import org.apache.commons.math3.stat.descriptive.rank.Percentile;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * ============================================================
 *  AUFGABEN – Lektion 20: Externe Libraries
 * ============================================================
 *
 *  DEINE AUFGABE:
 *  Implementiere jede Methode mit der angegebenen Library.
 *  Ersetze dazu den Platzhalter:
 *      throw new UnsupportedOperationException("TODO");
 *  durch die korrekte Implementierung.
 *
 *  TIPP: Lies zuerst die Beispiele in Lektion20_Libraries.java!
 *  Teste deine Lösung mit Lektion20Test.java.
 *
 *  ÜBERSICHT:
 *  Abschnitt A – Apache Commons Lang 3  (A01–A10)
 *  Abschnitt B – Google Guava           (B01–B08)
 *  Abschnitt C – Jackson (JSON)         (C01–C05)
 *  Abschnitt D – Apache Commons Math    (D01–D06)
 *  Abschnitt E – Apache Commons IO      (E01–E04)
 */
public class Lektion20_Aufgaben {

    // ============================================================
    //  Hilfsklasse: Person (für Jackson-Aufgaben)
    // ============================================================

    /**
     * Einfache Person-Klasse für JSON-Aufgaben.
     * Die Felder sind public, damit Jackson ohne Getter/Setter arbeitet.
     */
    public static class Person {
        public String name;
        public int alter;
        public String email;

        /** Standard-Konstruktor: von Jackson zum Deserialisieren benötigt */
        public Person() {}

        public Person(String name, int alter, String email) {
            this.name  = name;
            this.alter = alter;
            this.email = email;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Person p)) return false;
            return alter == p.alter
                    && Objects.equals(name,  p.name)
                    && Objects.equals(email, p.email);
        }

        @Override
        public int hashCode() {
            return Objects.hash(name, alter, email);
        }

        @Override
        public String toString() {
            return "Person{name='" + name + "', alter=" + alter + ", email='" + email + "'}";
        }
    }


    // ============================================================
    //  ABSCHNITT A – Apache Commons Lang 3
    //  Dokumentation: https://commons.apache.org/proper/commons-lang/
    // ============================================================

    public static class CommonsLang {

        /**
         * A01 – Prüfe ob ein String leer, null oder nur aus Leerzeichen besteht.
         * Beispiele:
         *   istLeerOderNull(null)   → true
         *   istLeerOderNull("  ")   → true
         *   istLeerOderNull("Hi")   → false
         *
         * Tipp: StringUtils.isBlank(s)
         */
        public boolean istLeerOderNull(String s) {
            throw new UnsupportedOperationException("TODO: StringUtils.isBlank verwenden");
        }

        /**
         * A02 – Kürze einen String auf maximal {@code max} Zeichen ab.
         * Wenn der String länger ist, wird er mit "..." abgeschlossen.
         * Beispiele:
         *   abkuerzen("Hallo Welt", 8)  → "Hallo..."   (8 Zeichen total)
         *   abkuerzen("Hallo", 10)      → "Hallo"      (kürzer → unveränderter)
         *
         * Tipp: StringUtils.abbreviate(s, max)
         *       max muss mindestens 4 sein!
         */
        public String abkuerzen(String s, int max) {
            throw new UnsupportedOperationException("TODO: StringUtils.abbreviate verwenden");
        }

        /**
         * A03 – Kehre einen String zeichenweise um.
         * Beispiele:
         *   umkehren("Java")   → "avaJ"
         *   umkehren("12345")  → "54321"
         *   umkehren(null)     → null
         *
         * Tipp: StringUtils.reverse(s)
         */
        public String umkehren(String s) {
            throw new UnsupportedOperationException("TODO: StringUtils.reverse verwenden");
        }

        /**
         * A04 – Schreibe den ersten Buchstaben gross, den Rest unverändert.
         * Beispiele:
         *   grossSchreibenBeginn("hallo welt")  → "Hallo welt"
         *   grossSchreibenBeginn("JAVA")        → "JAVA"
         *   grossSchreibenBeginn(null)           → null
         *
         * Tipp: StringUtils.capitalize(s)
         */
        public String grossSchreibenBeginn(String s) {
            throw new UnsupportedOperationException("TODO: StringUtils.capitalize verwenden");
        }

        /**
         * A05 – Erzeuge einen zufälligen alphanumerischen String der angegebenen Länge.
         * Beispiele:
         *   zufaelligerString(10) → z.B. "aB3xZ9qRtY"  (immer 10 Zeichen, nur [a-zA-Z0-9])
         *
         * Tipp: RandomStringUtils.randomAlphanumeric(laenge)
         */
        public String zufaelligerString(int laenge) {
            throw new UnsupportedOperationException("TODO: RandomStringUtils.randomAlphanumeric verwenden");
        }

        /**
         * A06 – Prüfe ob ein String ausschliesslich aus Ziffern besteht.
         * Beispiele:
         *   nurZiffern("12345")  → true
         *   nurZiffern("12.5")   → false
         *   nurZiffern("abc")    → false
         *   nurZiffern("")       → false
         *
         * Tipp: NumberUtils.isDigits(s)
         */
        public boolean nurZiffern(String s) {
            throw new UnsupportedOperationException("TODO: NumberUtils.isDigits verwenden");
        }

        /**
         * A07 – Konvertiere einen String zu int. Bei ungültigem Wert: Standardwert zurückgeben.
         * Beispiele:
         *   zuIntMitDefault("42", -1)    → 42
         *   zuIntMitDefault("abc", -1)   → -1
         *   zuIntMitDefault(null, 0)     → 0
         *
         * Tipp: NumberUtils.toInt(s, standard)
         */
        public int zuIntMitDefault(String s, int standard) {
            throw new UnsupportedOperationException("TODO: NumberUtils.toInt verwenden");
        }

        /**
         * A08 – Prüfe ob ein String-Array einen bestimmten Wert enthält.
         * Beispiele:
         *   arrayEnthaelt(new String[]{"Anna","Bob","Clara"}, "Bob")    → true
         *   arrayEnthaelt(new String[]{"Anna","Bob","Clara"}, "David")  → false
         *
         * Tipp: ArrayUtils.contains(arr, wert)
         */
        public boolean arrayEnthaelt(String[] arr, String wert) {
            throw new UnsupportedOperationException("TODO: ArrayUtils.contains verwenden");
        }

        /**
         * A09 – Kehre ein int-Array um, ohne das Original zu verändern.
         * Gibt eine neue (umgekehrte) Kopie zurück.
         * Beispiele:
         *   arrayUmkehren(new int[]{1, 2, 3, 4, 5}) → [5, 4, 3, 2, 1]
         *
         * Tipp: ArrayUtils.clone(arr) → ArrayUtils.reverse(kopie)
         *       ArrayUtils.reverse() verändert das Array in-place!
         */
        public int[] arrayUmkehren(int[] arr) {
            throw new UnsupportedOperationException("TODO: ArrayUtils.clone + ArrayUtils.reverse verwenden");
        }

        /**
         * A10 – Gibt den Standardwert zurück, wenn der String null, leer oder nur Leerzeichen ist.
         * Beispiele:
         *   standardwertWennLeer(null,  "Standard")  → "Standard"
         *   standardwertWennLeer("  ", "Standard")   → "Standard"
         *   standardwertWennLeer("Hi",  "Standard")  → "Hi"
         *
         * Tipp: StringUtils.defaultIfBlank(s, standard)
         */
        public String standardwertWennLeer(String s, String standard) {
            throw new UnsupportedOperationException("TODO: StringUtils.defaultIfBlank verwenden");
        }
    }


    // ============================================================
    //  ABSCHNITT B – Google Guava
    //  Dokumentation: https://guava.dev/releases/33.2.0/api/docs/
    // ============================================================

    public static class GuavaUtil {

        /**
         * B01 – Erstelle eine unveränderliche (immutable) Liste aus den gegebenen Elementen.
         * Beispiele:
         *   unveraenderlicheListe("Java","Python","Go") → ImmutableList["Java","Python","Go"]
         *
         * Tipp: ImmutableList.copyOf(Arrays.asList(elemente))
         *       oder ImmutableList.of(elemente) wenn genau 1-11 Elemente
         */
        public ImmutableList<String> unveraenderlicheListe(String... elemente) {
            throw new UnsupportedOperationException("TODO: ImmutableList verwenden");
        }

        /**
         * B02 – Prüfe ob ein String null oder leer ist (Guava-Version).
         * Beispiele:
         *   istNullOderLeer(null)  → true
         *   istNullOderLeer("")    → true
         *   istNullOderLeer(" ")   → false  (Leerzeichen ist NICHT leer!)
         *   istNullOderLeer("Hi")  → false
         *
         * Tipp: Strings.isNullOrEmpty(s)
         *       (Unterschied zu StringUtils.isBlank: Leerzeichen ist hier FALSE!)
         */
        public boolean istNullOderLeer(String s) {
            throw new UnsupportedOperationException("TODO: Strings.isNullOrEmpty verwenden");
        }

        /**
         * B03 – Fülle einen String links mit einem Zeichen auf, bis er die Mindestlänge hat.
         * Beispiele:
         *   linksAuffuellen("7",   3, '0')  → "007"
         *   linksAuffuellen("42",  5, ' ')  → "   42"
         *   linksAuffuellen("abc", 3, '0')  → "abc"  (bereits lang genug)
         *
         * Tipp: Strings.padStart(s, laenge, zeichen)
         */
        public String linksAuffuellen(String s, int laenge, char zeichen) {
            throw new UnsupportedOperationException("TODO: Strings.padStart verwenden");
        }

        /**
         * B04 – Teile eine Liste in Partitionen (Untergruppen) der angegebenen Grösse.
         * Beispiele:
         *   inPartitionen([1,2,3,4,5,6,7], 3) → [[1,2,3], [4,5,6], [7]]
         *
         * Tipp: Lists.partition(liste, groesse)
         */
        public List<List<Integer>> inPartitionen(List<Integer> liste, int groesse) {
            throw new UnsupportedOperationException("TODO: Lists.partition verwenden");
        }

        /**
         * B05 – Zähle wie oft jedes Element in der Liste vorkommt.
         * Gibt ein Multiset zurück (wie ein Set, aber mit Häufigkeitszähler).
         * Beispiele:
         *   vorkommenZaehlen(["Java","Python","Java","Go","Java"])
         *     → Multiset mit Java×3, Python×1, Go×1
         *   ms.count("Java")   → 3
         *   ms.count("C++")    → 0  (nicht vorhanden)
         *
         * Tipp: HashMultiset.create(liste)
         */
        public Multiset<String> vorkommenZaehlen(List<String> liste) {
            throw new UnsupportedOperationException("TODO: HashMultiset.create verwenden");
        }

        /**
         * B06 – Verbinde eine Collection von Strings mit einem Trenner zu einem String.
         * Null-Werte sollen übersprungen werden.
         * Beispiele:
         *   verbinden(", ", ["Apfel","Banane","Kirsche"])   → "Apfel, Banane, Kirsche"
         *   verbinden(" | ", ["A", null, "B", null, "C"])   → "A | B | C"
         *
         * Tipp: Joiner.on(trenner).skipNulls().join(elemente)
         */
        public String verbinden(String trenner, Iterable<String> elemente) {
            throw new UnsupportedOperationException("TODO: Joiner.on(...).skipNulls().join(...) verwenden");
        }

        /**
         * B07 – Trenne einen String anhand eines Trenners auf.
         * Leerzeichen am Rand entfernen (trimResults), leere Teile ignorieren (omitEmptyStrings).
         * Beispiele:
         *   trennen("  Java,  Python ,  Go  ,  ", ",")
         *     → ["Java", "Python", "Go"]
         *   trennen("a;;b;c;;", ";")
         *     → ["a", "b", "c"]
         *
         * Tipp: Splitter.on(trenner).trimResults().omitEmptyStrings().splitToList(s)
         */
        public List<String> trennen(String s, String trenner) {
            throw new UnsupportedOperationException("TODO: Splitter.on(...).trimResults().omitEmptyStrings().splitToList(...) verwenden");
        }

        /**
         * B08 – Finde den Schlüssel (Land) für einen gegebenen Wert (Hauptstadt) in einer Map.
         * Nutze dazu eine BiMap, die in beide Richtungen nachschlägt.
         * Beispiele:
         *   biMapSchluesselFuerWert({"Schweiz"→"Bern", "Deutschland"→"Berlin"}, "Bern")
         *     → "Schweiz"
         *   biMapSchluesselFuerWert({...}, "Paris")
         *     → null  (wenn Paris nicht in der Map)
         *
         * Tipp: HashBiMap.create(map).inverse().get(wert)
         */
        public String biMapSchluesselFuerWert(Map<String, String> map, String wert) {
            throw new UnsupportedOperationException("TODO: HashBiMap.create(map).inverse().get(wert) verwenden");
        }
    }


    // ============================================================
    //  ABSCHNITT C – Jackson (JSON)
    //  Dokumentation: https://github.com/FasterXML/jackson-databind
    // ============================================================

    public static class JsonUtil {

        private final ObjectMapper mapper = new ObjectMapper();

        /**
         * C01 – Serialisiere ein Person-Objekt als JSON-String.
         * Beispiele:
         *   zuJson(new Person("Anna",28,"anna@example.com"))
         *     → '{"name":"Anna","alter":28,"email":"anna@example.com"}'
         *
         * Tipp: mapper.writeValueAsString(obj)
         *       Wirft JsonProcessingException → als Exception weiterleiten
         */
        public String zuJson(Person person) throws Exception {
            throw new UnsupportedOperationException("TODO: mapper.writeValueAsString verwenden");
        }

        /**
         * C02 – Deserialisiere einen JSON-String in ein Person-Objekt.
         * Beispiele:
         *   personAusJson("{\"name\":\"Bob\",\"alter\":35,\"email\":\"bob@x.com\"}")
         *     → Person{name="Bob", alter=35, email="bob@x.com"}
         *
         * Tipp: mapper.readValue(json, Person.class)
         */
        public Person personAusJson(String json) throws Exception {
            throw new UnsupportedOperationException("TODO: mapper.readValue verwenden");
        }

        /**
         * C03 – Deserialisiere einen JSON-Array-String in eine Liste von Personen.
         * Beispiele:
         *   personListeAusJson("[{\"name\":\"Anna\",\"alter\":28,\"email\":\"a@b.com\"}]")
         *     → [Person{Anna, 28, a@b.com}]
         *
         * Tipp: mapper.readValue(json, new TypeReference<List<Person>>() {})
         */
        public List<Person> personListeAusJson(String json) throws Exception {
            throw new UnsupportedOperationException("TODO: mapper.readValue mit TypeReference verwenden");
        }

        /**
         * C04 – Lese einen einzelnen String-Wert aus einem JSON-String anhand des Feldnamens.
         * Beispiele:
         *   jsonFeldLesen("{\"name\":\"Anna\",\"alter\":28}", "name")  → "Anna"
         *   jsonFeldLesen("{\"name\":\"Anna\",\"alter\":28}", "alter") → "28"
         *
         * Tipp: mapper.readTree(json).get(feldName).asText()
         */
        public String jsonFeldLesen(String json, String feldName) throws Exception {
            throw new UnsupportedOperationException("TODO: mapper.readTree(json).get(feldName).asText() verwenden");
        }

        /**
         * C05 – Gib nur jene Personen zurück, die mindestens {@code minAlter} Jahre alt sind.
         * Lese die Personen zuerst aus dem JSON-String, filtere dann mit Stream.
         * Beispiele:
         *   json = "[{Anna,28},{Bob,35},{Clara,22}]"
         *   personenNachAlterFiltern(json, 25) → [Person{Bob,35}, Person{Anna,28}]
         *   Reihenfolge egal (nur Alter >= minAlter)
         *
         * Tipp: personListeAusJson(json) → stream().filter(p -> p.alter >= minAlter).toList()
         */
        public List<Person> personenNachAlterFiltern(String json, int minAlter) throws Exception {
            throw new UnsupportedOperationException("TODO: personListeAusJson + stream().filter verwenden");
        }
    }


    // ============================================================
    //  ABSCHNITT D – Apache Commons Math
    //  Dokumentation: https://commons.apache.org/proper/commons-math/
    // ============================================================

    public static class MathUtil {

        /**
         * D01 – Berechne den Mittelwert (Durchschnitt) eines double-Arrays.
         * Beispiele:
         *   mittelwert(new double[]{2.0, 4.0, 6.0})   → 4.0
         *   mittelwert(new double[]{1.0, 2.0, 3.0, 4.0}) → 2.5
         *
         * Tipp: StatUtils.mean(zahlen)
         */
        public double mittelwert(double[] zahlen) {
            throw new UnsupportedOperationException("TODO: StatUtils.mean verwenden");
        }

        /**
         * D02 – Berechne die Standardabweichung eines double-Arrays.
         * (Wie stark weichen die Werte vom Mittelwert ab?)
         * Beispiele:
         *   standardabweichung(new double[]{2.0, 4.0, 4.0, 4.0, 5.0, 5.0, 7.0, 9.0})
         *     → ≈ 2.0
         *
         * Tipp: new StandardDeviation().evaluate(zahlen)
         */
        public double standardabweichung(double[] zahlen) {
            throw new UnsupportedOperationException("TODO: new StandardDeviation().evaluate verwenden");
        }

        /**
         * D03 – Berechne den Median (50. Perzentile) eines double-Arrays.
         * Beispiele:
         *   median(new double[]{1.0, 2.0, 3.0, 4.0, 5.0})  → 3.0
         *   median(new double[]{1.0, 2.0, 3.0, 4.0})        → 2.5
         *
         * Tipp: new Percentile().evaluate(zahlen, 50)
         */
        public double median(double[] zahlen) {
            throw new UnsupportedOperationException("TODO: new Percentile().evaluate(zahlen, 50) verwenden");
        }

        /**
         * D04 – Berechne die Varianz eines double-Arrays.
         * (Mittleres quadratisches Abweichungsquadrat vom Mittelwert)
         * Beispiele:
         *   varianz(new double[]{2.0, 4.0, 4.0, 4.0, 5.0, 5.0, 7.0, 9.0}) → ≈ 4.0
         *
         * Tipp: StatUtils.variance(zahlen)
         */
        public double varianz(double[] zahlen) {
            throw new UnsupportedOperationException("TODO: StatUtils.variance verwenden");
        }

        /**
         * D05 – Gib den Maximalwert eines double-Arrays zurück.
         * Beispiele:
         *   maximum(new double[]{3.0, 7.0, 1.0, 5.0})  → 7.0
         *
         * Tipp: StatUtils.max(zahlen)
         */
        public double maximum(double[] zahlen) {
            throw new UnsupportedOperationException("TODO: StatUtils.max verwenden");
        }

        /**
         * D06 – Gib den Minimalwert eines double-Arrays zurück.
         * Beispiele:
         *   minimum(new double[]{3.0, 7.0, 1.0, 5.0})  → 1.0
         *
         * Tipp: StatUtils.min(zahlen)
         */
        public double minimum(double[] zahlen) {
            throw new UnsupportedOperationException("TODO: StatUtils.min verwenden");
        }
    }


    // ============================================================
    //  ABSCHNITT E – Apache Commons IO
    //  Dokumentation: https://commons.apache.org/proper/commons-io/
    // ============================================================

    public static class IoUtil {

        /**
         * E01 – Konvertiere einen String in einen InputStream (UTF-8).
         * Beispiele:
         *   stringZuInputStream("Hallo") → InputStream der "Hallo" enthält
         *
         * Tipp: IOUtils.toInputStream(text, StandardCharsets.UTF_8)
         */
        public InputStream stringZuInputStream(String text) {
            throw new UnsupportedOperationException("TODO: IOUtils.toInputStream verwenden");
        }

        /**
         * E02 – Lese den Inhalt eines InputStreams als String (UTF-8).
         * Beispiele:
         *   inputStreamZuString(inputStream) → "Inhalt des Streams"
         *
         * Tipp: IOUtils.toString(is, StandardCharsets.UTF_8)
         */
        public String inputStreamZuString(InputStream is) throws Exception {
            throw new UnsupportedOperationException("TODO: IOUtils.toString verwenden");
        }

        /**
         * E03 – Zähle die Anzahl Zeilen in einem mehrzeiligen String.
         * Leere Zeilen werden mitgezählt.
         * Beispiele:
         *   zeilenZaehlen("Zeile1\nZeile2\nZeile3")  → 3
         *   zeilenZaehlen("Nur eine Zeile")           → 1
         *   zeilenZaehlen("")                          → 0
         *
         * Tipp:
         *   InputStream is = IOUtils.toInputStream(text, StandardCharsets.UTF_8);
         *   List<String> zeilen = IOUtils.readLines(is, StandardCharsets.UTF_8);
         *   return zeilen.size();
         *
         *   (Sonderfall: leerer String → leere Liste → 0)
         */
        public int zeilenZaehlen(String text) throws Exception {
            throw new UnsupportedOperationException("TODO: IOUtils.toInputStream + IOUtils.readLines verwenden");
        }

        /**
         * E04 – Kopiere alle Bytes von einem InputStream in einen OutputStream.
         * Gibt die Anzahl kopierten Bytes zurück.
         * Beispiele:
         *   ByteArrayOutputStream out = new ByteArrayOutputStream();
         *   kopiieren(inputStream, out) → anzahl kopierte Bytes
         *
         * Tipp: IOUtils.copy(von, nach)
         */
        public long kopiieren(InputStream von, OutputStream nach) throws Exception {
            throw new UnsupportedOperationException("TODO: IOUtils.copy verwenden");
        }
    }
}

