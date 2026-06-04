package ch.diethelm.lektion16_dateiio;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.List;

/**
 * ============================================================
 *  AUFGABEN – Lektion 16: Datei-Ein-/Ausgabe
 * ============================================================
 *
 *  Implementiere alle Methoden korrekt.
 *  Verwende ausschliesslich java.nio.file (Path, Files).
 *  Alle IOException müssen korrekt behandelt oder weitergegeben werden.
 */
public class Lektion16_Aufgaben {

    // ============================================================
    //  AUFGABE 1 – Dateiinhalt als String lesen
    // ============================================================

    /**
     * Liest den gesamten Inhalt einer Datei als String zurück.
     * Die Datei ist mit UTF-8 kodiert.
     *
     * Falls die Datei nicht gefunden wird oder ein anderer Fehler
     * auftritt, wird eine IOException weitergegeben (throws).
     *
     * Tipp: Files.readString(pfad, StandardCharsets.UTF_8)
     *
     * @param pfad Der Pfad zur Datei
     * @return Der gesamte Dateiinhalt als String
     * @throws IOException Wenn die Datei nicht gelesen werden kann
     */
    public static String dateiLesen(Path pfad) throws IOException {
        // TODO: Lies den Dateiinhalt mit Files.readString()
        return "";
    }

    // ============================================================
    //  AUFGABE 2 – Alle Zeilen lesen
    // ============================================================

    /**
     * Liest alle Zeilen einer Datei und gibt sie als Liste zurück.
     * Die Datei ist mit UTF-8 kodiert.
     *
     * Tipp: Files.readAllLines(pfad, StandardCharsets.UTF_8)
     *
     * @param pfad Der Pfad zur Datei
     * @return Liste aller Zeilen der Datei
     * @throws IOException Wenn die Datei nicht gelesen werden kann
     */
    public static List<String> alleZeilenLesen(Path pfad) throws IOException {
        // TODO: Lies alle Zeilen mit Files.readAllLines()
        return List.of();
    }

    // ============================================================
    //  AUFGABE 3 – Inhalt in Datei schreiben
    // ============================================================

    /**
     * Schreibt den gegebenen Inhalt in die Datei.
     * Eine bereits vorhandene Datei wird ÜBERSCHRIEBEN.
     * Die Datei wird mit UTF-8 kodiert.
     *
     * Tipp: Files.writeString(pfad, inhalt, StandardCharsets.UTF_8)
     *
     * @param pfad   Der Pfad zur Zieldatei
     * @param inhalt Der zu schreibende Text
     * @throws IOException Wenn die Datei nicht geschrieben werden kann
     */
    public static void dateiSchreiben(Path pfad, String inhalt) throws IOException {
        // TODO: Schreibe den Inhalt mit Files.writeString()
    }

    // ============================================================
    //  AUFGABE 4 – Zeilen zählen
    // ============================================================

    /**
     * Zählt die Anzahl Zeilen in einer Datei.
     * Eine leere Datei hat 0 Zeilen.
     *
     * Tipp: Files.readAllLines(pfad).size()
     *       – oder: Files.lines(pfad).count()
     *
     * @param pfad Der Pfad zur Datei
     * @return Anzahl der Zeilen in der Datei
     * @throws IOException Wenn die Datei nicht gelesen werden kann
     */
    public static long zeilenZaehlen(Path pfad) throws IOException {
        // TODO: Zähle die Zeilen der Datei
        return 0;
    }

    // ============================================================
    //  AUFGABE 5 – Datei enthält Wort?
    // ============================================================

    /**
     * Prüft, ob ein bestimmtes Wort in der Datei vorkommt.
     * Die Suche ist CASE-SENSITIVE (Gross-/Kleinschreibung beachten).
     *
     * Beispiel: Datei enthält "Hallo Welt"
     *   enthaeltWort(pfad, "Hallo") → true
     *   enthaeltWort(pfad, "hallo") → false
     *   enthaeltWort(pfad, "Java")  → false
     *
     * Tipp: Lese den Dateiinhalt als String und prüfe mit .contains(wort)
     *
     * @param pfad Der Pfad zur Datei
     * @param wort Das gesuchte Wort
     * @return true wenn das Wort in der Datei vorkommt
     * @throws IOException Wenn die Datei nicht gelesen werden kann
     */
    public static boolean enthaeltWort(Path pfad, String wort) throws IOException {
        // TODO: Prüfe ob das Wort im Dateiinhalt vorkommt
        return false;
    }

    // ============================================================
    //  AUFGABE 6 – Zwei Dateien zusammenführen
    // ============================================================

    /**
     * Liest den Inhalt von zwei Dateien und schreibt beide Inhalte
     * hintereinander (mit einer Leerzeile dazwischen) in eine Zieldatei.
     *
     * Aufbau der Zieldatei:
     *   [Inhalt Datei 1]
     *   [Leerzeile]
     *   [Inhalt Datei 2]
     *
     * Tipp:
     *   1. Lese beide Dateien mit Files.readString()
     *   2. Kombiniere: inhalt1 + "\n" + inhalt2
     *   3. Schreibe mit Files.writeString()
     *
     * @param pfad1  Erste Quelldatei
     * @param pfad2  Zweite Quelldatei
     * @param ziel   Zieldatei (wird erstellt/überschrieben)
     * @throws IOException Wenn eine Datei nicht gelesen/geschrieben werden kann
     */
    public static void zusammenfuehren(Path pfad1, Path pfad2, Path ziel) throws IOException {
        // TODO: Lies beide Dateien und schreibe sie zusammen in die Zieldatei
    }
}

