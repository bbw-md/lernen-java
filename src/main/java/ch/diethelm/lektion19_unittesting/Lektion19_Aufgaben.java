package ch.diethelm.lektion19_unittesting;

import java.util.List;
import java.util.stream.Collectors;

/**
 * ============================================================
 *  AUFGABEN – Lektion 19: Unit Testing
 * ============================================================
 *
 *  Diese Klasse enthält bereits implementierte Methoden.
 *  Deine Aufgabe: Schreibe Tests dafür in Lektion19Test.java!
 *
 *  Lernziel: Du lernst, wie man für eine gegebene Klasse
 *  vollständige, sinnvolle JUnit-5-Tests schreibt.
 *
 *  ALLE METHODEN SIND BEREITS IMPLEMENTIERT.
 *  Du musst hier NICHTS ändern.
 */
public class Lektion19_Aufgaben {

    // ============================================================
    //  Klasse: Textverarbeitung
    //  → Schreibe Tests dafür in Lektion19Test als @Nested TextverarbeitungTest
    // ============================================================

    public static class Textverarbeitung {

        /**
         * Zählt die Anzahl Wörter in einem Text.
         * Wörter sind durch Leerzeichen getrennt.
         * Leere Strings und nur-Leerzeichen-Strings geben 0 zurück.
         */
        public int anzahlWoerter(String text) {
            if (text == null || text.isBlank()) return 0;
            return text.trim().split("\\s+").length;
        }

        /**
         * Kehrt einen String zeichenweise um.
         * Null-Eingabe gibt leeren String zurück.
         */
        public String umkehren(String text) {
            if (text == null) return "";
            return new StringBuilder(text).reverse().toString();
        }

        /**
         * Prüft ob ein String ein Palindrom ist (ignoriert Gross-/Kleinschreibung).
         * Beispiele: "Racecar" → true, "Java" → false
         */
        public boolean istPalindrom(String text) {
            if (text == null) return false;
            String klein = text.toLowerCase();
            return klein.equals(new StringBuilder(klein).reverse().toString());
        }

        /**
         * Zählt wie oft ein Zeichen im Text vorkommt.
         */
        public int zeichenVorkommen(String text, char zeichen) {
            if (text == null) return 0;
            return (int) text.chars().filter(c -> c == zeichen).count();
        }

        /**
         * Gibt den längsten Wort im Text zurück.
         * Bei Gleichstand wird das erste genommen.
         * Leerer Text gibt leeren String zurück.
         */
        public String laengsesWort(String text) {
            if (text == null || text.isBlank()) return "";
            return List.of(text.trim().split("\\s+")).stream()
                    .max((a, b) -> Integer.compare(a.length(), b.length()))
                    .orElse("");
        }
    }

    // ============================================================
    //  Klasse: Rechner
    //  → Schreibe Tests dafür als @Nested RechnerTest
    // ============================================================

    public static class Rechner {

        /**
         * Addiert zwei Zahlen.
         */
        public int addieren(int a, int b) { return a + b; }

        /**
         * Subtrahiert b von a.
         */
        public int subtrahieren(int a, int b) { return a - b; }

        /**
         * Multipliziert zwei Zahlen.
         */
        public int multiplizieren(int a, int b) { return a * b; }

        /**
         * Dividiert a durch b.
         * @throws ArithmeticException wenn b == 0
         */
        public double dividieren(double a, double b) {
            if (b == 0) throw new ArithmeticException("Division durch Null!");
            return a / b;
        }

        /**
         * Prüft ob eine Zahl eine Primzahl ist.
         * 0 und 1 sind keine Primzahlen. Negative Zahlen sind keine Primzahlen.
         */
        public boolean istPrimzahl(int n) {
            if (n < 2) return false;
            for (int i = 2; i <= Math.sqrt(n); i++) {
                if (n % i == 0) return false;
            }
            return true;
        }

        /**
         * Berechnet den grössten gemeinsamen Teiler (GGT) von a und b.
         * Beide Zahlen müssen positiv sein.
         * @throws IllegalArgumentException wenn eine Zahl <= 0 ist
         */
        public int ggt(int a, int b) {
            if (a <= 0 || b <= 0) throw new IllegalArgumentException("Zahlen müssen positiv sein");
            while (b != 0) {
                int temp = b;
                b = a % b;
                a = temp;
            }
            return a;
        }
    }
}

