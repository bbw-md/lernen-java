package ch.diethelm.lektion12_strings;

/**
 * ============================================================
 *  AUFGABEN – Lektion 12: Strings & String-Methoden
 * ============================================================
 *
 *  Implementiere alle Methoden korrekt.
 *  Verwende die String-Methoden aus Lektion 12.
 */
public class Lektion12_Aufgaben {

    // ============================================================
    //  AUFGABE 1 – Wörter zählen
    // ============================================================

    /**
     * Zählt die Anzahl Wörter in einem Satz.
     *
     * Wörter sind durch Leerzeichen getrennt.
     * Führende/nachfolgende Leerzeichen werden ignoriert.
     * Mehrere Leerzeichen hintereinander zählen als ein Trenner.
     *
     * Beispiele:
     *   anzahlWoerter("Hallo Welt")        → 2
     *   anzahlWoerter("Java ist toll")     → 3
     *   anzahlWoerter("  Hallo   Welt  ")  → 2  (Leerzeichen egal)
     *   anzahlWoerter("")                  → 0
     *   anzahlWoerter("   ")               → 0  (nur Leerzeichen)
     *
     * Tipp: Verwende .trim() und dann .split("\\s+").
     *       Bei leerem String nach trim() → 0 zurückgeben.
     *
     * @param satz Der zu analysierende Satz
     * @return Anzahl der Wörter
     */
    public static int anzahlWoerter(String satz) {
        // TODO: Zähle die Wörter
        return 0;
    }

    // ============================================================
    //  AUFGABE 2 – Ersten Buchstaben gross schreiben
    // ============================================================

    /**
     * Schreibt den ersten Buchstaben eines Strings gross und alle
     * anderen klein (wie ein Titel-Wort).
     *
     * Beispiele:
     *   ersterGross("hallo")   → "Hallo"
     *   ersterGross("JAVA")    → "Java"
     *   ersterGross("a")       → "A"
     *   ersterGross("")        → ""
     *
     * Tipp: Verwende .substring(), .toUpperCase() und .toLowerCase().
     *
     * @param wort Das zu formatierende Wort
     * @return Das Wort mit grossem Anfangsbuchstaben
     */
    public static String ersterGross(String wort) {
        // TODO: Gib das Wort mit grossem Anfangsbuchstaben zurück
        return "";
    }

    // ============================================================
    //  AUFGABE 3 – E-Mail-Validierung
    // ============================================================

    /**
     * Prüft, ob ein String eine gültige E-Mail-Adresse ist.
     *
     * Eine E-Mail gilt als gültig, wenn:
     *   - Sie genau ein "@"-Zeichen enthält
     *   - Vor dem "@" mindestens ein Zeichen steht
     *   - Nach dem "@" mindestens ein Punkt (".")vorkommt
     *   - Nach dem letzten Punkt noch mindestens 2 Zeichen stehen
     *
     * Verwende für die Prüfung die Regex-Methode .matches():
     *   Muster: "[a-zA-Z0-9._%+\\-]+@[a-zA-Z0-9.\\-]+\\.[a-zA-Z]{2,}"
     *
     * Beispiele:
     *   istGueltigeEmail("user@example.com") → true
     *   istGueltigeEmail("name@firma.ch")    → true
     *   istGueltigeEmail("keinAt")           → false
     *   istGueltigeEmail("@domain.com")      → false
     *   istGueltigeEmail("user@")            → false
     *
     * @param email Die zu prüfende E-Mail-Adresse
     * @return true wenn die E-Mail gültig ist
     */
    public static boolean istGueltigeEmail(String email) {
        // TODO: Prüfe die E-Mail mit .matches() und dem Regex-Muster
        return false;
    }

    // ============================================================
    //  AUFGABE 4 – Vorkommen zählen
    // ============================================================

    /**
     * Zählt, wie oft ein Zeichen in einem String vorkommt.
     *
     * Beispiele:
     *   anzahlVorkommen("Hallo Welt", 'l') → 3
     *   anzahlVorkommen("aababc", 'a')     → 3
     *   anzahlVorkommen("Java", 'z')       → 0
     *   anzahlVorkommen("", 'a')           → 0
     *
     * Tipp: Gehe mit einer for-Schleife und charAt() durch den String.
     *
     * @param text   Der zu durchsuchende Text
     * @param zeichen Das zu suchende Zeichen
     * @return Anzahl der Vorkommen des Zeichens
     */
    public static int anzahlVorkommen(String text, char zeichen) {
        // TODO: Zähle das Zeichen im Text
        return 0;
    }

    // ============================================================
    //  AUFGABE 5 – String umdrehen mit StringBuilder
    // ============================================================

    /**
     * Kehrt einen String mit einem StringBuilder um.
     *
     * Beispiele:
     *   umkehrenMitSB("Hallo")  → "ollaH"
     *   umkehrenMitSB("Java")   → "avaJ"
     *   umkehrenMitSB("")       → ""
     *
     * Tipp: Erstelle einen StringBuilder, füge den Text hinzu (.append())
     *       und kehre ihn um (.reverse()). Dann .toString() aufrufen.
     *
     * @param text Der umzukehrende Text
     * @return Der umgekehrte Text
     */
    public static String umkehrenMitSB(String text) {
        // TODO: Kehre den String mit StringBuilder.reverse() um
        return "";
    }

    // ============================================================
    //  AUFGABE 6 – CSV-Zeile parsen
    // ============================================================

    /**
     * Liest eine CSV-Zeile und gibt die Werte in einem Array zurück.
     * CSV = Comma-Separated Values (durch Komma getrennte Werte).
     *
     * Führende und nachfolgende Leerzeichen pro Wert werden entfernt.
     *
     * Beispiele:
     *   csvParsen("Alice, 30, Zürich")    → ["Alice", "30", "Zürich"]
     *   csvParsen("Java,Python,C++")      → ["Java", "Python", "C++"]
     *   csvParsen("Einzelwert")           → ["Einzelwert"]
     *
     * Tipp: Verwende .split(",") und dann .trim() für jedes Element.
     *
     * @param zeile Die CSV-Zeile
     * @return Array mit den einzelnen, getrimmten Werten
     */
    public static String[] csvParsen(String zeile) {
        // TODO: Teile die Zeile auf und trimme jeden Wert
        return new String[0];
    }
}

