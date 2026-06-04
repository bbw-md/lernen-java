package ch.diethelm.lektion02_operatoren;

/**
 * ============================================================
 *  AUFGABEN – Lektion 02: Operatoren
 * ============================================================
 *
 *  Implementiere alle Methoden, die mit "TODO" markiert sind.
 *  Verwende dabei die Operatoren, die du in Lektion 02 gelernt hast:
 *  arithmetische Operatoren, Vergleichsoperatoren, logische Operatoren
 *  und den ternären Operator.
 */
public class Lektion02_Aufgaben {

    // ============================================================
    //  AUFGABE 1 – Gerade oder ungerade?
    // ============================================================

    /**
     * Prüft, ob eine ganze Zahl gerade (durch 2 teilbar) ist.
     *
     * Tipp: Verwende den Modulo-Operator (%).
     *       Eine Zahl ist gerade, wenn ihr Rest bei Division durch 2 gleich 0 ist.
     *
     * Beispiele:
     *   istGerade(4)  → true
     *   istGerade(7)  → false
     *   istGerade(0)  → true
     *   istGerade(-6) → true
     *
     * @param zahl Die zu prüfende Zahl
     * @return true wenn die Zahl gerade ist, sonst false
     */
    public static boolean istGerade(int zahl) {
        // TODO: Gib true zurück, wenn die Zahl gerade ist
        return zahl % 2 == 0;
    }

    // ============================================================
    //  AUFGABE 2 – Maximum von zwei Zahlen (mit ternärem Operator)
    // ============================================================

    /**
     * Gibt die grössere von zwei ganzen Zahlen zurück.
     * Verwende dafür den ternären Operator (? :), NICHT Math.max().
     *
     * Ternärer Operator: (Bedingung) ? Wert_wenn_true : Wert_wenn_false
     *
     * Beispiele:
     *   maximum(3, 7)   → 7
     *   maximum(10, 10) → 10
     *   maximum(-1, -5) → -1
     *
     * @param a Erste Zahl
     * @param b Zweite Zahl
     * @return Die grössere der beiden Zahlen
     */
    public static int maximum(int a, int b) {
        // TODO: Gib das Maximum zurück – verwende den ternären Operator!
        return (a > b) ? a : b;
    }

    // ============================================================
    //  AUFGABE 3 – Divisions-Rest (Modulo)
    // ============================================================

    /**
     * Berechnet den Rest einer ganzzahligen Division (Modulo).
     *
     * Beispiele:
     *   rest(17, 5) → 2   (17 = 3 × 5 + 2)
     *   rest(10, 3) → 1
     *   rest(8, 4)  → 0   (aufgeht)
     *
     * @param dividend Die zu teilende Zahl
     * @param divisor  Der Teiler (darf nicht 0 sein)
     * @return Der Rest der Division
     */
    public static int rest(int dividend, int divisor) {
        // TODO: Gib den Rest der Division zurück
        return 0;
    }

    // ============================================================
    //  AUFGABE 4 – Volljährig mit Ausweis?
    // ============================================================

    /**
     * Prüft, ob eine Person Zutritt erhält.
     * Zutritt wird gewährt, wenn:
     *   - Die Person mindestens 18 Jahre alt ist UND
     *   - Sie einen gültigen Ausweis hat.
     *
     * Tipp: Verwende den logischen UND-Operator (&&).
     *
     * Beispiele:
     *   zutrittsErlaubt(20, true)  → true
     *   zutrittsErlaubt(16, true)  → false  (zu jung)
     *   zutrittsErlaubt(25, false) → false  (kein Ausweis)
     *   zutrittsErlaubt(17, false) → false
     *
     * @param alter     Das Alter der Person
     * @param hatAusweis true wenn die Person einen Ausweis besitzt
     * @return true wenn Zutritt erlaubt ist
     */
    public static boolean zutrittsErlaubt(int alter, boolean hatAusweis) {
        // TODO: Gib true zurück, wenn die Person volljährig UND im Besitz eines Ausweises ist
        return false;
    }

    // ============================================================
    //  AUFGABE 5 – Ist die Zahl im Bereich?
    // ============================================================

    /**
     * Prüft, ob eine Zahl im angegebenen Bereich liegt (inklusive Grenzen).
     *
     * Beispiele:
     *   imBereich(5, 1, 10)  → true
     *   imBereich(0, 1, 10)  → false
     *   imBereich(10, 1, 10) → true  (Grenze ist inklusive)
     *   imBereich(11, 1, 10) → false
     *
     * Tipp: Verwende && für beide Bedingungen.
     *
     * @param zahl Die zu prüfende Zahl
     * @param min  Die untere Grenze (inklusive)
     * @param max  Die obere Grenze (inklusive)
     * @return true wenn min <= zahl <= max
     */
    public static boolean imBereich(int zahl, int min, int max) {
        // TODO: Gib true zurück, wenn min <= zahl <= max gilt
        return false;
    }

    // ============================================================
    //  AUFGABE 6 – Vorzeichen bestimmen
    // ============================================================

    /**
     * Gibt das Vorzeichen einer Zahl als Text zurück.
     *
     * Beispiele:
     *   vorzeichen(42)  → "positiv"
     *   vorzeichen(-7)  → "negativ"
     *   vorzeichen(0)   → "null"
     *
     * Tipp: Verwende den ternären Operator – du kannst ihn verschachteln.
     *
     * @param zahl Die zu prüfende Zahl
     * @return "positiv", "negativ" oder "null"
     */
    public static String vorzeichen(int zahl) {
        // TODO: Gib das Vorzeichen als String zurück
        return "";
    }
}

