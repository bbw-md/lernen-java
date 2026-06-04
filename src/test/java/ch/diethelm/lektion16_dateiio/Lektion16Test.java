package ch.diethelm.lektion16_dateiio;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Lektion 16 – Datei-Ein-/Ausgabe")
class Lektion16Test {

    // @TempDir erstellt automatisch ein temporäres Verzeichnis für jeden Test
    // und löscht es danach wieder. Ideal für Datei-Tests!
    @TempDir
    Path tempDir;

    // ============================================================
    //  Tests für Aufgabe 1: dateiLesen
    // ============================================================

    @Test
    @DisplayName("A1: dateiLesen – Dateiinhalt wird korrekt zurückgegeben")
    void dateiLesen_normal() throws IOException {
        Path datei = tempDir.resolve("test.txt");
        Files.writeString(datei, "Hallo, Welt!", StandardCharsets.UTF_8);

        String ergebnis = Lektion16_Aufgaben.dateiLesen(datei);
        assertEquals("Hallo, Welt!", ergebnis);
    }

    @Test
    @DisplayName("A1: dateiLesen – mehrzeiliger Inhalt")
    void dateiLesen_mehrzeilig() throws IOException {
        Path datei = tempDir.resolve("mehrzeilig.txt");
        String inhalt = "Zeile 1\nZeile 2\nZeile 3";
        Files.writeString(datei, inhalt, StandardCharsets.UTF_8);

        String ergebnis = Lektion16_Aufgaben.dateiLesen(datei);
        assertEquals(inhalt, ergebnis);
    }

    @Test
    @DisplayName("A1: dateiLesen – nicht existierende Datei wirft IOException")
    void dateiLesen_nichtVorhanden() {
        Path nichtVorhanden = tempDir.resolve("existiert_nicht.txt");
        assertThrows(IOException.class,
                () -> Lektion16_Aufgaben.dateiLesen(nichtVorhanden),
                "Bei fehlender Datei muss eine IOException geworfen werden");
    }

    // ============================================================
    //  Tests für Aufgabe 2: alleZeilenLesen
    // ============================================================

    @Test
    @DisplayName("A2: alleZeilenLesen – korrekte Anzahl und Inhalt der Zeilen")
    void alleZeilenLesen_normal() throws IOException {
        Path datei = tempDir.resolve("zeilen.txt");
        Files.write(datei, List.of("Erste", "Zweite", "Dritte"), StandardCharsets.UTF_8);

        List<String> zeilen = Lektion16_Aufgaben.alleZeilenLesen(datei);
        assertEquals(3, zeilen.size());
        assertEquals("Erste",  zeilen.get(0));
        assertEquals("Zweite", zeilen.get(1));
        assertEquals("Dritte", zeilen.get(2));
    }

    @Test
    @DisplayName("A2: alleZeilenLesen – leere Datei ergibt leere Liste")
    void alleZeilenLesen_leere_datei() throws IOException {
        Path datei = tempDir.resolve("leer.txt");
        Files.writeString(datei, "", StandardCharsets.UTF_8);

        List<String> zeilen = Lektion16_Aufgaben.alleZeilenLesen(datei);
        assertTrue(zeilen.isEmpty(), "Leere Datei soll leere Liste liefern");
    }

    // ============================================================
    //  Tests für Aufgabe 3: dateiSchreiben
    // ============================================================

    @Test
    @DisplayName("A3: dateiSchreiben – Inhalt wird korrekt geschrieben")
    void dateiSchreiben_normal() throws IOException {
        Path datei = tempDir.resolve("ausgabe.txt");
        Lektion16_Aufgaben.dateiSchreiben(datei, "Test-Inhalt");

        String gelesen = Files.readString(datei, StandardCharsets.UTF_8);
        assertEquals("Test-Inhalt", gelesen);
    }

    @Test
    @DisplayName("A3: dateiSchreiben – bestehende Datei wird überschrieben")
    void dateiSchreiben_ueberschreiben() throws IOException {
        Path datei = tempDir.resolve("ueberschreiben.txt");
        Files.writeString(datei, "Alter Inhalt", StandardCharsets.UTF_8);

        Lektion16_Aufgaben.dateiSchreiben(datei, "Neuer Inhalt");

        String gelesen = Files.readString(datei, StandardCharsets.UTF_8);
        assertEquals("Neuer Inhalt", gelesen,
                "Die Datei soll mit dem neuen Inhalt überschrieben worden sein");
    }

    @Test
    @DisplayName("A3: dateiSchreiben – Datei wird erstellt wenn sie nicht existiert")
    void dateiSchreiben_neueDatei() throws IOException {
        Path datei = tempDir.resolve("neu.txt");
        assertFalse(Files.exists(datei), "Datei darf vorher nicht existieren");

        Lektion16_Aufgaben.dateiSchreiben(datei, "Inhalt");
        assertTrue(Files.exists(datei), "Datei soll nach dem Schreiben existieren");
    }

    // ============================================================
    //  Tests für Aufgabe 4: zeilenZaehlen
    // ============================================================

    @Test
    @DisplayName("A4: zeilenZaehlen – 3 Zeilen werden korrekt gezählt")
    void zeilenZaehlen_drei() throws IOException {
        Path datei = tempDir.resolve("drei.txt");
        Files.write(datei, List.of("A", "B", "C"), StandardCharsets.UTF_8);

        assertEquals(3L, Lektion16_Aufgaben.zeilenZaehlen(datei));
    }

    @Test
    @DisplayName("A4: zeilenZaehlen – eine Zeile")
    void zeilenZaehlen_eine() throws IOException {
        Path datei = tempDir.resolve("eine.txt");
        Files.writeString(datei, "Nur eine Zeile", StandardCharsets.UTF_8);

        assertEquals(1L, Lektion16_Aufgaben.zeilenZaehlen(datei));
    }

    @Test
    @DisplayName("A4: zeilenZaehlen – leere Datei = 0 Zeilen")
    void zeilenZaehlen_leer() throws IOException {
        Path datei = tempDir.resolve("leer.txt");
        Files.writeString(datei, "", StandardCharsets.UTF_8);

        assertEquals(0L, Lektion16_Aufgaben.zeilenZaehlen(datei));
    }

    // ============================================================
    //  Tests für Aufgabe 5: enthaeltWort
    // ============================================================

    @Test
    @DisplayName("A5: enthaeltWort – Wort ist vorhanden → true")
    void enthaeltWort_vorhanden() throws IOException {
        Path datei = tempDir.resolve("wort.txt");
        Files.writeString(datei, "Hallo Welt, Java ist toll!", StandardCharsets.UTF_8);

        assertTrue(Lektion16_Aufgaben.enthaeltWort(datei, "Java"));
        assertTrue(Lektion16_Aufgaben.enthaeltWort(datei, "Hallo"));
    }

    @Test
    @DisplayName("A5: enthaeltWort – Wort nicht vorhanden → false")
    void enthaeltWort_nichtVorhanden() throws IOException {
        Path datei = tempDir.resolve("keinwort.txt");
        Files.writeString(datei, "Hallo Welt", StandardCharsets.UTF_8);

        assertFalse(Lektion16_Aufgaben.enthaeltWort(datei, "Python"));
    }

    @Test
    @DisplayName("A5: enthaeltWort – Gross-/Kleinschreibung wird beachtet")
    void enthaeltWort_caseSensitive() throws IOException {
        Path datei = tempDir.resolve("case.txt");
        Files.writeString(datei, "Hallo Welt", StandardCharsets.UTF_8);

        assertTrue(Lektion16_Aufgaben.enthaeltWort(datei, "Hallo"),
                "'Hallo' soll gefunden werden");
        assertFalse(Lektion16_Aufgaben.enthaeltWort(datei, "hallo"),
                "'hallo' (Kleinschreibung) soll NICHT gefunden werden");
    }

    // ============================================================
    //  Tests für Aufgabe 6: zusammenfuehren
    // ============================================================

    @Test
    @DisplayName("A6: zusammenfuehren – beide Inhalte landen in der Zieldatei")
    void zusammenfuehren_normal() throws IOException {
        Path datei1 = tempDir.resolve("quelle1.txt");
        Path datei2 = tempDir.resolve("quelle2.txt");
        Path ziel   = tempDir.resolve("ziel.txt");

        Files.writeString(datei1, "Inhalt von Datei 1", StandardCharsets.UTF_8);
        Files.writeString(datei2, "Inhalt von Datei 2", StandardCharsets.UTF_8);

        Lektion16_Aufgaben.zusammenfuehren(datei1, datei2, ziel);

        assertTrue(Files.exists(ziel), "Zieldatei muss erstellt werden");
        String inhalt = Files.readString(ziel, StandardCharsets.UTF_8);
        assertTrue(inhalt.contains("Inhalt von Datei 1"),
                "Inhalt der ersten Datei muss vorhanden sein");
        assertTrue(inhalt.contains("Inhalt von Datei 2"),
                "Inhalt der zweiten Datei muss vorhanden sein");
    }

    @Test
    @DisplayName("A6: zusammenfuehren – Inhalt von Datei 1 kommt zuerst")
    void zusammenfuehren_reihenfolge() throws IOException {
        Path datei1 = tempDir.resolve("q1.txt");
        Path datei2 = tempDir.resolve("q2.txt");
        Path ziel   = tempDir.resolve("z.txt");

        Files.writeString(datei1, "ANFANG", StandardCharsets.UTF_8);
        Files.writeString(datei2, "ENDE",   StandardCharsets.UTF_8);

        Lektion16_Aufgaben.zusammenfuehren(datei1, datei2, ziel);

        String inhalt = Files.readString(ziel, StandardCharsets.UTF_8);
        int posAnfang = inhalt.indexOf("ANFANG");
        int posEnde   = inhalt.indexOf("ENDE");
        assertTrue(posAnfang < posEnde,
                "Inhalt aus Datei 1 (ANFANG) muss vor Inhalt aus Datei 2 (ENDE) stehen");
    }
}

