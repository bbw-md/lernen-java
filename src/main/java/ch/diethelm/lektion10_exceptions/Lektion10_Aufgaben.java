package ch.diethelm.lektion10_exceptions;

/**
 * ============================================================
 *  AUFGABEN – Lektion 10: Exception Handling
 * ============================================================
 *
 *  Implementiere alle Methoden korrekt.
 *  Verwende try/catch, throw, throws und eigene Exceptions.
 */
public class Lektion10_Aufgaben {

    // ============================================================
    //  AUFGABE 1 – Sicheres Teilen
    // ============================================================

    /**
     * Teilt zwei Zahlen und gibt das Ergebnis zurück.
     *
     * Bei Division durch Null:
     *   - Wirf eine IllegalArgumentException mit der Nachricht:
     *     "Division durch Null ist nicht erlaubt."
     *
     * Beispiele:
     *   sicherTeilen(10.0, 2.0) → 5.0
     *   sicherTeilen(7.0, 2.0)  → 3.5
     *   sicherTeilen(5.0, 0.0)  → IllegalArgumentException wird geworfen
     *
     * @param zaehler  Der Zähler (Dividend)
     * @param nenner   Der Nenner (Divisor) – darf nicht 0 sein
     * @return Das Ergebnis der Division
     * @throws IllegalArgumentException wenn nenner == 0
     */
    public static double sicherTeilen(double zaehler, double nenner) {
        // TODO: Wirf IllegalArgumentException wenn nenner == 0, sonst dividiere
        return 0.0;
    }

    // ============================================================
    //  AUFGABE 2 – Sicheres Parsen
    // ============================================================

    /**
     * Wandelt einen String in eine Ganzzahl (int) um.
     *
     * Wenn der String keine gültige Zahl ist (NumberFormatException),
     * soll stattdessen der angegebene Standardwert zurückgegeben werden.
     *
     * Beispiele:
     *   sicherParsen("42", 0)   → 42
     *   sicherParsen("-7", 0)   → -7
     *   sicherParsen("abc", 0)  → 0   (kein gültiger int → Standardwert)
     *   sicherParsen("",  -1)   → -1  (kein gültiger int → Standardwert)
     *
     * Tipp: Verwende Integer.parseInt() in einem try/catch-Block.
     *
     * @param text           Der zu parsende String
     * @param standardwert   Wert der zurückgegeben wird, wenn Parsen fehlschlägt
     * @return Der geparste int-Wert oder der Standardwert bei Fehler
     */
    public static int sicherParsen(String text, int standardwert) {
        // TODO: Parse den String; bei Fehler gib den Standardwert zurück
        return 0;
    }

    // ============================================================
    //  AUFGABE 3 – Array-Zugriff mit Fehlerbehandlung
    // ============================================================

    /**
     * Gibt das Element an der angegebenen Position zurück.
     *
     * Bei ungültigem Index (ArrayIndexOutOfBoundsException):
     *   - Gib den Wert -1 zurück (als "Fehlermarkierung")
     *
     * Beispiele:
     *   sicherZugriff(new int[]{10, 20, 30}, 1)  → 20
     *   sicherZugriff(new int[]{10, 20, 30}, 5)  → -1  (Index ungültig)
     *   sicherZugriff(new int[]{10, 20, 30}, -1) → -1  (Index negativ)
     *
     * @param zahlen Das Array
     * @param index  Der gewünschte Index
     * @return Das Element bei gültigem Index, sonst -1
     */
    public static int sicherZugriff(int[] zahlen, int index) {
        // TODO: Greife auf das Element zu; bei Fehler gib -1 zurück
        return 0;
    }

    // ============================================================
    //  AUFGABE 4 – Altersvalidierung mit eigener Exception
    // ============================================================

    /**
     * Prüft, ob ein Alter gültig ist (0 bis 150).
     *
     * Bei ungültigem Alter:
     *   - Wirf eine IllegalArgumentException mit der Nachricht:
     *     "Ungültiges Alter: [alter]. Muss zwischen 0 und 150 liegen."
     *
     * Wenn gültig, gibt die Methode das Alter zurück.
     *
     * Beispiele:
     *   alterValidieren(25)  → 25
     *   alterValidieren(0)   → 0
     *   alterValidieren(150) → 150
     *   alterValidieren(-1)  → IllegalArgumentException
     *   alterValidieren(151) → IllegalArgumentException
     *
     * @param alter Das zu prüfende Alter
     * @return Das Alter, wenn gültig
     * @throws IllegalArgumentException wenn das Alter ausserhalb von 0–150 liegt
     */
    public static int alterValidieren(int alter) {
        // TODO: Validiere das Alter und wirf bei Fehler eine Exception
        return 0;
    }

    // ============================================================
    //  AUFGABE 5 – Konto abheben mit eigener Exception
    // ============================================================

    /**
     * Simuliert eine Kontoabbuchung.
     *
     * Wirft eine UnzureichendesGuthabenException wenn:
     *   - Das Guthaben kleiner ist als der gewünschte Betrag
     *
     * Gibt das verbleibende Guthaben zurück wenn erfolgreich.
     *
     * Beispiele:
     *   kontoAbheben(500.0, 200.0) → 300.0
     *   kontoAbheben(100.0, 200.0) → wirft UnzureichendesGuthabenException
     *
     * Tipp: Wirf: new UnzureichendesGuthabenException("...", fehlenderBetrag)
     *
     * @param guthaben  Aktuelles Guthaben
     * @param betrag    Abzuhebender Betrag
     * @return Verbleibendes Guthaben nach Abhebung
     * @throws UnzureichendesGuthabenException wenn Guthaben nicht reicht
     */
    public static double kontoAbheben(double guthaben, double betrag)
            throws UnzureichendesGuthabenException {
        // TODO: Hebe ab wenn möglich, wirf sonst die Exception
        return 0.0;
    }
}

