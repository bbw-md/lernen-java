package ch.diethelm.lektion10_exceptions;

/**
 * ============================================================
 *  LEKTION 10 – Exception Handling (Fehlerbehandlung)
 * ============================================================
 *
 *  In dieser Lektion lernst du:
 *  - Was Exceptions sind (Ausnahmen / Fehler zur Laufzeit)
 *  - try / catch / finally
 *  - Mehrere catch-Blöcke
 *  - Eigene Exceptions (Custom Exceptions)
 *  - Exceptions weiterwerfen (throw / throws)
 *  - Checked vs. Unchecked Exceptions
 *  - try-with-resources
 */
public class Lektion10_Exceptions {

    public static void main(String[] args) {
        starten();
    }

    public static void starten() {
        System.out.println("========================================");
        System.out.println("  LEKTION 10 – Exception Handling");
        System.out.println("========================================\n");

        // --------------------------------------------------------
        // 1. GRUNDLEGENDES TRY/CATCH
        // --------------------------------------------------------
        // Ohne Exception Handling würde das Programm bei einem Fehler
        // sofort abstürzen. Mit try/catch fangen wir Fehler ab.

        System.out.println("--- 1. Grundlegendes try/catch ---");

        // Beispiel: Division durch 0 (ArithmeticException)
        try {
            int ergebnis = 10 / 0;   // Wirft ArithmeticException!
            System.out.println("Ergebnis: " + ergebnis);  // wird nie erreicht
        } catch (ArithmeticException e) {
            System.out.println("❌ Fehler gefangen: " + e.getMessage());
            System.out.println("   Exception-Typ: " + e.getClass().getSimpleName());
        }
        System.out.println();

        // --------------------------------------------------------
        // 2. MEHRERE CATCH-BLÖCKE
        // --------------------------------------------------------
        System.out.println("--- 2. Mehrere catch-Blöcke ---");

        String[] namen = {"Alice", null, "Bob"};

        for (int i = 0; i <= 4; i++) {
            try {
                System.out.print("Index " + i + ": ");
                // ArrayIndexOutOfBoundsException wenn Index zu gross
                String name = namen[i];
                // NullPointerException wenn name null ist
                System.out.println(name.toUpperCase());

            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("❌ Index " + i + " existiert nicht (Array hat " + namen.length + " Elemente)");
            } catch (NullPointerException e) {
                System.out.println("❌ Name ist null – kann nicht in Grossbuchstaben umwandeln");
            }
        }
        System.out.println();

        // --------------------------------------------------------
        // 3. FINALLY-BLOCK
        // --------------------------------------------------------
        // finally wird IMMER ausgeführt – ob eine Exception aufgetreten ist oder nicht.
        // Typisch für: Verbindungen schliessen, Dateien schliessen, Aufräumen.

        System.out.println("--- 3. finally-Block ---");

        try {
            System.out.println("  Verarbeite Daten...");
            int[] zahlen = {1, 2, 3};
            System.out.println("  Zugriff auf zahlen[5]: " + zahlen[5]);  // Fehler!
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("  ❌ Exception: " + e.getMessage());
        } finally {
            // Wird IMMER ausgeführt (z.B. Datenbankverbindung schliessen)
            System.out.println("  🔒 finally: Ressourcen werden freigegeben (immer!)");
        }
        System.out.println();

        // --------------------------------------------------------
        // 4. EIGENE EXCEPTION WERFEN (throw)
        // --------------------------------------------------------
        System.out.println("--- 4. Eigene Exception werfen (throw) ---");

        try {
            kontoAbheben(100.0, 200.0);  // Zu wenig Guthaben
        } catch (UnzureichendesGuthabenException e) {
            System.out.println("❌ Bankfehler: " + e.getMessage());
            System.out.println("   Fehlender Betrag: " + e.getFehlenderBetrag() + " CHF");
        }

        try {
            kontoAbheben(500.0, 100.0);  // Genug Guthaben
        } catch (UnzureichendesGuthabenException e) {
            System.out.println("❌ Bankfehler: " + e.getMessage());
        }
        System.out.println();

        // --------------------------------------------------------
        // 5. MULTI-CATCH (seit Java 7)
        // --------------------------------------------------------
        System.out.println("--- 5. Multi-Catch (mehrere Exceptions zusammenfassen) ---");

        try {
            verarbeiteEingabe(-1);
        } catch (IllegalArgumentException | ArithmeticException e) {
            // Beide Exception-Typen werden gleich behandelt
            System.out.println("❌ Eingabefehler: " + e.getMessage());
        }
        System.out.println();

        // --------------------------------------------------------
        // 6. CHECKED VS. UNCHECKED EXCEPTIONS
        // --------------------------------------------------------
        System.out.println("--- 6. Checked vs. Unchecked Exceptions ---");
        System.out.println("  Unchecked (RuntimeException) – Beispiele:");
        System.out.println("   → NullPointerException");
        System.out.println("   → ArrayIndexOutOfBoundsException");
        System.out.println("   → ArithmeticException");
        System.out.println("   → ClassCastException");
        System.out.println("   → IllegalArgumentException");
        System.out.println("  Compiler erzwingt KEIN try/catch, aber Programm stürzt ab.");
        System.out.println();
        System.out.println("  Checked (Exception) – Beispiele:");
        System.out.println("   → IOException (Datei lesen/schreiben)");
        System.out.println("   → SQLException (Datenbankzugriff)");
        System.out.println("   → FileNotFoundException");
        System.out.println("  Compiler ERZWINGT try/catch oder 'throws' in Methodensignatur.");
        System.out.println();

        System.out.println("✅ Lektion 10 abgeschlossen!\n");
    }

    /**
     * Hebt Geld vom Konto ab.
     * @throws UnzureichendesGuthabenException wenn das Guthaben nicht reicht
     */
    static void kontoAbheben(double abhebebetrag, double guthaben) throws UnzureichendesGuthabenException {
        if (abhebebetrag > guthaben) {
            double fehlend = abhebebetrag - guthaben;
            throw new UnzureichendesGuthabenException(
                "Zu wenig Guthaben! Vorhanden: " + guthaben + " CHF, Benötigt: " + abhebebetrag + " CHF",
                fehlend
            );
        }
        System.out.println("✅ " + abhebebetrag + " CHF erfolgreich abgehoben. Restguthaben: " + (guthaben - abhebebetrag) + " CHF");
    }

    static void verarbeiteEingabe(int wert) {
        if (wert < 0) {
            throw new IllegalArgumentException("Wert darf nicht negativ sein: " + wert);
        }
        System.out.println("Verarbeitet: " + (100 / wert));
    }
}

