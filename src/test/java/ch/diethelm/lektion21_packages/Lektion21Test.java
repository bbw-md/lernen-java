package ch.diethelm.lektion21_packages;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * ============================================================
 *  LEKTION 21 – Tests für Java Packages (Built-in Packages)
 * ============================================================
 *
 *  Diese Tests prüfen deine Implementierungen in Lektion21_Aufgaben.java.
 *
 *  Ablauf:
 *  1. Führe die Tests aus → alle schlagen FEHL (UnsupportedOperationException)
 *  2. Implementiere eine Methode in Lektion21_Aufgaben.java
 *  3. Führe die Tests erneut aus → der entsprechende Test wird GRÜN
 *  4. Wiederhole für alle Aufgaben
 *
 *  Ziel: Alle 33 Testmethoden sind GRÜN ✅
 *  (A: 8, B: 8, C: 5, D: 3, E: 5, F: 4 Aufgaben)
 */
@DisplayName("📦 Lektion 21 – Java Packages")
class Lektion21Test {

    // Toleranz für Fliesskomma-Vergleiche
    private static final double DELTA = 1e-9;

    // ============================================================
    //  ABSCHNITT A – java.lang: Math & Wrapper-Klassen
    // ============================================================

    @Nested
    @DisplayName("A – java.lang: Math & Wrapper-Klassen")
    class LangTest {

        private Lektion21_Aufgaben.LangOperationen lang;

        @BeforeEach
        void setUp() {
            lang = new Lektion21_Aufgaben.LangOperationen();
        }

        // --- A01: kreisFlaeche ---

        @Test
        @DisplayName("A01: kreisFlaeche – Radius 1 → PI")
        void a01_radius1() {
            assertEquals(Math.PI, lang.kreisFlaeche(1.0), DELTA);
        }

        @Test
        @DisplayName("A01: kreisFlaeche – Radius 5 → 78.539...")
        void a01_radius5() {
            assertEquals(Math.PI * 25, lang.kreisFlaeche(5.0), DELTA);
        }

        @Test
        @DisplayName("A01: kreisFlaeche – Radius 0 → 0.0")
        void a01_radius0() {
            assertEquals(0.0, lang.kreisFlaeche(0.0), DELTA);
        }

        @ParameterizedTest(name = "kreisFlaeche({0}) = PI * {0} * {0}")
        @ValueSource(doubles = {1.0, 2.0, 3.5, 10.0})
        @DisplayName("A01: kreisFlaeche – parametrisiert")
        void a01_parametrisiert(double r) {
            assertEquals(Math.PI * r * r, lang.kreisFlaeche(r), DELTA);
        }

        // --- A02: absoluterWert ---

        @Test
        @DisplayName("A02: absoluterWert – negativer Wert → positiv")
        void a02_negativ() {
            assertEquals(42.0, lang.absoluterWert(-42.0), DELTA);
        }

        @Test
        @DisplayName("A02: absoluterWert – positiver Wert → unverändert")
        void a02_positiv() {
            assertEquals(3.14, lang.absoluterWert(3.14), DELTA);
        }

        @Test
        @DisplayName("A02: absoluterWert – null → 0.0")
        void a02_null() {
            assertEquals(0.0, lang.absoluterWert(0.0), DELTA);
        }

        @ParameterizedTest(name = "absoluterWert({0}) = {1}")
        @CsvSource({
                "-100.0, 100.0",
                "0.001,  0.001",
                "-0.001, 0.001",
                "999.9,  999.9"
        })
        @DisplayName("A02: absoluterWert – verschiedene Fälle")
        void a02_verschiedeneFaelle(double eingabe, double erwartet) {
            assertEquals(erwartet, lang.absoluterWert(eingabe), DELTA);
        }

        // --- A03: potenz ---

        @Test
        @DisplayName("A03: potenz – 2^10 = 1024")
        void a03_zweihoch10() {
            assertEquals(1024.0, lang.potenz(2.0, 10.0), DELTA);
        }

        @Test
        @DisplayName("A03: potenz – 3^3 = 27")
        void a03_dreihoch3() {
            assertEquals(27.0, lang.potenz(3.0, 3.0), DELTA);
        }

        @Test
        @DisplayName("A03: potenz – x^0 = 1")
        void a03_hoch0() {
            assertEquals(1.0, lang.potenz(42.0, 0.0), DELTA);
        }

        @Test
        @DisplayName("A03: potenz – 4^0.5 = 2 (Quadratwurzel)")
        void a03_halberExp() {
            assertEquals(2.0, lang.potenz(4.0, 0.5), DELTA);
        }

        // --- A04: wurzel ---

        @Test
        @DisplayName("A04: wurzel – sqrt(9) = 3")
        void a04_neun() {
            assertEquals(3.0, lang.wurzel(9.0), DELTA);
        }

        @Test
        @DisplayName("A04: wurzel – sqrt(2) ≈ 1.4142")
        void a04_zwei() {
            assertEquals(Math.sqrt(2.0), lang.wurzel(2.0), DELTA);
        }

        @Test
        @DisplayName("A04: wurzel – sqrt(0) = 0")
        void a04_null() {
            assertEquals(0.0, lang.wurzel(0.0), DELTA);
        }

        @Test
        @DisplayName("A04: wurzel – sqrt(100) = 10")
        void a04_hundert() {
            assertEquals(10.0, lang.wurzel(100.0), DELTA);
        }

        // --- A05: runden ---

        @Test
        @DisplayName("A05: runden – 3.5 → 4 (aufrunden)")
        void a05_dreiKommaFuenf() {
            assertEquals(4L, lang.runden(3.5));
        }

        @Test
        @DisplayName("A05: runden – 3.4 → 3 (abrunden)")
        void a05_dreiKommaVier() {
            assertEquals(3L, lang.runden(3.4));
        }

        @Test
        @DisplayName("A05: runden – 2.9 → 3")
        void a05_zweiKommaNeun() {
            assertEquals(3L, lang.runden(2.9));
        }

        @Test
        @DisplayName("A05: runden – -0.5 → 0 (Math.round Sonderfall)")
        void a05_minusHalb() {
            assertEquals(0L, lang.runden(-0.5));
        }

        // --- A06: intZuBinaer ---

        @Test
        @DisplayName("A06: intZuBinaer – 1 → '1'")
        void a06_eins() {
            assertEquals("1", lang.intZuBinaer(1));
        }

        @Test
        @DisplayName("A06: intZuBinaer – 2 → '10'")
        void a06_zwei() {
            assertEquals("10", lang.intZuBinaer(2));
        }

        @Test
        @DisplayName("A06: intZuBinaer – 42 → '101010'")
        void a06_zweiundzwanzig() {
            assertEquals("101010", lang.intZuBinaer(42));
        }

        @Test
        @DisplayName("A06: intZuBinaer – 255 → '11111111'")
        void a06_zweifuenfFuenf() {
            assertEquals("11111111", lang.intZuBinaer(255));
        }

        @ParameterizedTest(name = "intZuBinaer({0}) = \"{1}\"")
        @CsvSource({
                "0,   0",
                "1,   1",
                "8,   1000",
                "16,  10000",
                "100, 1100100"
        })
        @DisplayName("A06: intZuBinaer – verschiedene Werte")
        void a06_varianten(int eingabe, String erwartet) {
            assertEquals(erwartet, lang.intZuBinaer(eingabe));
        }

        // --- A07: intZuHex ---

        @Test
        @DisplayName("A07: intZuHex – 0 → '0'")
        void a07_null() {
            assertEquals("0", lang.intZuHex(0));
        }

        @Test
        @DisplayName("A07: intZuHex – 15 → 'f'")
        void a07_fuenfzehn() {
            assertEquals("f", lang.intZuHex(15));
        }

        @Test
        @DisplayName("A07: intZuHex – 255 → 'ff'")
        void a07_zweifuenfFuenf() {
            assertEquals("ff", lang.intZuHex(255));
        }

        @Test
        @DisplayName("A07: intZuHex – 256 → '100'")
        void a07_256() {
            assertEquals("100", lang.intZuHex(256));
        }

        @ParameterizedTest(name = "intZuHex({0}) = \"{1}\"")
        @CsvSource({
                "10,   a",
                "16,   10",
                "256,  100",
                "4096, 1000"
        })
        @DisplayName("A07: intZuHex – verschiedene Werte")
        void a07_varianten(int eingabe, String erwartet) {
            assertEquals(erwartet, lang.intZuHex(eingabe));
        }

        // --- A08: stringAufbauen ---

        @Test
        @DisplayName("A08: stringAufbauen – drei Elemente mit Komma")
        void a08_dreiElemente() {
            assertEquals("Java, Python, Go",
                    lang.stringAufbauen(new String[]{"Java", "Python", "Go"}, ", "));
        }

        @Test
        @DisplayName("A08: stringAufbauen – zwei Elemente mit Leerzeichen")
        void a08_zweiElemente() {
            assertEquals("Hallo Welt",
                    lang.stringAufbauen(new String[]{"Hallo", "Welt"}, " "));
        }

        @Test
        @DisplayName("A08: stringAufbauen – einzelnes Element, kein Trenner am Ende")
        void a08_einElement() {
            assertEquals("Einzeln",
                    lang.stringAufbauen(new String[]{"Einzeln"}, ";"));
        }

        @Test
        @DisplayName("A08: stringAufbauen – leeres Array → leerer String")
        void a08_leeresArray() {
            assertEquals("",
                    lang.stringAufbauen(new String[]{}, ", "));
        }

        @Test
        @DisplayName("A08: stringAufbauen – kein Trenner am Ende!")
        void a08_keinTrennerAmEnde() {
            String result = lang.stringAufbauen(new String[]{"A", "B", "C"}, "-");
            assertFalse(result.endsWith("-"),
                    "Der String darf NICHT mit dem Trenner enden! Ergebnis: " + result);
            assertEquals("A-B-C", result);
        }
    }


    // ============================================================
    //  ABSCHNITT B – java.util: Collections & Optional
    // ============================================================

    @Nested
    @DisplayName("B – java.util: Collections & Optional")
    class UtilTest {

        private Lektion21_Aufgaben.UtilOperationen util;

        @BeforeEach
        void setUp() {
            util = new Lektion21_Aufgaben.UtilOperationen();
        }

        // --- B01: listeSortiert ---

        @Test
        @DisplayName("B01: listeSortiert – unsortierte Liste → sortiert")
        void b01_normal() {
            List<Integer> input = Arrays.asList(5, 3, 8, 1, 9, 2, 7, 4, 6);
            List<Integer> erwartet = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
            assertEquals(erwartet, util.listeSortiert(input));
        }

        @Test
        @DisplayName("B01: listeSortiert – bereits sortiert → bleibt sortiert")
        void b01_bereitsGeordnet() {
            List<Integer> input = Arrays.asList(1, 2, 3, 4, 5);
            assertEquals(input, util.listeSortiert(input));
        }

        @Test
        @DisplayName("B01: listeSortiert – Original wird NICHT verändert")
        void b01_originalUnveraendert() {
            List<Integer> original = new ArrayList<>(Arrays.asList(5, 3, 1, 4, 2));
            List<Integer> kopie = new ArrayList<>(original);
            util.listeSortiert(original);
            assertEquals(kopie, original, "Das Original darf nicht verändert werden!");
        }

        @Test
        @DisplayName("B01: listeSortiert – leere Liste → leere Liste")
        void b01_leer() {
            assertEquals(Collections.emptyList(), util.listeSortiert(Collections.emptyList()));
        }

        // --- B02: listenMaximum ---

        @Test
        @DisplayName("B02: listenMaximum – normaler Datensatz")
        void b02_normal() {
            assertEquals(9, util.listenMaximum(Arrays.asList(5, 3, 8, 1, 9, 2)));
        }

        @Test
        @DisplayName("B02: listenMaximum – einzelnes Element")
        void b02_einzeln() {
            assertEquals(42, util.listenMaximum(Collections.singletonList(42)));
        }

        @Test
        @DisplayName("B02: listenMaximum – negative Zahlen")
        void b02_negativ() {
            assertEquals(-2, util.listenMaximum(Arrays.asList(-5, -2, -8, -3)));
        }

        // --- B03: listenMinimum ---

        @Test
        @DisplayName("B03: listenMinimum – normaler Datensatz")
        void b03_normal() {
            assertEquals(1, util.listenMinimum(Arrays.asList(5, 3, 8, 1, 9, 2)));
        }

        @Test
        @DisplayName("B03: listenMinimum – einzelnes Element")
        void b03_einzeln() {
            assertEquals(42, util.listenMinimum(Collections.singletonList(42)));
        }

        @Test
        @DisplayName("B03: listenMinimum – negative Zahlen")
        void b03_negativ() {
            assertEquals(-8, util.listenMinimum(Arrays.asList(-5, -2, -8, -3)));
        }

        // --- B04: elementHaeufigkeit ---

        @Test
        @DisplayName("B04: elementHaeufigkeit – Java 3x vorhanden")
        void b04_dreimal() {
            List<String> liste = Arrays.asList("Java", "Python", "Java", "Go", "Java");
            assertEquals(3, util.elementHaeufigkeit(liste, "Java"));
        }

        @Test
        @DisplayName("B04: elementHaeufigkeit – Python 1x vorhanden")
        void b04_einmal() {
            List<String> liste = Arrays.asList("Java", "Python", "Java", "Go", "Java");
            assertEquals(1, util.elementHaeufigkeit(liste, "Python"));
        }

        @Test
        @DisplayName("B04: elementHaeufigkeit – C++ 0x (nicht vorhanden)")
        void b04_nichtVorhanden() {
            List<String> liste = Arrays.asList("Java", "Python", "Java");
            assertEquals(0, util.elementHaeufigkeit(liste, "C++"));
        }

        @Test
        @DisplayName("B04: elementHaeufigkeit – leere Liste → 0")
        void b04_leereList() {
            assertEquals(0, util.elementHaeufigkeit(Collections.emptyList(), "Java"));
        }

        // --- B05: arrayKopieren ---

        @Test
        @DisplayName("B05: arrayKopieren – kleiner als Original → abgeschnitten")
        void b05_kleiner() {
            assertArrayEquals(new int[]{1, 2, 3},
                    util.arrayKopieren(new int[]{1, 2, 3, 4, 5}, 3));
        }

        @Test
        @DisplayName("B05: arrayKopieren – gleiche Grösse → identische Kopie")
        void b05_gleich() {
            assertArrayEquals(new int[]{1, 2, 3, 4, 5},
                    util.arrayKopieren(new int[]{1, 2, 3, 4, 5}, 5));
        }

        @Test
        @DisplayName("B05: arrayKopieren – grösser als Original → mit 0 aufgefüllt")
        void b05_groesser() {
            assertArrayEquals(new int[]{1, 2, 3, 0, 0, 0},
                    util.arrayKopieren(new int[]{1, 2, 3}, 6));
        }

        // --- B06: arrayAbschnitt ---

        @Test
        @DisplayName("B06: arrayAbschnitt – Mitte herausschneiden")
        void b06_mitte() {
            assertArrayEquals(new int[]{20, 30, 40},
                    util.arrayAbschnitt(new int[]{10, 20, 30, 40, 50}, 1, 4));
        }

        @Test
        @DisplayName("B06: arrayAbschnitt – von Anfang")
        void b06_anfang() {
            assertArrayEquals(new int[]{10, 20},
                    util.arrayAbschnitt(new int[]{10, 20, 30, 40, 50}, 0, 2));
        }

        @Test
        @DisplayName("B06: arrayAbschnitt – bis Ende")
        void b06_ende() {
            assertArrayEquals(new int[]{30, 40, 50},
                    util.arrayAbschnitt(new int[]{10, 20, 30, 40, 50}, 2, 5));
        }

        // --- B07: optionalesElement ---

        @Test
        @DisplayName("B07: optionalesElement – vorhandener Wert zurückgeben")
        void b07_vorhanden() {
            assertEquals("Java", util.optionalesElement("Java", "LEER"));
        }

        @Test
        @DisplayName("B07: optionalesElement – null → Standardwert")
        void b07_null() {
            assertEquals("LEER", util.optionalesElement(null, "LEER"));
        }

        @Test
        @DisplayName("B07: optionalesElement – leerer String ist KEIN null → zurückgeben")
        void b07_leerString() {
            assertEquals("", util.optionalesElement("", "STANDARD"));
        }

        // --- B08: optionalTransformieren ---

        @Test
        @DisplayName("B08: optionalTransformieren – String → Grossbuchstaben")
        void b08_vorhanden() {
            assertEquals("JAVA", util.optionalTransformieren("java"));
        }

        @Test
        @DisplayName("B08: optionalTransformieren – null → '(LEER)'")
        void b08_null() {
            assertEquals("(LEER)", util.optionalTransformieren(null));
        }

        @Test
        @DisplayName("B08: optionalTransformieren – leerer String → '(LEER)'")
        void b08_leer() {
            assertEquals("(LEER)", util.optionalTransformieren(""));
        }

        @Test
        @DisplayName("B08: optionalTransformieren – nur Leerzeichen → '(LEER)'")
        void b08_leerzeichen() {
            assertEquals("(LEER)", util.optionalTransformieren("   "));
        }

        @Test
        @DisplayName("B08: optionalTransformieren – gemischter String → alles gross")
        void b08_gemischt() {
            assertEquals("HALLO WELT", util.optionalTransformieren("hallo welt"));
        }
    }


    // ============================================================
    //  ABSCHNITT C – java.math: BigDecimal & BigInteger
    // ============================================================

    @Nested
    @DisplayName("C – java.math: BigDecimal & BigInteger")
    class MathTest {

        private Lektion21_Aufgaben.MathOperationen math;

        @BeforeEach
        void setUp() {
            math = new Lektion21_Aufgaben.MathOperationen();
        }

        // --- C01: addieren ---

        @Test
        @DisplayName("C01: addieren – 0.1 + 0.2 = 0.3 (exakt!)")
        void c01_floating() {
            BigDecimal ergebnis = math.addieren("0.1", "0.2");
            assertEquals(0, ergebnis.compareTo(new BigDecimal("0.3")),
                    "0.1 + 0.2 soll exakt 0.3 ergeben (kein Floating-Point-Fehler!)");
        }

        @Test
        @DisplayName("C01: addieren – 10.50 + 4.25 = 14.75")
        void c01_normal() {
            BigDecimal ergebnis = math.addieren("10.50", "4.25");
            assertEquals(0, ergebnis.compareTo(new BigDecimal("14.75")));
        }

        @Test
        @DisplayName("C01: addieren – negative Zahl")
        void c01_negativ() {
            BigDecimal ergebnis = math.addieren("-5.00", "3.00");
            assertEquals(0, ergebnis.compareTo(new BigDecimal("-2.00")));
        }

        @Test
        @DisplayName("C01: addieren – grosse Zahlen")
        void c01_grosseZahlen() {
            BigDecimal ergebnis = math.addieren("999999999.99", "0.01");
            assertEquals(0, ergebnis.compareTo(new BigDecimal("1000000000.00")));
        }

        // --- C02: multiplizieren ---

        @Test
        @DisplayName("C02: multiplizieren – 2.5 × 4.0 = 10.00")
        void c02_normal() {
            BigDecimal ergebnis = math.multiplizieren("2.5", "4.0");
            assertEquals(0, ergebnis.compareTo(new BigDecimal("10.00")));
        }

        @Test
        @DisplayName("C02: multiplizieren – 1.1 × 1.1 = 1.21")
        void c02_kommaStellen() {
            BigDecimal ergebnis = math.multiplizieren("1.1", "1.1");
            assertEquals(0, ergebnis.compareTo(new BigDecimal("1.21")));
        }

        @Test
        @DisplayName("C02: multiplizieren – 0.1 × 0.1 = 0.01 (exakt!)")
        void c02_floating() {
            BigDecimal ergebnis = math.multiplizieren("0.1", "0.1");
            assertEquals(0, ergebnis.compareTo(new BigDecimal("0.01")));
        }

        // --- C03: dividieren ---

        @Test
        @DisplayName("C03: dividieren – 10 ÷ 3 auf 4 Stellen = 3.3333")
        void c03_dreiDrittel() {
            BigDecimal ergebnis = math.dividieren("10", "3", 4);
            assertEquals(new BigDecimal("3.3333"), ergebnis);
        }

        @Test
        @DisplayName("C03: dividieren – 1 ÷ 3 auf 2 Stellen = 0.33")
        void c03_einDrittel() {
            BigDecimal ergebnis = math.dividieren("1", "3", 2);
            assertEquals(new BigDecimal("0.33"), ergebnis);
        }

        @Test
        @DisplayName("C03: dividieren – 7 ÷ 2 auf 1 Stelle = 3.5")
        void c03_halb() {
            BigDecimal ergebnis = math.dividieren("7", "2", 1);
            assertEquals(new BigDecimal("3.5"), ergebnis);
        }

        @Test
        @DisplayName("C03: dividieren – kaufmännische Rundung HALF_UP (2.675 auf 2 Stellen = 2.68)")
        void c03_rundung() {
            // 2.675 ÷ 1 = 2.675 → auf 2 Stellen HALF_UP = 2.68
            BigDecimal ergebnis = math.dividieren("2675", "1000", 2);
            assertEquals(new BigDecimal("2.68"), ergebnis);
        }

        // --- C04: istGroesser ---

        @Test
        @DisplayName("C04: istGroesser – 10.5 > 10.4 → true")
        void c04_groesser() {
            assertTrue(math.istGroesser("10.5", "10.4"));
        }

        @Test
        @DisplayName("C04: istGroesser – 10.4 < 10.5 → false")
        void c04_kleiner() {
            assertFalse(math.istGroesser("10.4", "10.5"));
        }

        @Test
        @DisplayName("C04: istGroesser – 10.0 == 10.00 → false (gleich ist nicht grösser)")
        void c04_gleich() {
            assertFalse(math.istGroesser("10.0", "10.00"));
        }

        @Test
        @DisplayName("C04: istGroesser – negative Werte: -1.0 > -2.0 → true")
        void c04_negativ() {
            assertTrue(math.istGroesser("-1.0", "-2.0"));
        }

        // --- C05: fakultaet ---

        @Test
        @DisplayName("C05: fakultaet – 0! = 1")
        void c05_null() {
            assertEquals(BigInteger.ONE, math.fakultaet(0));
        }

        @Test
        @DisplayName("C05: fakultaet – 1! = 1")
        void c05_eins() {
            assertEquals(BigInteger.ONE, math.fakultaet(1));
        }

        @Test
        @DisplayName("C05: fakultaet – 5! = 120")
        void c05_fuenf() {
            assertEquals(new BigInteger("120"), math.fakultaet(5));
        }

        @Test
        @DisplayName("C05: fakultaet – 10! = 3628800")
        void c05_zehn() {
            assertEquals(new BigInteger("3628800"), math.fakultaet(10));
        }

        @Test
        @DisplayName("C05: fakultaet – 20! = 2432902008176640000")
        void c05_zwanzig() {
            assertEquals(new BigInteger("2432902008176640000"), math.fakultaet(20));
        }

        @Test
        @DisplayName("C05: fakultaet – 50! (zu gross für long!)")
        void c05_fuenfzig() {
            BigInteger ergebnis = math.fakultaet(50);
            assertNotNull(ergebnis);
            // 50! hat 65 Stellen
            assertTrue(ergebnis.toString().length() >= 60,
                    "50! soll mindestens 60 Stellen haben");
            // Verifikation: 50! endet auf ...000...
            assertTrue(ergebnis.mod(BigInteger.valueOf(10)).equals(BigInteger.ZERO),
                    "50! soll durch 10 teilbar sein");
        }

        // Kombinierter Test
        @Test
        @DisplayName("C – Alle Rechenoperationen zusammen (assertAll)")
        void c_alleOperationen() {
            assertAll("BigDecimal Operationen",
                    () -> assertEquals(0, math.addieren("1.5", "2.5").compareTo(new BigDecimal("4.0"))),
                    () -> assertEquals(0, math.multiplizieren("3.0", "3.0").compareTo(new BigDecimal("9.00"))),
                    () -> assertEquals(new BigDecimal("3.33"), math.dividieren("10", "3", 2)),
                    () -> assertTrue(math.istGroesser("100", "99.99")),
                    () -> assertEquals(new BigInteger("6"), math.fakultaet(3))
            );
        }
    }


    // ============================================================
    //  ABSCHNITT D – java.net: URI & InetAddress
    // ============================================================

    @Nested
    @DisplayName("D – java.net: URI & InetAddress")
    class NetTest {

        private Lektion21_Aufgaben.NetOperationen net;

        @BeforeEach
        void setUp() {
            net = new Lektion21_Aufgaben.NetOperationen();
        }

        // --- D01: uriSchema ---

        @Test
        @DisplayName("D01: uriSchema – HTTPS-URI → 'https'")
        void d01_https() throws Exception {
            assertEquals("https", net.uriSchema("https://www.example.com/pfad"));
        }

        @Test
        @DisplayName("D01: uriSchema – HTTP-URI → 'http'")
        void d01_http() throws Exception {
            assertEquals("http", net.uriSchema("http://example.com"));
        }

        @Test
        @DisplayName("D01: uriSchema – FTP-URI → 'ftp'")
        void d01_ftp() throws Exception {
            assertEquals("ftp", net.uriSchema("ftp://ftp.example.com/datei.txt"));
        }

        @Test
        @DisplayName("D01: uriSchema – mailto → 'mailto'")
        void d01_mailto() throws Exception {
            assertEquals("mailto", net.uriSchema("mailto:info@example.com"));
        }

        @ParameterizedTest(name = "uriSchema(\"{0}\") = \"{1}\"")
        @CsvSource({
                "https://api.github.com/repos,        https",
                "http://localhost:8080/test,           http",
                "ftp://files.example.com/data.zip,    ftp"
        })
        @DisplayName("D01: uriSchema – verschiedene Protokolle")
        void d01_varianten(String uri, String erwartet) throws Exception {
            assertEquals(erwartet, net.uriSchema(uri));
        }

        // --- D02: uriHost ---

        @Test
        @DisplayName("D02: uriHost – www.example.com")
        void d02_wwwHost() throws Exception {
            assertEquals("www.example.com",
                    net.uriHost("https://www.example.com/api/daten"));
        }

        @Test
        @DisplayName("D02: uriHost – IP-Adresse als Host")
        void d02_ipHost() throws Exception {
            assertEquals("192.168.1.1",
                    net.uriHost("http://192.168.1.1:8080/pfad"));
        }

        @Test
        @DisplayName("D02: uriHost – Subdomain")
        void d02_subdomain() throws Exception {
            assertEquals("api.github.com",
                    net.uriHost("https://api.github.com/repos"));
        }

        @Test
        @DisplayName("D02: uriHost – localhost")
        void d02_localhost() throws Exception {
            assertEquals("localhost",
                    net.uriHost("http://localhost:8080/health"));
        }

        @ParameterizedTest(name = "uriHost(\"{0}\") = \"{1}\"")
        @CsvSource({
                "https://www.google.com/search,   www.google.com",
                "http://test.local:3000/api,      test.local",
                "ftp://ftp.gnu.org/gnu/,          ftp.gnu.org"
        })
        @DisplayName("D02: uriHost – verschiedene Hosts")
        void d02_varianten(String uri, String erwartet) throws Exception {
            assertEquals(erwartet, net.uriHost(uri));
        }

        // --- D03: ipAdresse ---

        @Test
        @DisplayName("D03: ipAdresse – 127.0.0.1 (Loopback)")
        void d03_loopback() throws Exception {
            assertEquals("127.0.0.1", net.ipAdresse("127.0.0.1"));
        }

        @Test
        @DisplayName("D03: ipAdresse – 8.8.8.8 (Google DNS)")
        void d03_googleDns() throws Exception {
            assertEquals("8.8.8.8", net.ipAdresse("8.8.8.8"));
        }

        @Test
        @DisplayName("D03: ipAdresse – 192.168.1.1 (Typische Gateway-IP)")
        void d03_gateway() throws Exception {
            assertEquals("192.168.1.1", net.ipAdresse("192.168.1.1"));
        }

        @Test
        @DisplayName("D03: ipAdresse – gibt nicht-null zurück")
        void d03_nichtNull() throws Exception {
            assertNotNull(net.ipAdresse("127.0.0.1"));
        }
    }


    // ============================================================
    //  ABSCHNITT E – java.util.regex: Pattern & Matcher
    // ============================================================

    @Nested
    @DisplayName("E – java.util.regex: Pattern & Matcher")
    class RegexTest {

        private Lektion21_Aufgaben.RegexOperationen regex;

        @BeforeEach
        void setUp() {
            regex = new Lektion21_Aufgaben.RegexOperationen();
        }

        // --- E01: passt ---

        @Test
        @DisplayName("E01: passt – nur Ziffern → true")
        void e01_nurZiffern() {
            assertTrue(regex.passt("12345", "\\d+"));
        }

        @Test
        @DisplayName("E01: passt – Buchstaben + Ziffern gegen \\d+ → false")
        void e01_gemischt() {
            assertFalse(regex.passt("abc123", "\\d+"));
        }

        @Test
        @DisplayName("E01: passt – E-Mail-Adresse erkennen")
        void e01_email() {
            assertTrue(regex.passt("hello@example.com", ".+@.+\\..+"));
        }

        @Test
        @DisplayName("E01: passt – Kein @ → keine E-Mail")
        void e01_keinAt() {
            assertFalse(regex.passt("keinAt.com", ".+@.+\\..+"));
        }

        @Test
        @DisplayName("E01: passt – ISO-Datum erkennen")
        void e01_datum() {
            assertTrue(regex.passt("2024-06-04", "\\d{4}-\\d{2}-\\d{2}"));
        }

        @ParameterizedTest(name = "passt(\"{0}\", \"\\\\w+\") = {1}")
        @CsvSource({
                "hallo,     true",
                "hallo123,  true",
                "hallo welt, false",
                "!ungültig,  false"
        })
        @DisplayName("E01: passt – Wortzeichen-Muster")
        void e01_wortzeichen(String text, boolean erwartet) {
            assertEquals(erwartet, regex.passt(text, "\\w+"));
        }

        // --- E02: ersetzen ---

        @Test
        @DisplayName("E02: ersetzen – Ziffern durch X ersetzen")
        void e02_ziffernErsetzen() {
            assertEquals("aXbXcX", regex.ersetzen("a1b2c3", "\\d", "X"));
        }

        @Test
        @DisplayName("E02: ersetzen – mehrere Leerzeichen durch eines ersetzen")
        void e02_leerzeichen() {
            assertEquals("Hallo Welt", regex.ersetzen("Hallo   Welt", "\\s+", " "));
        }

        @Test
        @DisplayName("E02: ersetzen – Datum-Trennzeichen ändern")
        void e02_datumTrennzeichen() {
            assertEquals("2024.06.04", regex.ersetzen("2024-06-04", "-", "."));
        }

        @Test
        @DisplayName("E02: ersetzen – führende/abschliessende Leerzeichen entfernen (trim)")
        void e02_trim() {
            assertEquals("leer", regex.ersetzen("  leer  ", "^\\s+|\\s+$", ""));
        }

        @ParameterizedTest(name = "ersetzen({0}, \"[aeiou]\", \"*\") = {1}")
        @CsvSource({
                "hallo,  h*ll*",
                "java,   j*v*",
                "xyz,    xyz"
        })
        @DisplayName("E02: ersetzen – Vokale ersetzen")
        void e02_vokale(String text, String erwartet) {
            assertEquals(erwartet, regex.ersetzen(text, "[aeiou]", "*"));
        }

        // --- E03: alleVorkommen ---

        @Test
        @DisplayName("E03: alleVorkommen – Zahlen aus Text extrahieren")
        void e03_zahlen() {
            List<String> treffer = regex.alleVorkommen("a1 b22 c333", "\\d+");
            assertEquals(List.of("1", "22", "333"), treffer);
        }

        @Test
        @DisplayName("E03: alleVorkommen – kein Match → leere Liste")
        void e03_keinMatch() {
            List<String> treffer = regex.alleVorkommen("kein match", "\\d+");
            assertTrue(treffer.isEmpty());
        }

        @Test
        @DisplayName("E03: alleVorkommen – einzelne Buchstaben")
        void e03_buchstaben() {
            List<String> treffer = regex.alleVorkommen("abc", "[a-z]");
            assertEquals(List.of("a", "b", "c"), treffer);
        }

        @Test
        @DisplayName("E03: alleVorkommen – Preise aus Text extrahieren")
        void e03_preise() {
            List<String> treffer = regex.alleVorkommen(
                    "CHF 9.90 und CHF 24.50", "\\d+\\.\\d+");
            assertEquals(List.of("9.90", "24.50"), treffer);
        }

        @Test
        @DisplayName("E03: alleVorkommen – Rückgabe ist eine Liste (nicht null)")
        void e03_nichtNull() {
            assertNotNull(regex.alleVorkommen("text", "\\d+"));
        }

        // --- E04: aufteilen ---

        @Test
        @DisplayName("E04: aufteilen – CSV mit Komma trennen")
        void e04_komma() {
            assertArrayEquals(
                    new String[]{"Java", "Python", "Go"},
                    regex.aufteilen("Java,Python,Go", ","));
        }

        @Test
        @DisplayName("E04: aufteilen – nach Ziffern aufteilen")
        void e04_ziffer() {
            assertArrayEquals(
                    new String[]{"a", "b", "c"},
                    regex.aufteilen("a1b2c3", "\\d"));
        }

        @Test
        @DisplayName("E04: aufteilen – mehrere Leerzeichen als Trenner")
        void e04_leerzeichen() {
            assertArrayEquals(
                    new String[]{"eins", "zwei", "drei"},
                    regex.aufteilen("eins  zwei  drei", "\\s+"));
        }

        @Test
        @DisplayName("E04: aufteilen – doppelter Doppelpunkt als Trenner")
        void e04_doppelDoppelpunkt() {
            assertArrayEquals(
                    new String[]{"A", "B", "C"},
                    regex.aufteilen("A::B::C", "::"));
        }

        // --- E05: ersteGruppe ---

        @Test
        @DisplayName("E05: ersteGruppe – Preis aus Text extrahieren")
        void e05_preis() {
            assertEquals("29.90",
                    regex.ersteGruppe("Preis: CHF 29.90", "(\\d+\\.\\d+)"));
        }

        @Test
        @DisplayName("E05: ersteGruppe – Benutzername aus E-Mail extrahieren")
        void e05_email() {
            assertEquals("user",
                    regex.ersteGruppe("user@example.com", "([^@]+)@"));
        }

        @Test
        @DisplayName("E05: ersteGruppe – Version aus Text extrahieren")
        void e05_version() {
            assertEquals("21",
                    regex.ersteGruppe("Java 21 ist toll", "Java (\\d+)"));
        }

        @Test
        @DisplayName("E05: ersteGruppe – kein Match → null")
        void e05_keinMatch() {
            assertNull(regex.ersteGruppe("kein Match hier", "(\\d+)"));
        }
    }


    // ============================================================
    //  ABSCHNITT F – java.text: DecimalFormat & MessageFormat
    // ============================================================

    @Nested
    @DisplayName("F – java.text: DecimalFormat & MessageFormat")
    class TextTest {

        private Lektion21_Aufgaben.TextOperationen text;

        @BeforeEach
        void setUp() {
            text = new Lektion21_Aufgaben.TextOperationen();
        }

        // --- F01: zahlenFormatieren ---

        @Test
        @DisplayName("F01: zahlenFormatieren – Tausender + 2 Dezimalstellen")
        void f01_tausender() {
            assertEquals("1,234,567.89", text.zahlenFormatieren(1234567.891, "#,###.00"));
        }

        @Test
        @DisplayName("F01: zahlenFormatieren – 0.00 Muster")
        void f01_zweiStellen() {
            assertEquals("3.14", text.zahlenFormatieren(3.14159, "0.00"));
        }

        @Test
        @DisplayName("F01: zahlenFormatieren – führende Nullen erzwingen")
        void f01_fuehrendeNullen() {
            assertEquals("042.000", text.zahlenFormatieren(42.0, "000.000"));
        }

        @Test
        @DisplayName("F01: zahlenFormatieren – optionale Stellen (#)")
        void f01_optional() {
            // #.## hat keine führende 0 → 0.5 wird zu ".5"
            assertEquals(".5", text.zahlenFormatieren(0.5, "#.##"));
        }

        @Test
        @DisplayName("F01: zahlenFormatieren – Ganzzahl mit Tausendertrennzeichen")
        void f01_ganzzahl() {
            assertEquals("9,876", text.zahlenFormatieren(9876.0, "#,###"));
        }

        @ParameterizedTest(name = "zahlenFormatieren({0}, \"0.00\") = \"{1}\"")
        @CsvSource({
                "0.0,      0.00",
                "1.005,    1.01",
                "99.994,   99.99",
                "-3.14,   -3.14"
        })
        @DisplayName("F01: zahlenFormatieren – verschiedene Werte mit 0.00")
        void f01_varianten(double zahl, String erwartet) {
            assertEquals(erwartet, text.zahlenFormatieren(zahl, "0.00"));
        }

        // --- F02: rundenFormatieren ---

        @Test
        @DisplayName("F02: rundenFormatieren – 3.14159 auf 2 Stellen → 3.14")
        void f02_zweiStellen() {
            assertEquals("3.14", text.rundenFormatieren(3.14159, 2));
        }

        @Test
        @DisplayName("F02: rundenFormatieren – 2.5 auf 0 Stellen → 3 (HALF_UP)")
        void f02_halfUp() {
            assertEquals("3", text.rundenFormatieren(2.5, 0));
        }

        @Test
        @DisplayName("F02: rundenFormatieren – 1.0 auf 3 Stellen → 1.000")
        void f02_dreiStellen() {
            assertEquals("1.000", text.rundenFormatieren(1.0, 3));
        }

        @Test
        @DisplayName("F02: rundenFormatieren – 99.999 auf 1 Stelle → 100.0 (Übertrag)")
        void f02_uebertrag() {
            assertEquals("100.0", text.rundenFormatieren(99.999, 1));
        }

        @Test
        @DisplayName("F02: rundenFormatieren – 0.125 auf 2 Stellen → 0.13 (HALF_UP)")
        void f02_halfUpDezimal() {
            assertEquals("0.13", text.rundenFormatieren(0.125, 2));
        }

        // --- F03: prozentFormatieren ---

        @Test
        @DisplayName("F03: prozentFormatieren – 0.75 ohne Dezimalstellen → 75%")
        void f03_ganz() {
            assertEquals("75%", text.prozentFormatieren(0.75, 0));
        }

        @Test
        @DisplayName("F03: prozentFormatieren – 0.333 mit 1 Dezimalstelle → 33.3%")
        void f03_einStelle() {
            assertEquals("33.3%", text.prozentFormatieren(0.333, 1));
        }

        @Test
        @DisplayName("F03: prozentFormatieren – 1.0 → 100%")
        void f03_hundertProzent() {
            assertEquals("100%", text.prozentFormatieren(1.0, 0));
        }

        @Test
        @DisplayName("F03: prozentFormatieren – 0.005 mit 1 Dezimalstelle → 0.5%")
        void f03_kleinerWert() {
            assertEquals("0.5%", text.prozentFormatieren(0.005, 1));
        }

        @Test
        @DisplayName("F03: prozentFormatieren – 0.125 mit 2 Dezimalstellen → 12.50%")
        void f03_zweiStellen() {
            assertEquals("12.50%", text.prozentFormatieren(0.125, 2));
        }

        // --- F04: nachrichtFormatieren ---

        @Test
        @DisplayName("F04: nachrichtFormatieren – ein Platzhalter")
        void f04_einPlatzhalter() {
            assertEquals("Hallo, Java!",
                    text.nachrichtFormatieren("Hallo, {0}!", "Java"));
        }

        @Test
        @DisplayName("F04: nachrichtFormatieren – mehrere Platzhalter")
        void f04_mehrereePlatzhalter() {
            assertEquals("3 + 4 = 7",
                    text.nachrichtFormatieren("{0} + {1} = {2}", "3", "4", "7"));
        }

        @Test
        @DisplayName("F04: nachrichtFormatieren – Begrüssung mit Name")
        void f04_begruesssung() {
            assertEquals("Guten Tag, Anna!",
                    text.nachrichtFormatieren("Guten {0}, {1}!", "Tag", "Anna"));
        }

        @Test
        @DisplayName("F04: nachrichtFormatieren – Statistiknachricht")
        void f04_statistik() {
            assertEquals("8 von 10 bestanden",
                    text.nachrichtFormatieren("{0} von {1} bestanden", "8", "10"));
        }

        @ParameterizedTest(name = "{0} → {2}")
        @CsvSource({
                "Fehler in Zeile {0}: {1}, 42, Fehler in Zeile 42: {1}",
        })
        @DisplayName("F04: nachrichtFormatieren – Fehlermeldung")
        void f04_fehlermeldung(String vorlage, String arg0, String erwartet) {
            // Hier nur ein Argument → {1} bleibt als Text im Ergebnis
            // Dieser Test prüft nur, dass {0} korrekt ersetzt wird
            String ergebnis = text.nachrichtFormatieren(vorlage, arg0);
            assertTrue(ergebnis.contains("42"),
                    "Die Fehlermeldung soll '42' enthalten, war: " + ergebnis);
        }
    }
}

