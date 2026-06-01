package ch.diethelm.lektion06_methoden;

/**
 * ============================================================
 *  AUFGABEN – Lektion 06: Methoden
 * ============================================================
 *
 *  Implementiere alle Methoden. Achte dabei auf:
 *  - Korrekte Rückgabetypen und Parameter
 *  - Sinnvolle Rekursion (Basisfälle nicht vergessen!)
 *  - Varargs für variable Parameterlisten
 */
public class Lektion06_Aufgaben {

    // ============================================================
    //  AUFGABE 1 – Palindrom prüfen
    // ============================================================

    /**
     * Prüft, ob ein Text ein Palindrom ist.
     *
     * Ein Palindrom liest sich vorwärts und rückwärts gleich.
     * Gross- und Kleinschreibung werden IGNORIERT.
     * Leerzeichen werden IGNORIERT.
     *
     * Beispiele:
     *   istPalindrom("racecar")    → true
     *   istPalindrom("Anna")       → true   (Gross/Klein egal)
     *   istPalindrom("A man a plan a canal Panama") → true (Leerzeichen egal)
     *   istPalindrom("Hallo")      → false
     *   istPalindrom("")           → true   (leerer String gilt als Palindrom)
     *
     * Tipp:
     *   1. Wandle den Text in Kleinbuchstaben um (.toLowerCase())
     *   2. Entferne alle Leerzeichen (.replace(" ", ""))
     *   3. Vergleiche den String mit seiner Umkehrung
     *
     * @param text Der zu prüfende Text
     * @return true wenn der Text ein Palindrom ist
     */
    public static boolean istPalindrom(String text) {
        // TODO: Prüfe ob der Text ein Palindrom ist
        return false;
    }

    // ============================================================
    //  AUFGABE 2 – String umkehren
    // ============================================================

    /**
     * Kehrt einen String zeichenweise um.
     * Verwende KEINE StringBuilder.reverse()-Methode!
     *
     * Beispiele:
     *   umkehren("Hallo")  → "ollaH"
     *   umkehren("Java")   → "avaJ"
     *   umkehren("")       → ""
     *   umkehren("a")      → "a"
     *
     * Tipp: Gehe den String von hinten nach vorne durch
     *       (von Index length()-1 bis 0) und baue einen neuen String auf.
     *
     * @param text Der umzukehrende Text
     * @return Der Text in umgekehrter Reihenfolge
     */
    public static String umkehren(String text) {
        // TODO: Kehre den String um (ohne StringBuilder.reverse())
        return "";
    }

    // ============================================================
    //  AUFGABE 3 – Grösster gemeinsamer Teiler (GGT)
    // ============================================================

    /**
     * Berechnet den grössten gemeinsamen Teiler (GGT) zweier positiver
     * ganzer Zahlen mit dem Euklidischen Algorithmus (rekursiv).
     *
     * Euklidischer Algorithmus:
     *   ggT(a, 0) = a            (Basisfall)
     *   ggT(a, b) = ggT(b, a % b) (Rekursionsfall)
     *
     * Beispiele:
     *   ggT(12, 8) → 4
     *   ggT(9, 6)  → 3
     *   ggT(7, 3)  → 1   (teilerfremd)
     *   ggT(10, 5) → 5
     *   ggT(15, 0) → 15  (Basisfall)
     *
     * @param a Erste positive ganze Zahl
     * @param b Zweite nicht-negative ganze Zahl
     * @return Der grösste gemeinsame Teiler
     */
    public static int ggT(int a, int b) {
        // TODO: Implementiere den Euklidischen GGT-Algorithmus rekursiv
        return 0;
    }

    // ============================================================
    //  AUFGABE 4 – Potenz (rekursiv)
    // ============================================================

    /**
     * Berechnet basis hoch exponent rekursiv.
     * Verwende NICHT Math.pow()!
     *
     * Rekursive Definition:
     *   potenz(b, 0) = 1          (Basisfall: jede Zahl hoch 0 ist 1)
     *   potenz(b, e) = b × potenz(b, e-1)
     *
     * Beispiele:
     *   potenz(2, 0)  → 1
     *   potenz(2, 10) → 1024
     *   potenz(3, 4)  → 81
     *   potenz(5, 3)  → 125
     *
     * @param basis    Die Basis
     * @param exponent Der Exponent (>= 0)
     * @return basis^exponent
     */
    public static long potenz(int basis, int exponent) {
        // TODO: Berechne die Potenz rekursiv
        return 0L;
    }

    // ============================================================
    //  AUFGABE 5 – Vokale zählen
    // ============================================================

    /**
     * Zählt die Anzahl Vokale (a, e, i, o, u) in einem Text.
     * Gross- und Kleinschreibung werden IGNORIERT.
     *
     * Vokale: a, e, i, o, u (A, E, I, O, U)
     *
     * Beispiele:
     *   anzahlVokale("Hallo")         → 2   (a, o)
     *   anzahlVokale("Java")          → 2   (a, a)
     *   anzahlVokale("Rhythmus")      → 1   (u)
     *   anzahlVokale("AEIOU")         → 5
     *   anzahlVokale("xyz")           → 0
     *
     * Tipp: Wandle den String in Kleinbuchstaben um und überprüfe
     *       jedes Zeichen mit einer switch-Anweisung oder mit contains.
     *
     * @param text Der zu analysierende Text
     * @return Die Anzahl der Vokale
     */
    public static int anzahlVokale(String text) {
        // TODO: Zähle die Vokale im Text
        return 0;
    }

    // ============================================================
    //  AUFGABE 6 – Summe (Varargs)
    // ============================================================

    /**
     * Berechnet die Summe einer beliebigen Anzahl von int-Werten.
     * Verwendet Varargs, sodass die Methode mit beliebig vielen Parametern
     * aufgerufen werden kann.
     *
     * Beispiele:
     *   summe(1, 2, 3)           → 6
     *   summe(10, 20, 30, 40)    → 100
     *   summe(5)                 → 5
     *   summe()                  → 0   (keine Parameter)
     *
     * Tipp: Der Parameter "int... zahlen" ist intern ein Array –
     *       du kannst ihn wie ein normales Array behandeln.
     *
     * @param zahlen Beliebig viele int-Werte
     * @return Die Summe aller übergebenen Zahlen
     */
    public static int summe(int... zahlen) {
        // TODO: Summiere alle übergebenen Zahlen (Varargs)
        return 0;
    }
}

