package ch.diethelm.lektion12_strings;

import java.util.Arrays;

/**
 * ============================================================
 *  LEKTION 12 – Strings & String-Methoden
 * ============================================================
 *
 *  In dieser Lektion lernst du:
 *  - Strings erstellen und vergleichen
 *  - Wichtige String-Methoden (length, charAt, substring, ...)
 *  - String formatieren (String.format, printf)
 *  - StringBuilder – effiziente String-Verknüpfung
 *  - Strings in Zahlen umwandeln und umgekehrt
 *  - Strings durchsuchen (contains, indexOf, matches)
 *  - Reguläre Ausdrücke (Regex) – Einführung
 */
public class Lektion12_Strings {

    public static void main(String[] args) {
        starten();
    }

    public static void starten() {
        System.out.println("========================================");
        System.out.println("  LEKTION 12 – Strings & String-Methoden");
        System.out.println("========================================\n");

        grundlagenDemo();
        methodenDemo();
        formatierungDemo();
        stringBuilderDemo();
        konvertierungDemo();
        regexDemo();
    }

    // ============================================================
    //  1. GRUNDLAGEN
    // ============================================================
    static void grundlagenDemo() {
        System.out.println("--- 1. Grundlagen ---");

        // String-Literale: Java speichert sie im String-Pool
        String s1 = "Hallo";
        String s2 = "Hallo";
        String s3 = new String("Hallo");  // Neues Objekt auf dem Heap

        // == vergleicht REFERENZEN (Speicheradresse)
        System.out.println("s1 == s2          : " + (s1 == s2));  // true (Pool)
        System.out.println("s1 == s3          : " + (s1 == s3));  // false (anderes Objekt)

        // .equals() vergleicht den INHALT – immer verwenden!
        System.out.println("s1.equals(s2)     : " + s1.equals(s2));  // true
        System.out.println("s1.equals(s3)     : " + s1.equals(s3));  // true

        // Gross-/Kleinschreibung ignorieren:
        System.out.println("\"HALLO\".equalsIgnoreCase(\"hallo\") : " + "HALLO".equalsIgnoreCase("hallo"));
        System.out.println();
    }

    // ============================================================
    //  2. STRING-METHODEN
    // ============================================================
    static void methodenDemo() {
        System.out.println("--- 2. Wichtige String-Methoden ---");

        String text = "  Java ist fantastisch!  ";
        System.out.println("Original: \"" + text + "\"");

        // Länge
        System.out.println(".length()          : " + text.length());

        // Leerzeichen entfernen
        System.out.println(".trim()            : \"" + text.trim() + "\"");
        System.out.println(".strip()           : \"" + text.strip() + "\"  (Unicode-bewusst, Java 11+)");

        String s = text.strip();

        // Gross- / Kleinbuchstaben
        System.out.println(".toUpperCase()     : " + s.toUpperCase());
        System.out.println(".toLowerCase()     : " + s.toLowerCase());

        // Zeichen an Position
        System.out.println(".charAt(5)         : " + s.charAt(5));

        // Teilstring
        System.out.println(".substring(5)      : " + s.substring(5));
        System.out.println(".substring(5, 9)   : " + s.substring(5, 9));

        // Enthält / Beginnt mit / Endet mit
        System.out.println(".contains(\"Java\")  : " + s.contains("Java"));
        System.out.println(".startsWith(\"Java\"): " + s.startsWith("Java"));
        System.out.println(".endsWith(\"!\")     : " + s.endsWith("!"));

        // Suchen
        System.out.println(".indexOf(\"ist\")    : " + s.indexOf("ist") + " (Index)");
        System.out.println(".lastIndexOf('a')  : " + s.lastIndexOf('a') + " (letztes 'a')");

        // Ersetzen
        System.out.println(".replace(\"Java\",\"Python\"): " + s.replace("Java", "Python"));
        System.out.println(".replaceAll(\"[aeiou]\", \"*\"): " + s.replaceAll("[aeiouAEIOU]", "*")
            + "  (Regex: alle Vokale ersetzen)");

        // Aufteilen (split)
        String csv = "Apfel,Banane,Kirsche,Mango";
        String[] fruechte = csv.split(",");
        System.out.println(".split(\",\")        : " + Arrays.toString(fruechte));

        // Verbinden (join)
        String verbunden = String.join(" | ", fruechte);
        System.out.println("String.join(...)   : " + verbunden);

        // Leer / Blank prüfen
        System.out.println("\"\".isEmpty()        : " + "".isEmpty());
        System.out.println("\"  \".isBlank()      : " + "  ".isBlank() + "  (Java 11+)");

        // Wiederholen (repeat, Java 11+)
        System.out.println("\"Ha\".repeat(3)     : " + "Ha".repeat(3));
        System.out.println();
    }

    // ============================================================
    //  3. STRING-FORMATIERUNG
    // ============================================================
    static void formatierungDemo() {
        System.out.println("--- 3. String-Formatierung ---");

        String name  = "Alice";
        int    alter = 30;
        double gehalt = 5250.75;

        // String.format()
        String formatiert = String.format("Name: %-10s | Alter: %3d | Gehalt: %10.2f CHF",
            name, alter, gehalt);
        System.out.println("String.format: " + formatiert);

        // Formatierungszeichen:
        System.out.println();
        System.out.println("Formatierungszeichen-Übersicht:");
        System.out.printf("  %-6s = %s%n", "%s",   "String");
        System.out.printf("  %-6s = %s%n", "%d",   "Ganzzahl (decimal)");
        System.out.printf("  %-6s = %s%n", "%f",   "Fliesskommazahl");
        System.out.printf("  %-6s = %s%n", "%.2f", "Fliesskommazahl, 2 Nachkomma");
        System.out.printf("  %-6s = %s%n", "%5d",  "Ganzzahl, 5 Stellen (rechtsbündig)");
        System.out.printf("  %-6s = %s%n", "%-5d", "Ganzzahl, 5 Stellen (linksbündig)");
        System.out.printf("  %-6s = %s%n", "%05d", "Ganzzahl, mit führenden Nullen");
        System.out.printf("  %-6s = %s%n", "%n",   "Zeilenumbruch");
        System.out.printf("  %-6s = %s%n", "%c",   "Zeichen (char)");
        System.out.printf("  %-6s = %s%n", "%b",   "boolean");
        System.out.println();

        // Tabelle formatiert ausgeben
        System.out.println("Produktliste (formatiert):");
        System.out.printf("%-15s %10s %8s%n", "Produkt", "Preis CHF", "Anzahl");
        System.out.println("─".repeat(35));
        System.out.printf("%-15s %10.2f %8d%n", "Apfel",  0.90, 10);
        System.out.printf("%-15s %10.2f %8d%n", "Brot",   3.50,  2);
        System.out.printf("%-15s %10.2f %8d%n", "Milch",  1.20,  3);
        System.out.println();

        // Text-Block (Java 15+)
        System.out.println("--- Text-Block (Java 15+) ---");
        String json = """
                {
                    "name": "Alice",
                    "alter": 30,
                    "stadt": "Zürich"
                }
                """;
        System.out.println("JSON Text-Block:");
        System.out.println(json);
    }

    // ============================================================
    //  4. STRINGBUILDER
    // ============================================================
    static void stringBuilderDemo() {
        System.out.println("--- 4. StringBuilder – effizientes String-Bauen ---");

        // Problem: String ist IMMUTABLE (unveränderlich).
        // Jede + Verknüpfung erstellt ein NEUES Objekt → ineffizient in Schleifen!
        // Lösung: StringBuilder – veränderliches String-Objekt

        StringBuilder sb = new StringBuilder();

        for (int i = 1; i <= 5; i++) {
            sb.append("Zeile ").append(i).append(System.lineSeparator());
        }

        System.out.println("StringBuilder-Inhalt:");
        System.out.print(sb);

        // Weitere Methoden
        StringBuilder s = new StringBuilder("Java");
        s.insert(4, " ist super");
        System.out.println("insert(4, \" ist super\"): " + s);

        s.reverse();
        System.out.println("reverse():              " + s);

        s.delete(0, 5);
        System.out.println("delete(0, 5):           " + s);

        System.out.println("length():               " + s.length());
        System.out.println();
    }

    // ============================================================
    //  5. KONVERTIERUNG
    // ============================================================
    static void konvertierungDemo() {
        System.out.println("--- 5. Strings ↔ Zahlen konvertieren ---");

        // String → Zahl
        String zahlStr = "42";
        int    zahl    = Integer.parseInt(zahlStr);       // String → int
        double dezimal = Double.parseDouble("3.14");      // String → double
        long   grossZahl = Long.parseLong("1234567890");  // String → long

        System.out.println("parseInt(\"42\")    = " + zahl);
        System.out.println("parseDouble(\"3.14\") = " + dezimal);
        System.out.println("parseLong(\"1234567890\") = " + grossZahl);

        // Zahl → String
        String vonInt    = String.valueOf(42);    // int → String
        String vonDouble = String.valueOf(3.14);  // double → String
        String mitToString = Integer.toString(100);

        System.out.println("String.valueOf(42)    = \"" + vonInt + "\"");
        System.out.println("String.valueOf(3.14)  = \"" + vonDouble + "\"");
        System.out.println("Integer.toString(100) = \"" + mitToString + "\"");

        // Sicher parsen (mit Fehlerbehandlung)
        try {
            int fehler = Integer.parseInt("abc");  // NumberFormatException!
        } catch (NumberFormatException e) {
            System.out.println("❌ parseInt(\"abc\"): " + e.getMessage());
        }
        System.out.println();
    }

    // ============================================================
    //  6. REGEX-EINFÜHRUNG
    // ============================================================
    static void regexDemo() {
        System.out.println("--- 6. Reguläre Ausdrücke (Regex) – Einführung ---");
        System.out.println("  Regex = Muster zum Durchsuchen/Validieren von Strings\n");

        // matches() – prüft ob der gesamte String dem Muster entspricht
        String email = "user@example.com";
        boolean istEmail = email.matches("[a-zA-Z0-9._%+\\-]+@[a-zA-Z0-9.\\-]+\\.[a-zA-Z]{2,}");
        System.out.println("\"" + email + "\" ist eine gültige E-Mail: " + istEmail);

        String keineEmail = "keinEmail";
        System.out.println("\"" + keineEmail + "\" ist eine gültige E-Mail: " + keineEmail.matches("[a-zA-Z0-9._%+\\-]+@[a-zA-Z0-9.\\-]+\\.[a-zA-Z]{2,}"));

        // PLZ-Validierung (Schweiz: 4 Ziffern)
        String plz = "8001";
        System.out.println("\"" + plz + "\" ist eine CH-PLZ: " + plz.matches("\\d{4}"));

        // Ziffer prüfen
        System.out.println("\"123\" besteht nur aus Ziffern: " + "123".matches("\\d+"));
        System.out.println("\"12a\" besteht nur aus Ziffern: " + "12a".matches("\\d+"));

        // Wichtige Regex-Zeichen:
        System.out.println("\nWichtige Regex-Zeichen:");
        System.out.println("  .     = beliebiges Zeichen");
        System.out.println("  \\d    = Ziffer (0-9)");
        System.out.println("  \\D    = kein Ziffer");
        System.out.println("  \\w    = Wortzeichen (a-z, A-Z, 0-9, _)");
        System.out.println("  \\s    = Whitespace (Leerzeichen, Tab, Zeilenumbruch)");
        System.out.println("  +     = ein oder mehr");
        System.out.println("  *     = null oder mehr");
        System.out.println("  ?     = null oder eins");
        System.out.println("  {n}   = genau n Mal");
        System.out.println("  {n,m} = n bis m Mal");
        System.out.println("  [abc] = a oder b oder c");
        System.out.println("  ^     = Anfang des Strings");
        System.out.println("  $     = Ende des Strings");
        System.out.println();

        System.out.println("✅ Lektion 12 abgeschlossen!\n");
    }
}

