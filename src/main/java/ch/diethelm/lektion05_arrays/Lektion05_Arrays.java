package ch.diethelm.lektion05_arrays;

import java.util.Arrays;

/**
 * ============================================================
 *  LEKTION 05 – Arrays
 * ============================================================
 *
 *  In dieser Lektion lernst du:
 *  - Was ein Array ist und wie man ihn erstellt
 *  - Arrays lesen und schreiben (Index)
 *  - Arrays mit Schleife durchlaufen
 *  - Mehrdimensionale Arrays (2D)
 *  - Nützliche Array-Operationen (Arrays-Klasse)
 */
public class Lektion05_Arrays {

    public static void main(String[] args) {
        starten();
    }

    public static void starten() {
        System.out.println("========================================");
        System.out.println("  LEKTION 05 – Arrays");
        System.out.println("========================================\n");

        // --------------------------------------------------------
        // 1. ARRAY ERSTELLEN
        // --------------------------------------------------------
        // Ein Array ist eine geordnete Liste von Elementen DESSELBEN Typs.
        // Die Grösse ist nach der Erstellung FIXIERT!
        // Indizes starten bei 0 (nullbasiert).

        System.out.println("--- 1. Array erstellen ---");

        // Variante A: Zuerst deklarieren, dann Grösse festlegen
        int[] noten = new int[5];   // Array mit 5 int-Elementen, alle standardmässig 0
        noten[0] = 6;
        noten[1] = 5;
        noten[2] = 4;
        noten[3] = 5;
        noten[4] = 6;

        // Variante B: Array mit Werten direkt initialisieren (Array-Literal)
        String[] wochentage = {"Montag", "Dienstag", "Mittwoch", "Donnerstag", "Freitag"};

        System.out.println("Noten-Array:     " + Arrays.toString(noten));
        System.out.println("Wochentag-Array: " + Arrays.toString(wochentage));
        System.out.println("Länge des Arrays: noten.length = " + noten.length);
        System.out.println();

        // --------------------------------------------------------
        // 2. ARRAY LESEN UND SCHREIBEN
        // --------------------------------------------------------
        System.out.println("--- 2. Auf Elemente zugreifen ---");

        // Lesen: arrayName[index]
        System.out.println("Erstes Element  (Index 0): " + wochentage[0]);
        System.out.println("Letztes Element (Index 4): " + wochentage[wochentage.length - 1]);

        // Schreiben: arrayName[index] = neuerWert;
        wochentage[0] = "Mo";
        System.out.println("Nach Änderung: " + Arrays.toString(wochentage));
        System.out.println();

        // --------------------------------------------------------
        // 3. ARRAY MIT SCHLEIFE DURCHLAUFEN
        // --------------------------------------------------------
        System.out.println("--- 3. Array mit Schleife durchlaufen ---");

        double[] temperaturen = {18.5, 22.1, 19.8, 25.3, 20.0, 17.6, 23.4};
        double summe = 0;

        System.out.print("Temperaturen: ");
        for (int i = 0; i < temperaturen.length; i++) {
            System.out.printf("%.1f ", temperaturen[i]);
            summe += temperaturen[i];
        }
        double durchschnitt = summe / temperaturen.length;
        System.out.printf("%n→ Durchschnitt: %.2f °C%n%n", durchschnitt);

        // Mit for-each (wenn der Index nicht wichtig ist)
        System.out.print("for-each:     ");
        for (double temp : temperaturen) {
            System.out.printf("%.1f ", temp);
        }
        System.out.println("\n");

        // --------------------------------------------------------
        // 4. ARRAY SORTIEREN UND SUCHEN
        // --------------------------------------------------------
        System.out.println("--- 4. Array sortieren & suchen ---");

        int[] zahlen = {42, 7, 19, 3, 55, 28, 11};
        System.out.println("Vor Sortierung: " + Arrays.toString(zahlen));

        Arrays.sort(zahlen);   // Aufsteigend sortieren (in-place)
        System.out.println("Nach Sortierung: " + Arrays.toString(zahlen));

        // Binäre Suche (Array muss sortiert sein!)
        int gesuchterWert = 19;
        int index = Arrays.binarySearch(zahlen, gesuchterWert);
        System.out.println("Position von " + gesuchterWert + ": Index " + index);
        System.out.println();

        // --------------------------------------------------------
        // 5. ARRAY KOPIEREN
        // --------------------------------------------------------
        System.out.println("--- 5. Array kopieren ---");

        int[] original = {1, 2, 3, 4, 5};
        int[] kopie = Arrays.copyOf(original, original.length);
        int[] teilkopie = Arrays.copyOfRange(original, 1, 4);  // Index 1 bis 3

        System.out.println("Original:   " + Arrays.toString(original));
        System.out.println("Kopie:      " + Arrays.toString(kopie));
        System.out.println("Teilkopie [1..3]: " + Arrays.toString(teilkopie));

        // Wichtig: NICHT einfach = verwenden – das kopiert nur die Referenz!
        int[] falscheKopie = original;
        falscheKopie[0] = 999;   // Ändert auch das Original!
        System.out.println("Nach falscheKopie[0]=999:");
        System.out.println("  original:     " + Arrays.toString(original) + " ← AUCH GEÄNDERT!");
        System.out.println("  falscheKopie: " + Arrays.toString(falscheKopie));
        System.out.println();

        // --------------------------------------------------------
        // 6. MEHRDIMENSIONALE ARRAYS (2D-Array)
        // --------------------------------------------------------
        System.out.println("--- 6. Mehrdimensionale Arrays (2D) ---");

        // Deklaration: typ[zeilen][spalten]
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        System.out.println("Matrix (3×3):");
        for (int zeile = 0; zeile < matrix.length; zeile++) {
            System.out.print("  ");
            for (int spalte = 0; spalte < matrix[zeile].length; spalte++) {
                System.out.printf("%3d", matrix[zeile][spalte]);
            }
            System.out.println();
        }
        System.out.println();

        // Praktisches Beispiel: Sitzplan
        System.out.println("Sitzplan (2D-String-Array):");
        String[][] sitzplan = {
            {"A1", "A2", "A3"},
            {"B1", "B2", "B3"},
            {"C1", "C2", "C3"}
        };

        for (String[] reihe : sitzplan) {
            for (String sitz : reihe) {
                System.out.print("[" + sitz + "] ");
            }
            System.out.println();
        }
        System.out.println();

        System.out.println("✅ Lektion 05 abgeschlossen!\n");
    }
}

