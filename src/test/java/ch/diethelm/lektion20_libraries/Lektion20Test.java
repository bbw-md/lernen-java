package ch.diethelm.lektion20_libraries;

import com.google.common.collect.*;
import org.apache.commons.lang3.RandomStringUtils;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * ============================================================
 *  LEKTION 20 – Tests für Externe Libraries
 * ============================================================
 *
 *  Diese Tests prüfen deine Implementierungen in Lektion20_Aufgaben.java.
 *
 *  Ablauf:
 *  1. Führe die Tests aus → alle schlagen FEHL (UnsupportedOperationException)
 *  2. Implementiere eine Methode in Lektion20_Aufgaben.java
 *  3. Führe die Tests erneut aus → der entsprechende Test wird GRÜN
 *  4. Wiederhole für alle Aufgaben
 *
 *  Ziel: Alle 33 Tests sind GRÜN ✅
 */
@DisplayName("📦 Lektion 20 – Externe Libraries")
class Lektion20Test {

    // ============================================================
    //  ABSCHNITT A – Apache Commons Lang 3
    // ============================================================

    @Nested
    @DisplayName("A – Apache Commons Lang 3")
    class CommonsLangTest {

        private Lektion20_Aufgaben.CommonsLang lang;

        @BeforeEach
        void setUp() {
            lang = new Lektion20_Aufgaben.CommonsLang();
        }

        // --- A01: istLeerOderNull ---

        @Test
        @DisplayName("A01: istLeerOderNull – null → true")
        void a01_null() {
            assertTrue(lang.istLeerOderNull(null));
        }

        @Test
        @DisplayName("A01: istLeerOderNull – nur Leerzeichen → true")
        void a01_nurLeerzeichen() {
            assertTrue(lang.istLeerOderNull("   "));
        }

        @Test
        @DisplayName("A01: istLeerOderNull – leerer String → true")
        void a01_leerString() {
            assertTrue(lang.istLeerOderNull(""));
        }

        @Test
        @DisplayName("A01: istLeerOderNull – normaler String → false")
        void a01_normalerString() {
            assertFalse(lang.istLeerOderNull("Hallo"));
        }

        @Test
        @DisplayName("A01: istLeerOderNull – einzelnes Leerzeichen → true")
        void a01_einzelnesLeerzeichen() {
            assertTrue(lang.istLeerOderNull(" "));
        }

        // --- A02: abkuerzen ---

        @Test
        @DisplayName("A02: abkuerzen – langer String wird abgekürzt")
        void a02_langString() {
            String ergebnis = lang.abkuerzen("Hallo Welt", 8);
            assertEquals(8, ergebnis.length(),
                    "Abgekürzter String soll genau max Zeichen haben");
            assertTrue(ergebnis.endsWith("..."),
                    "Abgekürzter String soll mit '...' enden");
        }

        @Test
        @DisplayName("A02: abkuerzen – kurzer String bleibt unverändert")
        void a02_kurzerString() {
            assertEquals("Hallo", lang.abkuerzen("Hallo", 10));
        }

        @Test
        @DisplayName("A02: abkuerzen – exakt passender String bleibt unverändert")
        void a02_exaktPassend() {
            assertEquals("Hallo", lang.abkuerzen("Hallo", 5));
        }

        // --- A03: umkehren ---

        @Test
        @DisplayName("A03: umkehren – 'Java' → 'avaJ'")
        void a03_java() {
            assertEquals("avaJ", lang.umkehren("Java"));
        }

        @Test
        @DisplayName("A03: umkehren – Palindrom bleibt gleich")
        void a03_palindrom() {
            assertEquals("level", lang.umkehren("level"));
        }

        @Test
        @DisplayName("A03: umkehren – leerer String bleibt leer")
        void a03_leerString() {
            assertEquals("", lang.umkehren(""));
        }

        @Test
        @DisplayName("A03: umkehren – Zahlenstring")
        void a03_zahlen() {
            assertEquals("54321", lang.umkehren("12345"));
        }

        // --- A04: grossSchreibenBeginn ---

        @Test
        @DisplayName("A04: grossSchreibenBeginn – Kleinbuchstabe → gross")
        void a04_klein() {
            assertEquals("Hallo welt", lang.grossSchreibenBeginn("hallo welt"));
        }

        @Test
        @DisplayName("A04: grossSchreibenBeginn – bereits gross bleibt gross")
        void a04_bereitsGross() {
            assertEquals("JAVA", lang.grossSchreibenBeginn("JAVA"));
        }

        @Test
        @DisplayName("A04: grossSchreibenBeginn – einzelner Buchstabe")
        void a04_einzelnerBuchstabe() {
            assertEquals("A", lang.grossSchreibenBeginn("a"));
        }

        // --- A05: zufaelligerString ---

        @Test
        @DisplayName("A05: zufaelligerString – korrekte Länge")
        void a05_laenge() {
            String s = lang.zufaelligerString(10);
            assertEquals(10, s.length(), "Zufälliger String soll genau 10 Zeichen haben");
        }

        @Test
        @DisplayName("A05: zufaelligerString – nur alphanumerisch [a-zA-Z0-9]")
        void a05_alphanumerisch() {
            String s = lang.zufaelligerString(100);
            assertTrue(s.matches("[a-zA-Z0-9]+"),
                    "Zufälliger String darf nur Buchstaben und Ziffern enthalten");
        }

        @ParameterizedTest(name = "zufaelligerString({0}) hat Länge {0}")
        @ValueSource(ints = {1, 5, 20, 50})
        @DisplayName("A05: zufaelligerString – verschiedene Längen")
        void a05_verschiedeneLaengen(int laenge) {
            assertEquals(laenge, lang.zufaelligerString(laenge).length());
        }

        // --- A06: nurZiffern ---

        @Test
        @DisplayName("A06: nurZiffern – '12345' → true")
        void a06_nurZiffern() {
            assertTrue(lang.nurZiffern("12345"));
        }

        @Test
        @DisplayName("A06: nurZiffern – '12.5' → false (Punkt kein Ziffer)")
        void a06_mitPunkt() {
            assertFalse(lang.nurZiffern("12.5"));
        }

        @Test
        @DisplayName("A06: nurZiffern – 'abc' → false")
        void a06_buchstaben() {
            assertFalse(lang.nurZiffern("abc"));
        }

        @Test
        @DisplayName("A06: nurZiffern – '' (leer) → false")
        void a06_leer() {
            assertFalse(lang.nurZiffern(""));
        }

        // --- A07: zuIntMitDefault ---

        @Test
        @DisplayName("A07: zuIntMitDefault – gültiger Wert '42' → 42")
        void a07_gueltig() {
            assertEquals(42, lang.zuIntMitDefault("42", -1));
        }

        @Test
        @DisplayName("A07: zuIntMitDefault – ungültiger Wert 'abc' → Standardwert")
        void a07_ungueltig() {
            assertEquals(-1, lang.zuIntMitDefault("abc", -1));
        }

        @Test
        @DisplayName("A07: zuIntMitDefault – null → Standardwert")
        void a07_null() {
            assertEquals(0, lang.zuIntMitDefault(null, 0));
        }

        @ParameterizedTest(name = "zuIntMitDefault(\"{0}\", -99) = {1}")
        @CsvSource({
                "42,    42",
                "0,      0",
                "-5,    -5",
                "abc,  -99",
                "'',   -99"
        })
        @DisplayName("A07: zuIntMitDefault – verschiedene Fälle")
        void a07_verschiedeneFaelle(String eingabe, int erwartet) {
            assertEquals(erwartet, lang.zuIntMitDefault(eingabe, -99));
        }

        // --- A08: arrayEnthaelt ---

        @Test
        @DisplayName("A08: arrayEnthaelt – vorhandener Wert → true")
        void a08_vorhanden() {
            assertTrue(lang.arrayEnthaelt(new String[]{"Anna", "Bob", "Clara"}, "Bob"));
        }

        @Test
        @DisplayName("A08: arrayEnthaelt – nicht vorhandener Wert → false")
        void a08_nichtVorhanden() {
            assertFalse(lang.arrayEnthaelt(new String[]{"Anna", "Bob", "Clara"}, "David"));
        }

        @Test
        @DisplayName("A08: arrayEnthaelt – leeres Array → false")
        void a08_leeresArray() {
            assertFalse(lang.arrayEnthaelt(new String[]{}, "Anna"));
        }

        @Test
        @DisplayName("A08: arrayEnthaelt – Gross-/Kleinschreibung beachten")
        void a08_grossKlein() {
            // "anna" ≠ "Anna" → false
            assertFalse(lang.arrayEnthaelt(new String[]{"Anna", "Bob"}, "anna"));
        }

        // --- A09: arrayUmkehren ---

        @Test
        @DisplayName("A09: arrayUmkehren – [1,2,3,4,5] → [5,4,3,2,1]")
        void a09_normal() {
            assertArrayEquals(new int[]{5, 4, 3, 2, 1},
                    lang.arrayUmkehren(new int[]{1, 2, 3, 4, 5}));
        }

        @Test
        @DisplayName("A09: arrayUmkehren – Original wird NICHT verändert")
        void a09_originalUnveraendert() {
            int[] original = {1, 2, 3, 4, 5};
            lang.arrayUmkehren(original);
            assertArrayEquals(new int[]{1, 2, 3, 4, 5}, original,
                    "Das Original-Array darf nicht verändert werden!");
        }

        @Test
        @DisplayName("A09: arrayUmkehren – einzelnes Element")
        void a09_einzeln() {
            assertArrayEquals(new int[]{42}, lang.arrayUmkehren(new int[]{42}));
        }

        // --- A10: standardwertWennLeer ---

        @Test
        @DisplayName("A10: standardwertWennLeer – null → Standardwert")
        void a10_null() {
            assertEquals("Standard", lang.standardwertWennLeer(null, "Standard"));
        }

        @Test
        @DisplayName("A10: standardwertWennLeer – Leerzeichen → Standardwert")
        void a10_leerzeichen() {
            assertEquals("Standard", lang.standardwertWennLeer("  ", "Standard"));
        }

        @Test
        @DisplayName("A10: standardwertWennLeer – normaler String → unveränderter String")
        void a10_normal() {
            assertEquals("Hallo", lang.standardwertWennLeer("Hallo", "Standard"));
        }
    }


    // ============================================================
    //  ABSCHNITT B – Google Guava
    // ============================================================

    @Nested
    @DisplayName("B – Google Guava")
    class GuavaTest {

        private Lektion20_Aufgaben.GuavaUtil guava;

        @BeforeEach
        void setUp() {
            guava = new Lektion20_Aufgaben.GuavaUtil();
        }

        // --- B01: unveraenderlicheListe ---

        @Test
        @DisplayName("B01: unveraenderlicheListe – Elemente vorhanden")
        void b01_inhalt() {
            ImmutableList<String> liste = guava.unveraenderlicheListe("Java", "Python", "Go");
            assertEquals(3, liste.size());
            assertTrue(liste.contains("Java"));
            assertTrue(liste.contains("Python"));
            assertTrue(liste.contains("Go"));
        }

        @Test
        @DisplayName("B01: unveraenderlicheListe – unveränderlich (kein add möglich)")
        void b01_unveraenderlich() {
            ImmutableList<String> liste = guava.unveraenderlicheListe("Java", "Python");
            assertThrows(UnsupportedOperationException.class,
                    () -> liste.add("C++"),
                    "ImmutableList darf nicht veränderbar sein");
        }

        @Test
        @DisplayName("B01: unveraenderlicheListe – Reihenfolge erhalten")
        void b01_reihenfolge() {
            ImmutableList<String> liste = guava.unveraenderlicheListe("A", "B", "C");
            assertEquals("A", liste.get(0));
            assertEquals("B", liste.get(1));
            assertEquals("C", liste.get(2));
        }

        // --- B02: istNullOderLeer ---

        @Test
        @DisplayName("B02: istNullOderLeer – null → true")
        void b02_null() {
            assertTrue(guava.istNullOderLeer(null));
        }

        @Test
        @DisplayName("B02: istNullOderLeer – leer '' → true")
        void b02_leer() {
            assertTrue(guava.istNullOderLeer(""));
        }

        @Test
        @DisplayName("B02: istNullOderLeer – Leerzeichen ' ' → false (Unterschied zu isBlank!)")
        void b02_leerzeichen() {
            assertFalse(guava.istNullOderLeer(" "),
                    "Strings.isNullOrEmpty betrachtet Leerzeichen als NICHT leer!");
        }

        @Test
        @DisplayName("B02: istNullOderLeer – normaler String → false")
        void b02_normal() {
            assertFalse(guava.istNullOderLeer("Hallo"));
        }

        // --- B03: linksAuffuellen ---

        @Test
        @DisplayName("B03: linksAuffuellen – '7' auf Länge 3 mit '0' → '007'")
        void b03_nummer() {
            assertEquals("007", guava.linksAuffuellen("7", 3, '0'));
        }

        @Test
        @DisplayName("B03: linksAuffuellen – String bereits lang genug → unverändert")
        void b03_bereitsLangGenug() {
            assertEquals("abc", guava.linksAuffuellen("abc", 3, '0'));
        }

        @Test
        @DisplayName("B03: linksAuffuellen – mit Leerzeichen")
        void b03_leerzeichen() {
            assertEquals("   42", guava.linksAuffuellen("42", 5, ' '));
        }

        @ParameterizedTest(name = "linksAuffuellen(\"{0}\", {1}, '0') = \"{2}\"")
        @CsvSource({
                "1,    4, 0001",
                "42,   5, 00042",
                "1000, 4, 1000",
        })
        @DisplayName("B03: linksAuffuellen – verschiedene Fälle")
        void b03_varianten(String s, int laenge, String erwartet) {
            assertEquals(erwartet, guava.linksAuffuellen(s, laenge, '0'));
        }

        // --- B04: inPartitionen ---

        @Test
        @DisplayName("B04: inPartitionen – 10 Elemente, Grösse 3 → 4 Partitionen")
        void b04_normal() {
            List<Integer> input = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
            List<List<Integer>> partitionen = guava.inPartitionen(input, 3);
            assertEquals(4, partitionen.size());
            assertEquals(List.of(1, 2, 3), partitionen.get(0));
            assertEquals(List.of(4, 5, 6), partitionen.get(1));
            assertEquals(List.of(7, 8, 9), partitionen.get(2));
            assertEquals(List.of(10),       partitionen.get(3));
        }

        @Test
        @DisplayName("B04: inPartitionen – Liste teilbar → alle gleich gross")
        void b04_gleichmassig() {
            List<Integer> input = List.of(1, 2, 3, 4, 5, 6);
            List<List<Integer>> partitionen = guava.inPartitionen(input, 2);
            assertEquals(3, partitionen.size());
            partitionen.forEach(p -> assertEquals(2, p.size()));
        }

        // --- B05: vorkommenZaehlen ---

        @Test
        @DisplayName("B05: vorkommenZaehlen – Java ×3, Python ×1, Go ×1")
        void b05_zaehlen() {
            List<String> liste = List.of("Java", "Python", "Java", "Go", "Java");
            Multiset<String> ms = guava.vorkommenZaehlen(liste);
            assertEquals(3, ms.count("Java"));
            assertEquals(1, ms.count("Python"));
            assertEquals(1, ms.count("Go"));
        }

        @Test
        @DisplayName("B05: vorkommenZaehlen – nicht vorhandenes Element → 0")
        void b05_nichtVorhanden() {
            List<String> liste = List.of("Java", "Python");
            Multiset<String> ms = guava.vorkommenZaehlen(liste);
            assertEquals(0, ms.count("C++"));
        }

        @Test
        @DisplayName("B05: vorkommenZaehlen – Gesamtgrösse stimmt")
        void b05_gesamtgroesse() {
            List<String> liste = List.of("a", "b", "a", "c");
            Multiset<String> ms = guava.vorkommenZaehlen(liste);
            assertEquals(4, ms.size());
        }

        // --- B06: verbinden ---

        @Test
        @DisplayName("B06: verbinden – Komma-Trenner")
        void b06_komma() {
            List<String> items = List.of("Apfel", "Banane", "Kirsche");
            assertEquals("Apfel, Banane, Kirsche", guava.verbinden(", ", items));
        }

        @Test
        @DisplayName("B06: verbinden – null-Werte werden übersprungen")
        void b06_nullWerte() {
            List<String> items = Arrays.asList("A", null, "B", null, "C");
            assertEquals("A | B | C", guava.verbinden(" | ", items));
        }

        @Test
        @DisplayName("B06: verbinden – einzelnes Element")
        void b06_einzeln() {
            assertEquals("solo", guava.verbinden(", ", List.of("solo")));
        }

        // --- B07: trennen ---

        @Test
        @DisplayName("B07: trennen – CSV mit Leerzeichen bereinigen")
        void b07_csv() {
            List<String> erwartet = List.of("Java", "Python", "Go");
            assertEquals(erwartet, guava.trennen("  Java,  Python ,  Go  ,  ", ","));
        }

        @Test
        @DisplayName("B07: trennen – leere Teile werden ignoriert")
        void b07_leereTeile() {
            List<String> erwartet = List.of("a", "b", "c");
            assertEquals(erwartet, guava.trennen("a;;b;c;;", ";"));
        }

        @Test
        @DisplayName("B07: trennen – einzelner Wert")
        void b07_einzeln() {
            assertEquals(List.of("Java"), guava.trennen("Java", ","));
        }

        // --- B08: biMapSchluesselFuerWert ---

        @Test
        @DisplayName("B08: biMapSchluesselFuerWert – Hauptstadt → Land")
        void b08_vorhanden() {
            Map<String, String> map = Map.of(
                    "Schweiz", "Bern",
                    "Deutschland", "Berlin",
                    "Frankreich", "Paris"
            );
            assertEquals("Schweiz",     guava.biMapSchluesselFuerWert(map, "Bern"));
            assertEquals("Deutschland", guava.biMapSchluesselFuerWert(map, "Berlin"));
            assertEquals("Frankreich",  guava.biMapSchluesselFuerWert(map, "Paris"));
        }

        @Test
        @DisplayName("B08: biMapSchluesselFuerWert – nicht vorhandener Wert → null")
        void b08_nichtVorhanden() {
            Map<String, String> map = Map.of("Schweiz", "Bern");
            assertNull(guava.biMapSchluesselFuerWert(map, "Wien"));
        }
    }


    // ============================================================
    //  ABSCHNITT C – Jackson (JSON)
    // ============================================================

    @Nested
    @DisplayName("C – Jackson (JSON)")
    class JacksonTest {

        private Lektion20_Aufgaben.JsonUtil json;

        @BeforeEach
        void setUp() {
            json = new Lektion20_Aufgaben.JsonUtil();
        }

        // --- C01: zuJson ---

        @Test
        @DisplayName("C01: zuJson – enthält alle Felder")
        void c01_felder() throws Exception {
            Lektion20_Aufgaben.Person p = new Lektion20_Aufgaben.Person("Anna", 28, "anna@x.com");
            String j = json.zuJson(p);
            assertTrue(j.contains("Anna"),    "JSON soll Name enthalten");
            assertTrue(j.contains("28"),      "JSON soll Alter enthalten");
            assertTrue(j.contains("anna@x.com"), "JSON soll Email enthalten");
        }

        @Test
        @DisplayName("C01: zuJson – ist valider JSON")
        void c01_validJson() throws Exception {
            Lektion20_Aufgaben.Person p = new Lektion20_Aufgaben.Person("Bob", 35, "bob@x.com");
            String j = json.zuJson(p);
            assertTrue(j.startsWith("{"), "JSON soll mit { beginnen");
            assertTrue(j.endsWith("}"),   "JSON soll mit } enden");
        }

        // --- C02: personAusJson ---

        @Test
        @DisplayName("C02: personAusJson – korrekte Felder")
        void c02_felder() throws Exception {
            String j = "{\"name\":\"Clara\",\"alter\":22,\"email\":\"clara@x.com\"}";
            Lektion20_Aufgaben.Person p = json.personAusJson(j);
            assertEquals("Clara",      p.name);
            assertEquals(22,           p.alter);
            assertEquals("clara@x.com", p.email);
        }

        @Test
        @DisplayName("C02: personAusJson – Roundtrip (serialize + deserialize)")
        void c02_roundtrip() throws Exception {
            Lektion20_Aufgaben.Person original = new Lektion20_Aufgaben.Person("David", 45, "david@x.com");
            String j = json.zuJson(original);
            Lektion20_Aufgaben.Person gelesen = json.personAusJson(j);
            assertEquals(original, gelesen, "Roundtrip soll dasselbe Objekt ergeben");
        }

        // --- C03: personListeAusJson ---

        @Test
        @DisplayName("C03: personListeAusJson – Liste mit 2 Personen")
        void c03_zweiPersonen() throws Exception {
            String j = "[{\"name\":\"Anna\",\"alter\":28,\"email\":\"a@x.com\"},"
                     + " {\"name\":\"Bob\",\"alter\":35,\"email\":\"b@x.com\"}]";
            List<Lektion20_Aufgaben.Person> liste = json.personListeAusJson(j);
            assertEquals(2, liste.size());
            assertEquals("Anna", liste.get(0).name);
            assertEquals("Bob",  liste.get(1).name);
        }

        @Test
        @DisplayName("C03: personListeAusJson – leere Liste")
        void c03_leereListe() throws Exception {
            List<Lektion20_Aufgaben.Person> liste = json.personListeAusJson("[]");
            assertNotNull(liste);
            assertTrue(liste.isEmpty());
        }

        // --- C04: jsonFeldLesen ---

        @Test
        @DisplayName("C04: jsonFeldLesen – Name lesen")
        void c04_name() throws Exception {
            String j = "{\"name\":\"Eva\",\"alter\":30,\"email\":\"eva@x.com\"}";
            assertEquals("Eva", json.jsonFeldLesen(j, "name"));
        }

        @Test
        @DisplayName("C04: jsonFeldLesen – Alter lesen (als Text)")
        void c04_alter() throws Exception {
            String j = "{\"name\":\"Eva\",\"alter\":30,\"email\":\"eva@x.com\"}";
            assertEquals("30", json.jsonFeldLesen(j, "alter"));
        }

        @Test
        @DisplayName("C04: jsonFeldLesen – Email lesen")
        void c04_email() throws Exception {
            String j = "{\"name\":\"Eva\",\"alter\":30,\"email\":\"eva@x.com\"}";
            assertEquals("eva@x.com", json.jsonFeldLesen(j, "email"));
        }

        // --- C05: personenNachAlterFiltern ---

        @Test
        @DisplayName("C05: personenNachAlterFiltern – Personen >= 25 Jahre")
        void c05_filter25() throws Exception {
            String j = "[{\"name\":\"Anna\",\"alter\":28,\"email\":\"a@x.com\"},"
                     + " {\"name\":\"Bob\",\"alter\":35,\"email\":\"b@x.com\"},"
                     + " {\"name\":\"Clara\",\"alter\":22,\"email\":\"c@x.com\"}]";
            List<Lektion20_Aufgaben.Person> gefiltert = json.personenNachAlterFiltern(j, 25);
            assertEquals(2, gefiltert.size());
            assertTrue(gefiltert.stream().allMatch(p -> p.alter >= 25));
        }

        @Test
        @DisplayName("C05: personenNachAlterFiltern – alle herausgefiltert")
        void c05_alleHerausgefiltert() throws Exception {
            String j = "[{\"name\":\"Anna\",\"alter\":20,\"email\":\"a@x.com\"},"
                     + " {\"name\":\"Bob\",\"alter\":18,\"email\":\"b@x.com\"}]";
            List<Lektion20_Aufgaben.Person> gefiltert = json.personenNachAlterFiltern(j, 30);
            assertTrue(gefiltert.isEmpty());
        }

        @Test
        @DisplayName("C05: personenNachAlterFiltern – alle beibehalten")
        void c05_alleBeibehalten() throws Exception {
            String j = "[{\"name\":\"Anna\",\"alter\":28,\"email\":\"a@x.com\"},"
                     + " {\"name\":\"Bob\",\"alter\":35,\"email\":\"b@x.com\"}]";
            List<Lektion20_Aufgaben.Person> gefiltert = json.personenNachAlterFiltern(j, 18);
            assertEquals(2, gefiltert.size());
        }
    }


    // ============================================================
    //  ABSCHNITT D – Apache Commons Math
    // ============================================================

    @Nested
    @DisplayName("D – Apache Commons Math")
    class MathTest {

        private static final double DELTA = 1e-9;
        private Lektion20_Aufgaben.MathUtil math;

        @BeforeEach
        void setUp() {
            math = new Lektion20_Aufgaben.MathUtil();
        }

        // Testdatensatz: {2, 4, 4, 4, 5, 5, 7, 9}
        // Mittelwert = 5.0
        // Varianz = 4.0
        // Standardabweichung = 2.0
        private static final double[] DATENSATZ = {2.0, 4.0, 4.0, 4.0, 5.0, 5.0, 7.0, 9.0};

        // --- D01: mittelwert ---

        @Test
        @DisplayName("D01: mittelwert – klassischer Datensatz → 5.0")
        void d01_klassisch() {
            assertEquals(5.0, math.mittelwert(DATENSATZ), DELTA);
        }

        @Test
        @DisplayName("D01: mittelwert – gleiche Werte → Wert selbst")
        void d01_gleicheWerte() {
            assertEquals(3.0, math.mittelwert(new double[]{3.0, 3.0, 3.0}), DELTA);
        }

        @Test
        @DisplayName("D01: mittelwert – einzelner Wert")
        void d01_einzeln() {
            assertEquals(7.5, math.mittelwert(new double[]{7.5}), DELTA);
        }

        @ParameterizedTest(name = "mittelwert([{0}, {1}, {2}]) = {3}")
        @CsvSource({
                "1.0, 2.0, 3.0, 2.0",
                "0.0, 0.0, 0.0, 0.0",
                "10.0, 20.0, 30.0, 20.0"
        })
        @DisplayName("D01: mittelwert – @ParameterizedTest")
        void d01_parametrisiert(double a, double b, double c, double erwartet) {
            assertEquals(erwartet, math.mittelwert(new double[]{a, b, c}), DELTA);
        }

        // --- D02: standardabweichung ---

        @Test
        @DisplayName("D02: standardabweichung – Datensatz → 2.0")
        void d02_klassisch() {
            assertEquals(2.0, math.standardabweichung(DATENSATZ), DELTA);
        }

        @Test
        @DisplayName("D02: standardabweichung – alle gleich → 0.0")
        void d02_gleicheWerte() {
            assertEquals(0.0, math.standardabweichung(new double[]{5.0, 5.0, 5.0}), DELTA);
        }

        // --- D03: median ---

        @Test
        @DisplayName("D03: median – ungerade Anzahl → mittlerer Wert")
        void d03_ungerade() {
            assertEquals(3.0, math.median(new double[]{1.0, 2.0, 3.0, 4.0, 5.0}), DELTA);
        }

        @Test
        @DisplayName("D03: median – gerade Anzahl → Durchschnitt der zwei mittleren")
        void d03_gerade() {
            assertEquals(2.5, math.median(new double[]{1.0, 2.0, 3.0, 4.0}), DELTA);
        }

        @Test
        @DisplayName("D03: median – einzelner Wert")
        void d03_einzeln() {
            assertEquals(42.0, math.median(new double[]{42.0}), DELTA);
        }

        // --- D04: varianz ---

        @Test
        @DisplayName("D04: varianz – Datensatz → 4.0")
        void d04_klassisch() {
            assertEquals(4.0, math.varianz(DATENSATZ), DELTA);
        }

        @Test
        @DisplayName("D04: varianz – alle gleich → 0.0")
        void d04_gleicheWerte() {
            assertEquals(0.0, math.varianz(new double[]{7.0, 7.0, 7.0}), DELTA);
        }

        // --- D05: maximum ---

        @Test
        @DisplayName("D05: maximum – normaler Datensatz")
        void d05_normal() {
            assertEquals(9.0, math.maximum(DATENSATZ), DELTA);
        }

        @Test
        @DisplayName("D05: maximum – einzelner Wert")
        void d05_einzeln() {
            assertEquals(42.0, math.maximum(new double[]{42.0}), DELTA);
        }

        @Test
        @DisplayName("D05: maximum – negative Werte")
        void d05_negativ() {
            assertEquals(-1.0, math.maximum(new double[]{-5.0, -3.0, -1.0, -4.0}), DELTA);
        }

        // --- D06: minimum ---

        @Test
        @DisplayName("D06: minimum – normaler Datensatz")
        void d06_normal() {
            assertEquals(2.0, math.minimum(DATENSATZ), DELTA);
        }

        @Test
        @DisplayName("D06: minimum – einzelner Wert")
        void d06_einzeln() {
            assertEquals(-7.0, math.minimum(new double[]{-7.0}), DELTA);
        }

        @Test
        @DisplayName("D06: minimum – alle gleich")
        void d06_gleicheWerte() {
            assertEquals(5.0, math.minimum(new double[]{5.0, 5.0, 5.0}), DELTA);
        }

        // --- Kombinierter Test: alle Kennzahlen ---

        @Test
        @DisplayName("D – Alle Kennzahlen zusammen (assertAll)")
        void d_alleKennzahlen() {
            double[] d = {1.0, 2.0, 3.0, 4.0, 5.0};
            assertAll("Statistische Kennzahlen",
                    () -> assertEquals(3.0,  math.mittelwert(d),          DELTA),
                    () -> assertEquals(3.0,  math.median(d),               DELTA),
                    () -> assertEquals(2.0,  math.varianz(d),              0.001),
                    () -> assertEquals(1.0,  math.minimum(d),              DELTA),
                    () -> assertEquals(5.0,  math.maximum(d),              DELTA)
            );
        }
    }


    // ============================================================
    //  ABSCHNITT E – Apache Commons IO
    // ============================================================

    @Nested
    @DisplayName("E – Apache Commons IO")
    class IoTest {

        private Lektion20_Aufgaben.IoUtil io;

        @BeforeEach
        void setUp() {
            io = new Lektion20_Aufgaben.IoUtil();
        }

        // --- E01: stringZuInputStream ---

        @Test
        @DisplayName("E01: stringZuInputStream – gibt nicht-null InputStream zurück")
        void e01_nichtNull() {
            InputStream is = io.stringZuInputStream("Hallo");
            assertNotNull(is);
        }

        @Test
        @DisplayName("E01: stringZuInputStream – Inhalt lesbar")
        void e01_inhaltLesbar() throws Exception {
            String text = "Hallo Welt!";
            InputStream is = io.stringZuInputStream(text);
            String gelesen = new String(is.readAllBytes(), StandardCharsets.UTF_8);
            assertEquals(text, gelesen);
        }

        // --- E02: inputStreamZuString ---

        @Test
        @DisplayName("E02: inputStreamZuString – normaler Text")
        void e02_normal() throws Exception {
            String erwartet = "Hallo aus dem Stream!";
            InputStream is = new ByteArrayInputStream(erwartet.getBytes(StandardCharsets.UTF_8));
            assertEquals(erwartet, io.inputStreamZuString(is));
        }

        @Test
        @DisplayName("E02: inputStreamZuString – leerer Stream")
        void e02_leer() throws Exception {
            InputStream is = new ByteArrayInputStream(new byte[0]);
            assertEquals("", io.inputStreamZuString(is));
        }

        @Test
        @DisplayName("E02: inputStreamZuString – Roundtrip mit E01")
        void e02_roundtrip() throws Exception {
            String original = "Das ist ein Roundtrip-Test!";
            InputStream is = io.stringZuInputStream(original);
            assertEquals(original, io.inputStreamZuString(is));
        }

        // --- E03: zeilenZaehlen ---

        @Test
        @DisplayName("E03: zeilenZaehlen – drei Zeilen")
        void e03_dreiZeilen() throws Exception {
            String text = "Zeile1\nZeile2\nZeile3";
            assertEquals(3, io.zeilenZaehlen(text));
        }

        @Test
        @DisplayName("E03: zeilenZaehlen – einzelne Zeile (kein \\n)")
        void e03_eineZeile() throws Exception {
            assertEquals(1, io.zeilenZaehlen("Nur eine Zeile"));
        }

        @Test
        @DisplayName("E03: zeilenZaehlen – leerer String → 0 Zeilen")
        void e03_leer() throws Exception {
            assertEquals(0, io.zeilenZaehlen(""));
        }

        @Test
        @DisplayName("E03: zeilenZaehlen – fünf Zeilen")
        void e03_fuenfZeilen() throws Exception {
            String text = "A\nB\nC\nD\nE";
            assertEquals(5, io.zeilenZaehlen(text));
        }

        // --- E04: kopiieren ---

        @Test
        @DisplayName("E04: kopiieren – Inhalt korrekt kopiert")
        void e04_inhalt() throws Exception {
            String quellText = "Quellinhalt zum Kopieren";
            InputStream quelle = new ByteArrayInputStream(quellText.getBytes(StandardCharsets.UTF_8));
            ByteArrayOutputStream ziel = new ByteArrayOutputStream();
            io.kopiieren(quelle, ziel);
            assertEquals(quellText, ziel.toString(StandardCharsets.UTF_8));
        }

        @Test
        @DisplayName("E04: kopiieren – gibt Anzahl Bytes zurück")
        void e04_byteAnzahl() throws Exception {
            byte[] data = "Hallo".getBytes(StandardCharsets.UTF_8);
            InputStream quelle = new ByteArrayInputStream(data);
            ByteArrayOutputStream ziel = new ByteArrayOutputStream();
            long anzahl = io.kopiieren(quelle, ziel);
            assertEquals(data.length, anzahl);
        }

        @Test
        @DisplayName("E04: kopiieren – leerer Stream → 0 Bytes")
        void e04_leer() throws Exception {
            InputStream quelle = new ByteArrayInputStream(new byte[0]);
            ByteArrayOutputStream ziel = new ByteArrayOutputStream();
            long anzahl = io.kopiieren(quelle, ziel);
            assertEquals(0, anzahl);
        }
    }
}

