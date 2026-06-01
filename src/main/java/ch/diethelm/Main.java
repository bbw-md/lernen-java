package ch.diethelm;

import ch.diethelm.lektion01_grundlagen.Lektion01_Grundlagen;
import ch.diethelm.lektion02_operatoren.Lektion02_Operatoren;
import ch.diethelm.lektion03_kontrollstrukturen.Lektion03_Kontrollstrukturen;
import ch.diethelm.lektion04_schleifen.Lektion04_Schleifen;
import ch.diethelm.lektion05_arrays.Lektion05_Arrays;
import ch.diethelm.lektion06_methoden.Lektion06_Methoden;
import ch.diethelm.lektion07_oop.Lektion07_OOP_Grundlagen;
import ch.diethelm.lektion08_vererbung.Lektion08_Vererbung;
import ch.diethelm.lektion09_interfaces.Lektion09_Interfaces;
import ch.diethelm.lektion10_exceptions.Lektion10_Exceptions;
import ch.diethelm.lektion11_collections.Lektion11_Collections;
import ch.diethelm.lektion12_strings.Lektion12_Strings;

import java.util.Scanner;

/**
 * ╔══════════════════════════════════════════════════════════════╗
 * ║              JAVA LERNPROJEKT – by Mike Diethelm            ║
 * ║                                                              ║
 * ║  Dieses Projekt führt dich Schritt für Schritt durch die    ║
 * ║  wichtigsten Grundlagen der Java-Programmierung.            ║
 * ║                                                              ║
 * ║  Struktur:                                                   ║
 * ║  Lektion 01 – Variablen & Datentypen                        ║
 * ║  Lektion 02 – Operatoren                                    ║
 * ║  Lektion 03 – Kontrollstrukturen (if/else, switch)          ║
 * ║  Lektion 04 – Schleifen (for, while, do-while)              ║
 * ║  Lektion 05 – Arrays                                        ║
 * ║  Lektion 06 – Methoden                                      ║
 * ║  Lektion 07 – OOP Grundlagen (Klassen & Objekte)            ║
 * ║  Lektion 08 – Vererbung (Inheritance)                       ║
 * ║  Lektion 09 – Interfaces & Abstrakte Klassen                ║
 * ║  Lektion 10 – Exception Handling                            ║
 * ║  Lektion 11 – Collections (ArrayList, HashMap, HashSet)     ║
 * ║  Lektion 12 – Strings & String-Methoden                     ║
 * ╚══════════════════════════════════════════════════════════════╝
 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        druckeBegruessung();

        boolean läuft = true;
        while (läuft) {
            druckeMenue();
            System.out.print("  Deine Auswahl: ");

            String eingabe = scanner.nextLine().trim();
            System.out.println();

            switch (eingabe) {
                case "1"  -> Lektion01_Grundlagen.starten();
                case "2"  -> Lektion02_Operatoren.starten();
                case "3"  -> Lektion03_Kontrollstrukturen.starten();
                case "4"  -> Lektion04_Schleifen.starten();
                case "5"  -> Lektion05_Arrays.starten();
                case "6"  -> Lektion06_Methoden.starten();
                case "7"  -> Lektion07_OOP_Grundlagen.starten();
                case "8"  -> Lektion08_Vererbung.starten();
                case "9"  -> Lektion09_Interfaces.starten();
                case "10" -> Lektion10_Exceptions.starten();
                case "11" -> Lektion11_Collections.starten();
                case "12" -> Lektion12_Strings.starten();
                case "a", "A" -> alleKtionenAusfuehren();
                case "0", "q", "Q" -> {
                    System.out.println("  Auf Wiedersehen! Viel Erfolg beim Programmieren! 👋");
                    System.out.println();
                    läuft = false;
                }
                default -> System.out.println("  ⚠️  Ungültige Eingabe. Bitte eine Zahl von 1–12 eingeben.\n");
            }

            if (läuft && !eingabe.equalsIgnoreCase("a")) {
                System.out.println("  Drücke [Enter] um zum Menü zurückzukehren...");
                scanner.nextLine();
                System.out.println();
            }
        }

        scanner.close();
    }

    private static void alleKtionenAusfuehren() {
        System.out.println("════════════════════════════════════════════════════════");
        System.out.println("  ALLE LEKTIONEN WERDEN NACHEINANDER AUSGEFÜHRT");
        System.out.println("════════════════════════════════════════════════════════\n");

        Lektion01_Grundlagen.starten();
        Lektion02_Operatoren.starten();
        Lektion03_Kontrollstrukturen.starten();
        Lektion04_Schleifen.starten();
        Lektion05_Arrays.starten();
        Lektion06_Methoden.starten();
        Lektion07_OOP_Grundlagen.starten();
        Lektion08_Vererbung.starten();
        Lektion09_Interfaces.starten();
        Lektion10_Exceptions.starten();
        Lektion11_Collections.starten();
        Lektion12_Strings.starten();

        System.out.println("════════════════════════════════════════════════════════");
        System.out.println("  🎉 ALLE 12 LEKTIONEN ERFOLGREICH ABGESCHLOSSEN!");
        System.out.println("════════════════════════════════════════════════════════\n");
    }

    private static void druckeBegruessung() {
        System.out.println();
        System.out.println("  ╔══════════════════════════════════════════════════════╗");
        System.out.println("  ║         ☕  JAVA LERNPROJEKT – Mike Diethelm  ☕     ║");
        System.out.println("  ║                                                      ║");
        System.out.println("  ║  Willkommen! Dieses Projekt lehrt dir die           ║");
        System.out.println("  ║  Grundlagen der Java-Programmierung.                ║");
        System.out.println("  ║                                                      ║");
        System.out.println("  ║  Wähle im Menü eine Lektion oder starte alle.       ║");
        System.out.println("  ╚══════════════════════════════════════════════════════╝");
        System.out.println();
    }

    private static void druckeMenue() {
        System.out.println("  ┌─────────────────────────────────────────────────────┐");
        System.out.println("  │                    LEKTIONEN                         │");
        System.out.println("  ├─────────────────────────────────────────────────────┤");
        System.out.println("  │   1  │ Variablen & Datentypen                       │");
        System.out.println("  │   2  │ Operatoren                                   │");
        System.out.println("  │   3  │ Kontrollstrukturen (if/else, switch)         │");
        System.out.println("  │   4  │ Schleifen (for, while, do-while)             │");
        System.out.println("  │   5  │ Arrays                                       │");
        System.out.println("  │   6  │ Methoden                                     │");
        System.out.println("  │   7  │ OOP Grundlagen (Klassen & Objekte)           │");
        System.out.println("  │   8  │ Vererbung (Inheritance)                      │");
        System.out.println("  │   9  │ Interfaces & Abstrakte Klassen               │");
        System.out.println("  │  10  │ Exception Handling                           │");
        System.out.println("  │  11  │ Collections (ArrayList, HashMap, HashSet)    │");
        System.out.println("  │  12  │ Strings & String-Methoden                   │");
        System.out.println("  ├─────────────────────────────────────────────────────┤");
        System.out.println("  │   A  │ Alle Lektionen nacheinander ausführen        │");
        System.out.println("  │   0  │ Beenden                                      │");
        System.out.println("  └─────────────────────────────────────────────────────┘");
    }
}
