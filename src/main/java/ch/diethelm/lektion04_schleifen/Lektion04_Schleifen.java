package ch.diethelm.lektion04_schleifen;

/**
 * ============================================================
 *  LEKTION 04 – Schleifen
 * ============================================================
 *
 *  In dieser Lektion lernst du:
 *  - for-Schleife (klassisch)
 *  - while-Schleife
 *  - do-while-Schleife
 *  - for-each-Schleife (erweiterte for-Schleife)
 *  - break und continue
 *  - Verschachtelte Schleifen
 */
public class Lektion04_Schleifen {

    public static void main(String[] args) {
        starten();
    }

    public static void starten() {
        System.out.println("========================================");
        System.out.println("  LEKTION 04 – Schleifen");
        System.out.println("========================================\n");

        // --------------------------------------------------------
        // 1. FOR-SCHLEIFE
        // --------------------------------------------------------
        // Syntax: for (Initialisierung; Bedingung; Aktualisierung) { ... }
        // Verwende sie, wenn du die Anzahl Durchläufe kennst.

        System.out.println("--- 1. for-Schleife ---");
        System.out.print("Zahlen 1–5: ");
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println("\n");

        // Rückwärts
        System.out.print("Countdown:  ");
        for (int i = 5; i >= 1; i--) {
            System.out.print(i + " ");
        }
        System.out.println("🚀\n");

        // --------------------------------------------------------
        // 2. WHILE-SCHLEIFE
        // --------------------------------------------------------
        // Syntax: while (Bedingung) { ... }
        // Verwende sie, wenn du nicht weisst, wie oft die Schleife laufen wird.
        // Die Bedingung wird VOR dem Durchlauf geprüft.

        System.out.println("--- 2. while-Schleife ---");
        int n = 1;
        System.out.print("Verdoppeln bis über 100: ");
        while (n <= 100) {
            System.out.print(n + " ");
            n *= 2;
        }
        System.out.println("\n");

        // --------------------------------------------------------
        // 3. DO-WHILE-SCHLEIFE
        // --------------------------------------------------------
        // Syntax: do { ... } while (Bedingung);
        // Der Block wird MINDESTENS EINMAL ausgeführt, da die Bedingung
        // erst AM ENDE geprüft wird.

        System.out.println("--- 3. do-while-Schleife ---");
        int zahl = 1;
        System.out.print("do-while (einmal garantiert): ");
        do {
            System.out.print(zahl + " ");
            zahl++;
        } while (zahl <= 5);
        System.out.println("\n");

        // Unterschied: Wenn die Bedingung von Anfang an false ist:
        int wert = 999;
        System.out.print("while mit falschem Start (nichts wird ausgegeben): ");
        while (wert < 0) {
            System.out.print("Wird nie ausgeführt!");
        }
        System.out.println("(leer)");

        System.out.print("do-while mit falschem Start (einmal ausgeführt):  ");
        do {
            System.out.print("Einmal ausgeführt!");
        } while (wert < 0);
        System.out.println("\n");

        // --------------------------------------------------------
        // 4. FOR-EACH-SCHLEIFE (erweiterte for-Schleife)
        // --------------------------------------------------------
        // Syntax: for (Typ element : sammlung) { ... }
        // Einfach und lesbar – perfekt für Arrays und Collections.

        System.out.println("--- 4. for-each-Schleife ---");
        String[] laender = {"Schweiz", "Deutschland", "Österreich", "Frankreich"};

        System.out.println("Deutschsprachige Länder:");
        for (String land : laender) {
            System.out.println("  → " + land);
        }
        System.out.println();

        // --------------------------------------------------------
        // 5. BREAK – Schleife sofort verlassen
        // --------------------------------------------------------
        System.out.println("--- 5. break – Schleife verlassen ---");
        System.out.print("Suche erste Zahl, die durch 7 teilbar ist: ");
        for (int i = 1; i <= 100; i++) {
            if (i % 7 == 0) {
                System.out.println(i + " (gefunden, Schleife abgebrochen)");
                break;  // Schleife sofort verlassen
            }
        }
        System.out.println();

        // --------------------------------------------------------
        // 6. CONTINUE – aktuellen Durchlauf überspringen
        // --------------------------------------------------------
        System.out.println("--- 6. continue – Durchlauf überspringen ---");
        System.out.print("Zahlen 1-10 ohne gerade Zahlen: ");
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                continue;  // Gerade Zahlen überspringen
            }
            System.out.print(i + " ");
        }
        System.out.println("\n");

        // --------------------------------------------------------
        // 7. VERSCHACHTELTE SCHLEIFEN
        // --------------------------------------------------------
        System.out.println("--- 7. Verschachtelte Schleifen – Multiplikationstabelle ---");
        System.out.println("  Kleine Multiplikationstabelle (1×1 bis 5×5):");

        // Kopfzeile
        System.out.print("   ");
        for (int j = 1; j <= 5; j++) {
            System.out.printf("%4d", j);
        }
        System.out.println();
        System.out.println("   ┌────────────────────");

        // Tabellenzeilen
        for (int i = 1; i <= 5; i++) {
            System.out.printf("%2d │", i);
            for (int j = 1; j <= 5; j++) {
                System.out.printf("%4d", i * j);
            }
            System.out.println();
        }
        System.out.println();

        // --------------------------------------------------------
        // 8. STERN-MUSTER MIT SCHLEIFEN
        // --------------------------------------------------------
        System.out.println("--- 8. Muster mit Schleifen ---");
        System.out.println("Dreieck:");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();

        System.out.println("✅ Lektion 04 abgeschlossen!\n");
    }
}

