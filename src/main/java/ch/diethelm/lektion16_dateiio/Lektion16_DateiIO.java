package ch.diethelm.lektion16_dateiio;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.List;

/**
 * ============================================================
 *  LEKTION 16 – Datei-Ein-/Ausgabe (java.nio.file)
 * ============================================================
 *
 *  In dieser Lektion lernst du:
 *  - Path und Paths: Dateipfade darstellen und navigieren
 *  - Files: Dateien lesen, schreiben, prüfen, kopieren, löschen
 *  - Datei lesen: readString(), readAllLines()
 *  - Datei schreiben: writeString(), write(), StandardOpenOption
 *  - BufferedReader / BufferedWriter für grosse Dateien
 *  - try-with-resources: automatisches Schliessen von Ressourcen
 *  - Dateisystem navigieren: exists(), isDirectory(), size(), list()
 */
public class Lektion16_DateiIO {

    public static void main(String[] args) {
        starten();
    }

    public static void starten() {
        System.out.println("========================================");
        System.out.println("  LEKTION 16 – Datei-Ein-/Ausgabe (I/O)");
        System.out.println("========================================\n");

        pathDemo();
        dateiSchreibenDemo();
        dateiLesenDemo();
        bufferedIODemo();
        dateisystemDemo();
        fehlerbehandlungDemo();
    }

    // ============================================================
    //  1. PATH – Dateipfade darstellen
    // ============================================================

    static void pathDemo() {
        System.out.println("--- 1. Path – Dateipfade ---");
        System.out.println("  Path ist die moderne Darstellung von Dateipfaden (java.nio.file).\n");

        // Path erstellen
        Path absolut     = Path.of("/Users/demo/dokumente/datei.txt");
        Path relativ     = Path.of("src", "main", "java", "Main.java");
        Path nurDateiname = Path.of("README.md");

        System.out.println("Absoluter Pfad:   " + absolut);
        System.out.println("Relativer Pfad:   " + relativ);
        System.out.println("Nur Dateiname:    " + nurDateiname);

        // Pfad-Bestandteile
        System.out.println("\nPfad-Bestandteile von: " + absolut);
        System.out.println("  getFileName():  " + absolut.getFileName());
        System.out.println("  getParent():    " + absolut.getParent());
        System.out.println("  getRoot():      " + absolut.getRoot());
        System.out.println("  getNameCount(): " + absolut.getNameCount());

        // Pfade zusammensetzen
        Path basis  = Path.of("/home/user");
        Path komplett = basis.resolve("dokumente/brief.txt");
        System.out.println("\nresolve():        " + komplett);

        // Pfade relativieren
        Path von = Path.of("/home/user/bilder");
        Path zu  = Path.of("/home/user/dokumente/datei.txt");
        System.out.println("relativize():     " + von.relativize(zu));

        // Aktuelles Verzeichnis
        System.out.println("\nArbeitsverzeichnis: " + Path.of("").toAbsolutePath());
        System.out.println();
    }

    // ============================================================
    //  2. DATEIEN SCHREIBEN
    // ============================================================

    static void dateiSchreibenDemo() {
        System.out.println("--- 2. Dateien schreiben ---");

        Path tempDatei = Path.of(System.getProperty("java.io.tmpdir"), "lektion16_demo.txt");

        // writeString() – einfachste Methode (Java 11+)
        try {
            Files.writeString(tempDatei, "Hallo, Java-Welt!\nDies ist Zeile 2.\n",
                    StandardCharsets.UTF_8);
            System.out.println("Datei geschrieben: " + tempDatei);
        } catch (IOException e) {
            System.out.println("Fehler beim Schreiben: " + e.getMessage());
        }

        // Mit StandardOpenOption: Anhängen (APPEND), nicht überschreiben
        try {
            Files.writeString(tempDatei, "Zeile 3 – angehängt.\n",
                    StandardCharsets.UTF_8, StandardOpenOption.APPEND);
            System.out.println("Zeile angehängt (APPEND).");
        } catch (IOException e) {
            System.out.println("Fehler: " + e.getMessage());
        }

        // write() – Liste von Zeilen schreiben
        Path zeilenDatei = Path.of(System.getProperty("java.io.tmpdir"), "lektion16_zeilen.txt");
        try {
            List<String> zeilen = List.of("Erste Zeile", "Zweite Zeile", "Dritte Zeile");
            Files.write(zeilenDatei, zeilen, StandardCharsets.UTF_8);
            System.out.println("Zeilendatei geschrieben: " + zeilenDatei);
        } catch (IOException e) {
            System.out.println("Fehler: " + e.getMessage());
        }

        System.out.println();
    }

    // ============================================================
    //  3. DATEIEN LESEN
    // ============================================================

    static void dateiLesenDemo() {
        System.out.println("--- 3. Dateien lesen ---");

        Path tempDatei = Path.of(System.getProperty("java.io.tmpdir"), "lektion16_demo.txt");

        // readString() – gesamten Inhalt als String (Java 11+)
        try {
            String inhalt = Files.readString(tempDatei, StandardCharsets.UTF_8);
            System.out.println("readString():");
            System.out.println("  \"" + inhalt.replace("\n", "\\n\n   ").trim() + "\"");
        } catch (IOException e) {
            System.out.println("Fehler: " + e.getMessage());
        }

        // readAllLines() – alle Zeilen als List<String>
        Path zeilenDatei = Path.of(System.getProperty("java.io.tmpdir"), "lektion16_zeilen.txt");
        try {
            List<String> zeilen = Files.readAllLines(zeilenDatei, StandardCharsets.UTF_8);
            System.out.println("\nreadAllLines() – " + zeilen.size() + " Zeilen:");
            for (int i = 0; i < zeilen.size(); i++) {
                System.out.println("  Zeile " + (i + 1) + ": " + zeilen.get(i));
            }
        } catch (IOException e) {
            System.out.println("Fehler: " + e.getMessage());
        }

        // lines() – Stream von Zeilen (ideal für grosse Dateien)
        try {
            System.out.println("\nlines() als Stream – Zeilen mit 'Zeile':");
            Files.lines(zeilenDatei, StandardCharsets.UTF_8)
                    .filter(z -> z.contains("Zeile"))
                    .forEach(z -> System.out.println("  → " + z));
        } catch (IOException e) {
            System.out.println("Fehler: " + e.getMessage());
        }

        System.out.println();
    }

    // ============================================================
    //  4. BUFFEREDREADER / BUFFEREDWRITER
    // ============================================================

    static void bufferedIODemo() {
        System.out.println("--- 4. BufferedReader & BufferedWriter ---");
        System.out.println("  Ideal für sehr grosse Dateien oder Zeile-für-Zeile-Verarbeitung.\n");

        Path datei = Path.of(System.getProperty("java.io.tmpdir"), "lektion16_buffered.txt");

        // BufferedWriter – Datei zeilenweise schreiben
        // try-with-resources: schliesst den Writer AUTOMATISCH (auch bei Fehler!)
        try (BufferedWriter writer = Files.newBufferedWriter(datei, StandardCharsets.UTF_8)) {
            for (int i = 1; i <= 5; i++) {
                writer.write("Zeile " + i + ": Inhalt der Zeile.");
                writer.newLine();  // plattformunabhängiger Zeilenumbruch
            }
            System.out.println("Buffered geschrieben: " + datei);
        } catch (IOException e) {
            System.out.println("Schreibfehler: " + e.getMessage());
        }

        // BufferedReader – Datei zeilenweise lesen
        try (BufferedReader reader = Files.newBufferedReader(datei, StandardCharsets.UTF_8)) {
            String zeile;
            System.out.println("Buffered gelesen:");
            while ((zeile = reader.readLine()) != null) {  // null = Dateiende
                System.out.println("  " + zeile);
            }
        } catch (IOException e) {
            System.out.println("Lesefehler: " + e.getMessage());
        }

        System.out.println();
    }

    // ============================================================
    //  5. DATEISYSTEM-OPERATIONEN
    // ============================================================

    static void dateisystemDemo() {
        System.out.println("--- 5. Dateisystem-Operationen ---");

        Path tempDatei = Path.of(System.getProperty("java.io.tmpdir"), "lektion16_demo.txt");
        Path tempDir   = Path.of(System.getProperty("java.io.tmpdir"));

        // Existenz und Typ prüfen
        System.out.println("Datei existiert:      " + Files.exists(tempDatei));
        System.out.println("Ist Verzeichnis:      " + Files.isDirectory(tempDatei));
        System.out.println("Ist Datei:            " + Files.isRegularFile(tempDatei));
        System.out.println("Lesbar:               " + Files.isReadable(tempDatei));
        System.out.println("Schreibbar:           " + Files.isWritable(tempDatei));

        // Dateigrösse
        try {
            long groesse = Files.size(tempDatei);
            System.out.println("Dateigrösse:          " + groesse + " Bytes");
        } catch (IOException e) {
            System.out.println("Fehler: " + e.getMessage());
        }

        // Datei kopieren
        Path kopie = Path.of(System.getProperty("java.io.tmpdir"), "lektion16_kopie.txt");
        try {
            Files.copy(tempDatei, kopie, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Kopiert nach:         " + kopie.getFileName());
        } catch (IOException e) {
            System.out.println("Kopierfehler: " + e.getMessage());
        }

        // Verzeichnis erstellen
        Path neuesVerzeichnis = Path.of(System.getProperty("java.io.tmpdir"), "lektion16_ordner");
        try {
            Files.createDirectories(neuesVerzeichnis);
            System.out.println("Verzeichnis erstellt: " + neuesVerzeichnis.getFileName());
        } catch (IOException e) {
            System.out.println("Fehler: " + e.getMessage());
        }

        // Datei löschen
        try {
            Files.deleteIfExists(kopie);
            System.out.println("Kopie gelöscht:       " + kopie.getFileName());
        } catch (IOException e) {
            System.out.println("Löschfehler: " + e.getMessage());
        }

        System.out.println();
    }

    // ============================================================
    //  6. FEHLERBEHANDLUNG BEI I/O
    // ============================================================

    static void fehlerbehandlungDemo() {
        System.out.println("--- 6. Fehlerbehandlung bei I/O ---");
        System.out.println("  IOException muss immer behandelt werden (checked Exception).\n");

        Path nichtVorhanden = Path.of("/pfad/der/nicht/existiert/datei.txt");

        // IOException abfangen
        try {
            String inhalt = Files.readString(nichtVorhanden);
            System.out.println(inhalt);
        } catch (NoSuchFileException e) {
            System.out.println("Datei nicht gefunden: " + e.getFile());
        } catch (IOException e) {
            System.out.println("I/O-Fehler: " + e.getMessage());
        }

        // Files.exists() – sicheres Prüfen vor dem Lesen
        if (Files.exists(nichtVorhanden)) {
            System.out.println("Datei vorhanden – lese sie...");
        } else {
            System.out.println("Datei existiert nicht – überspringe.");
        }

        // Sicheres Lesen mit Standardwert
        String inhalt = leseSicher(nichtVorhanden, "Standardinhalt");
        System.out.println("Sicher gelesen:   \"" + inhalt + "\"");

        System.out.println();
        System.out.println("✅ Lektion 16 abgeschlossen!\n");
    }

    /**
     * Hilfsmethode: Liest eine Datei und gibt bei Fehler einen Standardwert zurück.
     */
    static String leseSicher(Path datei, String standard) {
        try {
            return Files.readString(datei, StandardCharsets.UTF_8);
        } catch (IOException e) {
            return standard;
        }
    }
}

