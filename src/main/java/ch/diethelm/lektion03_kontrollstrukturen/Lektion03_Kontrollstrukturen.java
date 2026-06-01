package ch.diethelm.lektion03_kontrollstrukturen;

/**
 * ============================================================
 *  LEKTION 03 – Kontrollstrukturen
 * ============================================================
 *
 *  In dieser Lektion lernst du:
 *  - if / else if / else – bedingte Ausführung
 *  - switch-Statement (klassisch)
 *  - switch-Expression (modern, seit Java 14)
 *  - Verschachtelte Bedingungen
 */
public class Lektion03_Kontrollstrukturen {

    public static void main(String[] args) {
        starten();
    }

    public static void starten() {
        System.out.println("========================================");
        System.out.println("  LEKTION 03 – Kontrollstrukturen");
        System.out.println("========================================\n");

        // --------------------------------------------------------
        // 1. IF / ELSE IF / ELSE
        // --------------------------------------------------------
        System.out.println("--- 1. if / else if / else ---");

        int punkte = 73;
        System.out.println("Punkte: " + punkte);

        // Einfaches if
        if (punkte >= 90) {
            System.out.println("Note: 6 (sehr gut)");
        } else if (punkte >= 75) {
            System.out.println("Note: 5 (gut)");
        } else if (punkte >= 60) {
            System.out.println("Note: 4 (genügend)");
        } else if (punkte >= 45) {
            System.out.println("Note: 3 (ungenügend)");
        } else {
            System.out.println("Note: 2 oder weniger (sehr schlecht)");
        }
        System.out.println();

        // --------------------------------------------------------
        // 2. VERSCHACHTELTE IF-ANWEISUNGEN
        // --------------------------------------------------------
        System.out.println("--- 2. Verschachtelte if-Anweisungen ---");

        int alter = 20;
        boolean hatAusweis = true;

        if (alter >= 18) {
            if (hatAusweis) {
                System.out.println("Zutritt erlaubt: volljährig und Ausweis vorhanden.");
            } else {
                System.out.println("Zutritt verweigert: kein Ausweis.");
            }
        } else {
            System.out.println("Zutritt verweigert: minderjährig.");
        }
        System.out.println();

        // --------------------------------------------------------
        // 3. SWITCH-STATEMENT (klassisch)
        // --------------------------------------------------------
        System.out.println("--- 3. switch-Statement (klassisch) ---");

        int wochentag = 3;
        String tagName;

        switch (wochentag) {
            case 1:
                tagName = "Montag";
                break;   // Wichtig! Ohne break fällt er in den nächsten case.
            case 2:
                tagName = "Dienstag";
                break;
            case 3:
                tagName = "Mittwoch";
                break;
            case 4:
                tagName = "Donnerstag";
                break;
            case 5:
                tagName = "Freitag";
                break;
            case 6:
                tagName = "Samstag";
                break;
            case 7:
                tagName = "Sonntag";
                break;
            default:
                tagName = "Ungültig";
        }
        System.out.println("Wochentag " + wochentag + " = " + tagName);
        System.out.println();

        // --------------------------------------------------------
        // 4. SWITCH-EXPRESSION (modern, seit Java 14)
        // --------------------------------------------------------
        System.out.println("--- 4. switch-Expression (modern, seit Java 14) ---");

        // Viel kürzer und sicherer: kein break nötig, kein Fall-Through
        String jahreszeit = "Sommer";
        String aktivitaet = switch (jahreszeit) {
            case "Frühling" -> "Wandern gehen";
            case "Sommer"   -> "Schwimmen gehen";
            case "Herbst"   -> "Pilze sammeln";
            case "Winter"   -> "Skifahren";
            default         -> "Zuhause bleiben";
        };
        System.out.println("Jahreszeit: " + jahreszeit + " → Aktivität: " + aktivitaet);
        System.out.println();

        // --------------------------------------------------------
        // 5. SWITCH MIT MEHREREN WERTEN (seit Java 14)
        // --------------------------------------------------------
        System.out.println("--- 5. switch mit mehreren Werten pro case ---");

        int monat = 4;
        int tageImMonat = switch (monat) {
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            case 4, 6, 9, 11           -> 30;
            case 2                     -> 28;  // vereinfacht (ohne Schaltjahr)
            default                    -> -1;
        };
        System.out.println("Monat " + monat + " hat " + tageImMonat + " Tage.");
        System.out.println();

        // --------------------------------------------------------
        // 6. PRAKTISCHES BEISPIEL: Ampelsteuerung
        // --------------------------------------------------------
        System.out.println("--- 6. Praktisches Beispiel: Ampelsteuerung ---");

        String ampelfarbe = "Gelb";
        String aktion = switch (ampelfarbe) {
            case "Rot"   -> "🔴 STOP! Anhalten.";
            case "Gelb"  -> "🟡 ACHTUNG! Bereit machen.";
            case "Gruen" -> "🟢 FAHREN! Losfahren.";
            default      -> "⚠️ Unbekannte Farbe!";
        };
        System.out.println("Ampel: " + ampelfarbe + " → " + aktion);
        System.out.println();

        System.out.println("✅ Lektion 03 abgeschlossen!\n");
    }
}

