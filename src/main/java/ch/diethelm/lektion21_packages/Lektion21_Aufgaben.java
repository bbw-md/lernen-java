package ch.diethelm.lektion21_packages;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.net.InetAddress;
import java.net.URI;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.MessageFormat;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * ============================================================
 *  AUFGABEN – Lektion 21: Java Packages (Built-in Packages)
 * ============================================================
 *
 *  DEINE AUFGABE:
 *  Implementiere jede Methode mithilfe der angegebenen Klasse.
 *  Ersetze dazu den Platzhalter:
 *      throw new UnsupportedOperationException("TODO");
 *  durch die korrekte Implementierung.
 *
 *  TIPP: Lies zuerst die Beispiele in Lektion21_Packages.java!
 *  Teste deine Lösung mit Lektion21Test.java.
 *
 *  ÜBERSICHT:
 *  Abschnitt A – java.lang:       Math & Wrapper-Klassen  (A01–A08)
 *  Abschnitt B – java.util:       Collections & Optional  (B01–B08)
 *  Abschnitt C – java.math:       BigDecimal & BigInteger (C01–C05)
 *  Abschnitt D – java.net:        URI & InetAddress       (D01–D03)
 *  Abschnitt E – java.util.regex: Pattern & Matcher       (E01–E05)
 *  Abschnitt F – java.text:       DecimalFormat & MessageFormat (F01–F04)
 */
public class Lektion21_Aufgaben {

    // ============================================================
    //  ABSCHNITT A – java.lang: Math & Wrapper-Klassen
    //  Dokumentation:
    //    https://docs.oracle.com/en/java/docs/api/java.base/java/lang/Math.html
    //    https://docs.oracle.com/en/java/docs/api/java.base/java/lang/Integer.html
    //    https://docs.oracle.com/en/java/docs/api/java.base/java/lang/StringBuilder.html
    // ============================================================

    public static class LangOperationen {

        /**
         * A01 – Berechne die Fläche eines Kreises mit dem angegebenen Radius.
         * Formel: π × r²  (verwende Math.PI)
         * Beispiele:
         *   kreisFlaeche(1.0)  → Math.PI  ≈ 3.14159...
         *   kreisFlaeche(5.0)  → 78.5398...
         *   kreisFlaeche(0.0)  → 0.0
         *
         * Tipp: Math.PI * radius * radius
         */
        public double kreisFlaeche(double radius) {
            throw new UnsupportedOperationException("TODO: Math.PI * radius * radius");
        }

        /**
         * A02 – Gib den absoluten Wert (Betrag) einer Zahl zurück.
         * Beispiele:
         *   absoluterWert(-42.0)  → 42.0
         *   absoluterWert(3.14)   → 3.14
         *   absoluterWert(0.0)    → 0.0
         *   absoluterWert(-0.001) → 0.001
         *
         * Tipp: Math.abs(n)
         */
        public double absoluterWert(double n) {
            throw new UnsupportedOperationException("TODO: Math.abs verwenden");
        }

        /**
         * A03 – Berechne Basis hoch Exponent.
         * Beispiele:
         *   potenz(2.0, 10.0)   → 1024.0
         *   potenz(3.0,  3.0)   → 27.0
         *   potenz(10.0, 0.0)   → 1.0
         *   potenz(4.0,  0.5)   → 2.0  (Quadratwurzel von 4)
         *
         * Tipp: Math.pow(basis, exp)
         */
        public double potenz(double basis, double exp) {
            throw new UnsupportedOperationException("TODO: Math.pow verwenden");
        }

        /**
         * A04 – Berechne die Quadratwurzel einer Zahl.
         * Beispiele:
         *   wurzel(9.0)    → 3.0
         *   wurzel(2.0)    → 1.4142...
         *   wurzel(0.0)    → 0.0
         *   wurzel(100.0)  → 10.0
         *
         * Tipp: Math.sqrt(n)
         */
        public double wurzel(double n) {
            throw new UnsupportedOperationException("TODO: Math.sqrt verwenden");
        }

        /**
         * A05 – Runde eine Dezimalzahl kaufmännisch (0.5 → aufgerundet).
         * Gibt das Ergebnis als long zurück.
         * Beispiele:
         *   runden(3.5)  → 4
         *   runden(3.4)  → 3
         *   runden(-0.5) → 0   (Math.round: -0.5 → 0, nicht -1!)
         *   runden(2.9)  → 3
         *
         * Tipp: Math.round(n)  – gibt long zurück
         */
        public long runden(double n) {
            throw new UnsupportedOperationException("TODO: Math.round verwenden");
        }

        /**
         * A06 – Wandle einen int in seine Binärdarstellung um (String).
         * Beispiele:
         *   intZuBinaer(1)   → "1"
         *   intZuBinaer(2)   → "10"
         *   intZuBinaer(10)  → "1010"
         *   intZuBinaer(42)  → "101010"
         *   intZuBinaer(255) → "11111111"
         *
         * Tipp: Integer.toBinaryString(n)
         */
        public String intZuBinaer(int n) {
            throw new UnsupportedOperationException("TODO: Integer.toBinaryString verwenden");
        }

        /**
         * A07 – Wandle einen int in seine Hexadezimaldarstellung um (Kleinbuchstaben).
         * Beispiele:
         *   intZuHex(0)    → "0"
         *   intZuHex(15)   → "f"
         *   intZuHex(16)   → "10"
         *   intZuHex(255)  → "ff"
         *   intZuHex(256)  → "100"
         *
         * Tipp: Integer.toHexString(n)
         */
        public String intZuHex(int n) {
            throw new UnsupportedOperationException("TODO: Integer.toHexString verwenden");
        }

        /**
         * A08 – Füge alle Teile eines String-Arrays mit dem angegebenen Trenner
         *        zu einem einzelnen String zusammen. Nutze dazu StringBuilder.
         * Beispiele:
         *   stringAufbauen(["Java", "Python", "Go"], ", ")    → "Java, Python, Go"
         *   stringAufbauen(["Hallo", "Welt"], " ")             → "Hallo Welt"
         *   stringAufbauen(["Einzeln"], ";")                   → "Einzeln"
         *   stringAufbauen([], ", ")                           → ""
         *
         * Tipp:
         *   StringBuilder sb = new StringBuilder();
         *   for-Schleife mit sb.append(teile[i])
         *   Trenner nur zwischen Elementen einfügen (nicht am Ende!)
         *   return sb.toString();
         */
        public String stringAufbauen(String[] teile, String trenner) {
            throw new UnsupportedOperationException("TODO: StringBuilder verwenden");
        }
    }


    // ============================================================
    //  ABSCHNITT B – java.util: Collections & Optional
    //  Dokumentation:
    //    https://docs.oracle.com/en/java/docs/api/java.base/java/util/Collections.html
    //    https://docs.oracle.com/en/java/docs/api/java.base/java/util/Arrays.html
    //    https://docs.oracle.com/en/java/docs/api/java.base/java/util/Optional.html
    // ============================================================

    public static class UtilOperationen {

        /**
         * B01 – Sortiere eine Liste von Integers aufsteigend.
         * Gibt eine NEUE sortierte Liste zurück (Original nicht verändern!).
         * Beispiele:
         *   listeSortiert([5, 3, 8, 1])   → [1, 3, 5, 8]
         *   listeSortiert([1])             → [1]
         *   listeSortiert([])              → []
         *   listeSortiert([3, 1, 2])       → [1, 2, 3]
         *
         * Tipp: new ArrayList<>(liste) → dann Collections.sort(kopie) → return kopie
         */
        public List<Integer> listeSortiert(List<Integer> liste) {
            throw new UnsupportedOperationException("TODO: Collections.sort auf Kopie verwenden");
        }

        /**
         * B02 – Gib das Maximum einer Liste von Integers zurück.
         * Beispiele:
         *   listenMaximum([5, 3, 8, 1, 9])  → 9
         *   listenMaximum([42])              → 42
         *   listenMaximum([-5, -2, -8])      → -2
         *
         * Tipp: Collections.max(liste)
         */
        public int listenMaximum(List<Integer> liste) {
            throw new UnsupportedOperationException("TODO: Collections.max verwenden");
        }

        /**
         * B03 – Gib das Minimum einer Liste von Integers zurück.
         * Beispiele:
         *   listenMinimum([5, 3, 8, 1, 9])  → 1
         *   listenMinimum([42])              → 42
         *   listenMinimum([-5, -2, -8])      → -8
         *
         * Tipp: Collections.min(liste)
         */
        public int listenMinimum(List<Integer> liste) {
            throw new UnsupportedOperationException("TODO: Collections.min verwenden");
        }

        /**
         * B04 – Zähle, wie oft ein bestimmtes Element in der Liste vorkommt.
         * Beispiele:
         *   elementHaeufigkeit(["Java","Python","Java","Go","Java"], "Java")    → 3
         *   elementHaeufigkeit(["Java","Python","Java","Go","Java"], "Python")  → 1
         *   elementHaeufigkeit(["Java","Python","Java","Go","Java"], "C++")     → 0
         *   elementHaeufigkeit([], "Java")                                      → 0
         *
         * Tipp: Collections.frequency(liste, element)
         */
        public int elementHaeufigkeit(List<String> liste, String element) {
            throw new UnsupportedOperationException("TODO: Collections.frequency verwenden");
        }

        /**
         * B05 – Kopiere ein int-Array und passe die Länge an.
         * Ist die neue Länge grösser, werden die neuen Stellen mit 0 aufgefüllt.
         * Ist die neue Länge kleiner, wird das Array abgeschnitten.
         * Beispiele:
         *   arrayKopieren([1,2,3,4,5], 3)  → [1, 2, 3]           (abgeschnitten)
         *   arrayKopieren([1,2,3,4,5], 5)  → [1, 2, 3, 4, 5]     (gleich)
         *   arrayKopieren([1,2,3],     6)  → [1, 2, 3, 0, 0, 0]  (aufgefüllt)
         *
         * Tipp: Arrays.copyOf(arr, neueGroesse)
         */
        public int[] arrayKopieren(int[] arr, int neueGroesse) {
            throw new UnsupportedOperationException("TODO: Arrays.copyOf verwenden");
        }

        /**
         * B06 – Schneide einen Teilbereich aus einem int-Array heraus.
         * Der Bereich geht von Index {@code von} (inklusiv) bis {@code bis} (exklusiv).
         * Beispiele:
         *   arrayAbschnitt([10,20,30,40,50], 1, 4)  → [20, 30, 40]
         *   arrayAbschnitt([10,20,30,40,50], 0, 2)  → [10, 20]
         *   arrayAbschnitt([10,20,30,40,50], 2, 5)  → [30, 40, 50]
         *
         * Tipp: Arrays.copyOfRange(arr, von, bis)
         */
        public int[] arrayAbschnitt(int[] arr, int von, int bis) {
            throw new UnsupportedOperationException("TODO: Arrays.copyOfRange verwenden");
        }

        /**
         * B07 – Gib den Wert eines Optional zurück, oder den Standardwert wenn leer.
         * Erstelle ein Optional aus dem übergebenen Wert (der null sein kann).
         * Beispiele:
         *   optionalesElement("Java", "LEER")   → "Java"
         *   optionalesElement(null, "LEER")     → "LEER"
         *   optionalesElement("", "STANDARD")   → ""    (leer-String ist kein null!)
         *
         * Tipp: Optional.ofNullable(wert).orElse(standard)
         */
        public String optionalesElement(String wert, String standard) {
            throw new UnsupportedOperationException("TODO: Optional.ofNullable(...).orElse(...) verwenden");
        }

        /**
         * B08 – Gib den String in Grossbuchstaben zurück.
         * Wenn der String null, leer oder nur aus Leerzeichen besteht,
         * gib den Platzhalter "(LEER)" zurück.
         * Beispiele:
         *   optionalTransformieren("java")    → "JAVA"
         *   optionalTransformieren("hallo")   → "HALLO"
         *   optionalTransformieren(null)      → "(LEER)"
         *   optionalTransformieren("")        → "(LEER)"
         *   optionalTransformieren("  ")      → "(LEER)"
         *
         * Tipp:
         *   Optional.ofNullable(wert)
         *       .filter(s -> !s.isBlank())
         *       .map(String::toUpperCase)
         *       .orElse("(LEER)")
         */
        public String optionalTransformieren(String wert) {
            throw new UnsupportedOperationException("TODO: Optional mit filter + map + orElse verwenden");
        }
    }


    // ============================================================
    //  ABSCHNITT C – java.math: BigDecimal & BigInteger
    //  Dokumentation:
    //    https://docs.oracle.com/en/java/docs/api/java.base/java/math/BigDecimal.html
    //    https://docs.oracle.com/en/java/docs/api/java.base/java/math/BigInteger.html
    // ============================================================

    public static class MathOperationen {

        /**
         * C01 – Addiere zwei BigDecimal-Werte exakt.
         * Beispiele:
         *   addieren("0.1", "0.2")      → BigDecimal("0.3")
         *   addieren("10.50", "4.25")   → BigDecimal("14.75")
         *   addieren("-5.00", "3.00")   → BigDecimal("-2.00")
         *
         * Tipp: new BigDecimal(a).add(new BigDecimal(b))
         *
         * ⚠ HINWEIS ZUM TEST: Der Test vergleicht mit compareTo(), nicht equals().
         *   compareTo() ignoriert Nachkommastellen, equals() nicht!
         *   new BigDecimal("0.3").compareTo(new BigDecimal("0.30")) == 0  ✓
         */
        public BigDecimal addieren(String a, String b) {
            throw new UnsupportedOperationException("TODO: new BigDecimal(a).add(new BigDecimal(b))");
        }

        /**
         * C02 – Multipliziere zwei BigDecimal-Werte exakt.
         * Beispiele:
         *   multiplizieren("2.5", "4.0")   → BigDecimal("10.00")
         *   multiplizieren("1.1", "1.1")   → BigDecimal("1.21")
         *   multiplizieren("0.1", "0.1")   → BigDecimal("0.01")
         *
         * Tipp: new BigDecimal(a).multiply(new BigDecimal(b))
         */
        public BigDecimal multiplizieren(String a, String b) {
            throw new UnsupportedOperationException("TODO: new BigDecimal(a).multiply(new BigDecimal(b))");
        }

        /**
         * C03 – Dividiere zwei BigDecimal-Werte und runde auf die angegebene
         *        Anzahl Nachkommastellen (kaufmännische Rundung: HALF_UP).
         * Beispiele:
         *   dividieren("10", "3", 4)  → BigDecimal("3.3333")
         *   dividieren("1",  "3", 2)  → BigDecimal("0.33")
         *   dividieren("7",  "2", 1)  → BigDecimal("3.5")
         *   dividieren("10", "4", 2)  → BigDecimal("2.50")
         *
         * Tipp: new BigDecimal(a).divide(new BigDecimal(b), nachkommastellen, RoundingMode.HALF_UP)
         */
        public BigDecimal dividieren(String a, String b, int nachkommastellen) {
            throw new UnsupportedOperationException("TODO: BigDecimal.divide mit RoundingMode.HALF_UP verwenden");
        }

        /**
         * C04 – Prüfe ob BigDecimal-Wert a grösser ist als b.
         * Beispiele:
         *   istGroesser("10.5", "10.4")   → true
         *   istGroesser("10.4", "10.5")   → false
         *   istGroesser("10.0", "10.00")  → false  (gleich!)
         *   istGroesser("-1.0", "-2.0")   → true
         *
         * Tipp: new BigDecimal(a).compareTo(new BigDecimal(b)) > 0
         *       compareTo: -1 wenn kleiner, 0 wenn gleich, 1 wenn grösser
         */
        public boolean istGroesser(String a, String b) {
            throw new UnsupportedOperationException("TODO: BigDecimal.compareTo verwenden");
        }

        /**
         * C05 – Berechne die Fakultät von n als BigInteger.
         * n! = 1 × 2 × 3 × ... × n
         * Beispiele:
         *   fakultaet(0)   → 1   (0! = 1 per Definition)
         *   fakultaet(1)   → 1
         *   fakultaet(5)   → 120
         *   fakultaet(10)  → 3628800
         *   fakultaet(20)  → 2432902008176640000
         *   fakultaet(50)  → (30-stellige Zahl, passt nicht in long!)
         *
         * Tipp:
         *   BigInteger ergebnis = BigInteger.ONE;
         *   for (int i = 2; i <= n; i++) {
         *       ergebnis = ergebnis.multiply(BigInteger.valueOf(i));
         *   }
         *   return ergebnis;
         */
        public BigInteger fakultaet(int n) {
            throw new UnsupportedOperationException("TODO: BigInteger mit Schleife und multiply verwenden");
        }
    }


    // ============================================================
    //  ABSCHNITT D – java.net: URI & InetAddress
    //  Dokumentation:
    //    https://docs.oracle.com/en/java/docs/api/java.base/java/net/URI.html
    //    https://docs.oracle.com/en/java/docs/api/java.base/java/net/InetAddress.html
    // ============================================================

    public static class NetOperationen {

        /**
         * D01 – Parsen einer URI und Rückgabe des Schemas (Protokolls).
         * Beispiele:
         *   uriSchema("https://www.example.com/pfad")  → "https"
         *   uriSchema("http://example.com")             → "http"
         *   uriSchema("ftp://ftp.example.com/datei")    → "ftp"
         *   uriSchema("mailto:info@example.com")        → "mailto"
         *
         * Tipp: new URI(uriString).getScheme()
         *       URISyntaxException kann als Exception deklariert oder gefangen werden.
         */
        public String uriSchema(String uriString) throws Exception {
            throw new UnsupportedOperationException("TODO: new URI(uriString).getScheme() verwenden");
        }

        /**
         * D02 – Parsen einer URI und Rückgabe des Hosts (Domainname oder IP).
         * Beispiele:
         *   uriHost("https://www.example.com/api/daten")     → "www.example.com"
         *   uriHost("http://192.168.1.1:8080/pfad")          → "192.168.1.1"
         *   uriHost("https://api.github.com/repos")          → "api.github.com"
         *
         * Tipp: new URI(uriString).getHost()
         */
        public String uriHost(String uriString) throws Exception {
            throw new UnsupportedOperationException("TODO: new URI(uriString).getHost() verwenden");
        }

        /**
         * D03 – Gib die IP-Adresse als String für eine gegebene IP zurück.
         * Übergeben wird eine IP-Adresse (kein Hostname → kein DNS-Lookup nötig).
         * Beispiele:
         *   ipAdresse("127.0.0.1")   → "127.0.0.1"
         *   ipAdresse("8.8.8.8")     → "8.8.8.8"
         *   ipAdresse("192.168.1.1") → "192.168.1.1"
         *
         * Tipp: InetAddress.getByName(ip).getHostAddress()
         *       UnknownHostException kann als Exception deklariert werden.
         */
        public String ipAdresse(String ip) throws Exception {
            throw new UnsupportedOperationException("TODO: InetAddress.getByName(ip).getHostAddress() verwenden");
        }
    }


    // ============================================================
    //  ABSCHNITT E – java.util.regex: Pattern & Matcher
    //  Dokumentation:
    //    https://docs.oracle.com/en/java/docs/api/java.base/java/util/regex/Pattern.html
    //    https://docs.oracle.com/en/java/docs/api/java.base/java/util/regex/Matcher.html
    //
    //  Häufige Regex-Symbole:
    //    \d   – eine Ziffer (0–9)
    //    \w   – Wortzeichen (a–z, A–Z, 0–9, _)
    //    \s   – Whitespace (Leerzeichen, Tab, ...)
    //    .    – beliebiges Zeichen (ausser Zeilenumbruch)
    //    +    – ein oder mehrere
    //    *    – null oder mehrere
    //    ?    – null oder ein Mal
    //    {n}  – genau n Mal
    //    ^    – Anfang, $  – Ende
    //    (xy) – Gruppe (Capturing Group)
    //    [abc]– Zeichenklasse (a, b oder c)
    // ============================================================

    public static class RegexOperationen {

        /**
         * E01 – Prüfe ob der Text VOLLSTÄNDIG dem Regex-Muster entspricht.
         *        (Der gesamte Text muss zum Muster passen, nicht nur ein Teil!)
         * Beispiele:
         *   passt("12345",          "\\d+")              → true
         *   passt("abc123",         "\\d+")              → false  (enthält Buchstaben)
         *   passt("hello@mail.com", ".+@.+\\..+")        → true
         *   passt("keinAt",         ".+@.+\\..+")        → false
         *   passt("2024-06-04",     "\\d{4}-\\d{2}-\\d{2}") → true
         *
         * Tipp: Pattern.matches(regex, text)
         *       Alternativ: text.matches(regex)  (Kurzform, gleiche Wirkung)
         */
        public boolean passt(String text, String regex) {
            throw new UnsupportedOperationException("TODO: Pattern.matches(regex, text) verwenden");
        }

        /**
         * E02 – Ersetze alle Vorkommen des Musters im Text durch den Ersatztext.
         * Beispiele:
         *   ersetzen("a1b2c3",        "\\d",    "X")  → "aXbXcX"
         *   ersetzen("Hallo   Welt",  "\\s+",   " ")  → "Hallo Welt"
         *   ersetzen("  leer  ",      "^\\s+|\\s+$", "") → "leer"  (trim)
         *   ersetzen("2024-06-04",    "-",      ".")  → "2024.06.04"
         *
         * Tipp: text.replaceAll(regex, ersatz)
         *       Achtung: In Regex sind viele Zeichen Sonderzeichen! (. + * ? usw.)
         */
        public String ersetzen(String text, String regex, String ersatz) {
            throw new UnsupportedOperationException("TODO: text.replaceAll(regex, ersatz) verwenden");
        }

        /**
         * E03 – Sammle alle Vorkommen (Teilstrings) die dem Muster entsprechen.
         *        find() sucht IRGENDWO im Text (kein vollständiger Match nötig).
         * Beispiele:
         *   alleVorkommen("a1 b22 c333",  "\\d+")    → ["1", "22", "333"]
         *   alleVorkommen("kein match",   "\\d+")    → []
         *   alleVorkommen("abc",          "[a-z]")   → ["a", "b", "c"]
         *   alleVorkommen("CHF 9.90 und CHF 24.50", "\\d+\\.\\d+") → ["9.90", "24.50"]
         *
         * Tipp:
         *   Pattern p = Pattern.compile(regex);
         *   Matcher m = p.matcher(text);
         *   List<String> treffer = new ArrayList<>();
         *   while (m.find()) {
         *       treffer.add(m.group());
         *   }
         *   return treffer;
         */
        public List<String> alleVorkommen(String text, String regex) {
            throw new UnsupportedOperationException("TODO: Pattern.compile + Matcher.find-Schleife verwenden");
        }

        /**
         * E04 – Teile den Text anhand des Musters auf. Gibt die Teile als Array zurück.
         *        Führende/abschliessende Leerzeichen im Text bleiben erhalten.
         * Beispiele:
         *   aufteilen("Java,Python,Go",     ",")      → ["Java", "Python", "Go"]
         *   aufteilen("a1b2c3",             "\\d")    → ["a", "b", "c"]
         *   aufteilen("eins  zwei  drei",   "\\s+")   → ["eins", "zwei", "drei"]
         *   aufteilen("A::B::C",            "::")     → ["A", "B", "C"]
         *
         * Tipp: text.split(regex)
         *       Java entfernt standardmässig abschliessende Leerstrings.
         */
        public String[] aufteilen(String text, String regex) {
            throw new UnsupportedOperationException("TODO: text.split(regex) verwenden");
        }

        /**
         * E05 – Extrahiere den Inhalt der ERSTEN Gruppe (Klammer) des ersten Treffers.
         *        Gibt null zurück wenn kein Treffer gefunden wird.
         *        Eine Gruppe wird durch runde Klammern definiert: (...)
         * Beispiele:
         *   ersteGruppe("Preis: CHF 29.90",   "(\\d+\\.\\d+)")  → "29.90"
         *   ersteGruppe("user@example.com",    "([^@]+)@")       → "user"
         *   ersteGruppe("Java 21 ist toll",    "Java (\\d+)")    → "21"
         *   ersteGruppe("kein Match hier",     "(\\d+)")         → null
         *
         * Tipp:
         *   Matcher m = Pattern.compile(regex).matcher(text);
         *   return m.find() ? m.group(1) : null;
         *   (group(0) = gesamter Match, group(1) = erste Gruppe usw.)
         */
        public String ersteGruppe(String text, String regex) {
            throw new UnsupportedOperationException("TODO: Pattern.compile + Matcher.find + m.group(1) verwenden");
        }
    }


    // ============================================================
    //  ABSCHNITT F – java.text: DecimalFormat & MessageFormat
    //  Dokumentation:
    //    https://docs.oracle.com/en/java/docs/api/java.base/java/text/DecimalFormat.html
    //    https://docs.oracle.com/en/java/docs/api/java.base/java/text/MessageFormat.html
    //
    //  DecimalFormat-Muster:
    //    0   – Pflicht-Stelle (wird als 0 angezeigt, falls leer)
    //    #   – Optionale Stelle (wird weggelassen, falls leer)
    //    .   – Dezimaltrennzeichen
    //    ,   – Gruppentrennzeichen (Tausender)
    //    %   – Multipliziert mit 100 und hängt %-Zeichen an
    //
    //  MessageFormat-Platzhalter:
    //    {0}, {1}, {2} – werden durch Argumente ersetzt
    // ============================================================

    public static class TextOperationen {

        /**
         * F01 – Formatiere eine Zahl nach einem DecimalFormat-Muster.
         *        Verwende Locale.US (Dezimalpunkt = ".", Tausender = ",").
         * Beispiele:
         *   zahlenFormatieren(1234567.891, "#,###.00")  → "1,234,567.89"
         *   zahlenFormatieren(3.14159,     "0.00")      → "3.14"
         *   zahlenFormatieren(42.0,        "000.000")   → "042.000"
         *   zahlenFormatieren(0.5,         "#.##")      → ".5"
         *   zahlenFormatieren(9876.0,      "#,###")     → "9,876"
         *
         * Tipp:
         *   DecimalFormat df = new DecimalFormat(
         *       muster, DecimalFormatSymbols.getInstance(Locale.US));
         *   return df.format(zahl);
         */
        public String zahlenFormatieren(double zahl, String muster) {
            throw new UnsupportedOperationException("TODO: new DecimalFormat(muster, ...).format(zahl) verwenden");
        }

        /**
         * F02 – Runde eine Dezimalzahl auf {@code stellen} Nachkommastellen
         *        (kaufmännisch: HALF_UP) und gib sie als formatierten String zurück.
         *        Verwende Locale.US.
         * Beispiele:
         *   rundenFormatieren(3.14159, 2)  → "3.14"
         *   rundenFormatieren(2.5,     0)  → "3"       (HALF_UP rundet auf)
         *   rundenFormatieren(1.0,     3)  → "1.000"   (Nachstellen erzwingen)
         *   rundenFormatieren(99.999,  1)  → "100.0"   (Übertrag beachten)
         *   rundenFormatieren(0.125,   2)  → "0.13"    (HALF_UP)
         *
         * Tipp:
         *   String muster = "0" + (stellen > 0 ? "." + "0".repeat(stellen) : "");
         *   DecimalFormat df = new DecimalFormat(muster,
         *       DecimalFormatSymbols.getInstance(Locale.US));
         *   df.setRoundingMode(RoundingMode.HALF_UP);
         *   return df.format(zahl);
         */
        public String rundenFormatieren(double zahl, int stellen) {
            throw new UnsupportedOperationException("TODO: DecimalFormat mit RoundingMode.HALF_UP verwenden");
        }

        /**
         * F03 – Formatiere einen Anteil (0.0 = 0%, 1.0 = 100%) als Prozentangabe
         *        mit der angegebenen Anzahl Nachkommastellen. Verwende Locale.US.
         *        DecimalFormat multipliziert den Wert automatisch mit 100 bei %-Muster.
         * Beispiele:
         *   prozentFormatieren(0.75,  0)  → "75%"
         *   prozentFormatieren(0.333, 1)  → "33.3%"
         *   prozentFormatieren(1.0,   0)  → "100%"
         *   prozentFormatieren(0.005, 1)  → "0.5%"
         *   prozentFormatieren(0.125, 2)  → "12.50%"
         *
         * Tipp:
         *   String muster = "0" + (stellen > 0 ? "." + "0".repeat(stellen) : "") + "%";
         *   DecimalFormat df = new DecimalFormat(muster,
         *       DecimalFormatSymbols.getInstance(Locale.US));
         *   df.setRoundingMode(RoundingMode.HALF_UP);
         *   return df.format(anteil);
         */
        public String prozentFormatieren(double anteil, int stellen) {
            throw new UnsupportedOperationException("TODO: DecimalFormat mit %-Muster verwenden");
        }

        /**
         * F04 – Erzeuge eine formatierte Nachricht mithilfe von MessageFormat.
         *        {0}, {1}, {2} werden durch die entsprechenden Argumente ersetzt.
         * Beispiele:
         *   nachrichtFormatieren("Hallo, {0}!",           "Java")
         *       → "Hallo, Java!"
         *   nachrichtFormatieren("{0} + {1} = {2}",       "3", "4", "7")
         *       → "3 + 4 = 7"
         *   nachrichtFormatieren("Guten {0}, {1}!",       "Tag", "Anna")
         *       → "Guten Tag, Anna!"
         *   nachrichtFormatieren("{0} von {1} bestanden", "8", "10")
         *       → "8 von 10 bestanden"
         *
         * Tipp: MessageFormat.format(vorlage, argumente)
         *       argumente ist ein varargs Object... – kann direkt übergeben werden.
         */
        public String nachrichtFormatieren(String vorlage, Object... argumente) {
            throw new UnsupportedOperationException("TODO: MessageFormat.format(vorlage, argumente) verwenden");
        }
    }
}

