package ch.diethelm.lektion07_oop;

/**
 * ============================================================
 *  AUFGABEN – Lektion 07: OOP-Grundlagen (Übersicht)
 * ============================================================
 *
 *  Diese Lektion besteht aus DREI Klassen, die du implementieren musst:
 *
 *  ┌──────────────────────────────────────────────────────────┐
 *  │  AUFGABE A: Bankkonto.java                               │
 *  │  Implementiere ein Bankkonto mit:                        │
 *  │  - IBAN, Inhaber, Guthaben (private)                     │
 *  │  - einzahlen(double) und abheben(double)                 │
 *  │  - Getter-Methoden und toString()                        │
 *  ├──────────────────────────────────────────────────────────┤
 *  │  AUFGABE B: Rechteck.java                                │
 *  │  Implementiere ein Rechteck mit:                         │
 *  │  - Breite und Höhe (private, mit Validierung)            │
 *  │  - flaeche(), umfang(), istQuadrat()                     │
 *  │  - Getter, Setter und toString()                         │
 *  ├──────────────────────────────────────────────────────────┤
 *  │  AUFGABE C: Student.java                                 │
 *  │  Implementiere einen Studenten mit:                      │
 *  │  - Name, Matrikelnummer, Notenliste (private)            │
 *  │  - noteHinzufuegen(double) mit Validierung               │
 *  │  - notendurchschnitt(), hatBestanden()                   │
 *  └──────────────────────────────────────────────────────────┘
 *
 *  Die Tests in Lektion07Test prüfen alle drei Klassen automatisch.
 *
 *  Hinweis: Diese Klasse muss selbst NICHT verändert werden.
 *  Sie dient nur als Beschreibung und Einstiegspunkt.
 */
public class Lektion07_Aufgaben {

    /** Zeigt eine Übersicht der Aufgaben an. */
    public static void aufgabenAnzeigen() {
        System.out.println("==============================================");
        System.out.println("  LEKTION 07 – Aufgaben: OOP-Grundlagen");
        System.out.println("==============================================");
        System.out.println("  A) Bankkonto.java implementieren");
        System.out.println("  B) Rechteck.java implementieren");
        System.out.println("  C) Student.java implementieren");
        System.out.println("  --> Tests ausführen: mvn test");
        System.out.println("==============================================");
    }
}

