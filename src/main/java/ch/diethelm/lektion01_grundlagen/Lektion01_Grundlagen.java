package ch.diethelm.lektion01_grundlagen;

/**
 * ============================================================
 *  LEKTION 01 – Variablen & Datentypen
 * ============================================================
 *
 *  In dieser Lektion lernst du:
 *  - Was eine Variable ist und wie man sie deklariert
 *  - Die wichtigsten primitiven Datentypen in Java
 *  - Den Unterschied zwischen primitiven Typen und Referenztypen
 *  - Konstanten mit dem Schlüsselwort "final"
 *  - Typumwandlung (Casting)
 */
public class Lektion01_Grundlagen {

    public static void main(String[] args) {
        starten();
    }

    public static void starten() {
        System.out.println("========================================");
        System.out.println("  LEKTION 01 – Variablen & Datentypen");
        System.out.println("========================================\n");

        // --------------------------------------------------------
        // 1. PRIMITIVE DATENTYPEN
        // --------------------------------------------------------
        // Java hat 8 primitive Datentypen. Sie speichern direkt den Wert.

        System.out.println("--- 1. Primitive Datentypen ---");

        // byte: ganzzahlig, 8 Bit, Bereich: -128 bis 127
        byte meinByte = 100;
        System.out.println("byte   : " + meinByte + "  (8 Bit,  -128 bis 127)");

        // short: ganzzahlig, 16 Bit, Bereich: -32'768 bis 32'767
        short meinShort = 30000;
        System.out.println("short  : " + meinShort + "  (16 Bit, -32768 bis 32767)");

        // int: ganzzahlig, 32 Bit – der häufigste Ganzzahltyp
        int meinInt = 2_000_000;          // Unterstriche erlaubt zur Lesbarkeit!
        System.out.println("int    : " + meinInt + "  (32 Bit, ca. ±2 Milliarden)");

        // long: ganzzahlig, 64 Bit – für sehr grosse Zahlen, Suffix "L"
        long meinLong = 9_000_000_000L;
        System.out.println("long   : " + meinLong + "  (64 Bit, sehr gross)");

        // float: Fliesskommazahl, 32 Bit, Suffix "f"
        float meinFloat = 3.14f;
        System.out.println("float  : " + meinFloat + "  (32 Bit, ca. 7 Dezimalstellen)");

        // double: Fliesskommazahl, 64 Bit – der Standard für Kommazahlen
        double meinDouble = 3.14159265358979;
        System.out.println("double : " + meinDouble + "  (64 Bit, ca. 15 Dezimalstellen)");

        // char: einzelnes Zeichen, 16 Bit, in einfachen Anführungszeichen
        char meinChar = 'J';
        System.out.println("char   : " + meinChar + "  (16 Bit, ein Unicode-Zeichen)");

        // boolean: Wahrheitswert, nur true oder false
        boolean meinBoolean = true;
        System.out.println("boolean: " + meinBoolean + "  (true oder false)\n");

        // --------------------------------------------------------
        // 2. REFERENZTYPEN – String
        // --------------------------------------------------------
        // Strings sind KEINE primitiven Typen, sondern Objekte (Referenztypen).
        // Sie werden in doppelten Anführungszeichen geschrieben.

        System.out.println("--- 2. Referenztyp: String ---");

        String begruessung = "Hallo, Java-Lernender!";
        System.out.println("String : " + begruessung);
        System.out.println("Länge  : " + begruessung.length() + " Zeichen\n");

        // --------------------------------------------------------
        // 3. KONSTANTEN mit "final"
        // --------------------------------------------------------
        // Mit "final" wird eine Variable unveränderlich (Konstante).
        // Konvention: Konstanten werden in GROSSBUCHSTABEN geschrieben.

        System.out.println("--- 3. Konstanten mit 'final' ---");

        final double PI = 3.14159265358979;
        final int MAX_ALTER = 150;
        System.out.println("PI        = " + PI);
        System.out.println("MAX_ALTER = " + MAX_ALTER);

        // PI = 3.0;  // FEHLER! Konstanten können nicht geändert werden.
        System.out.println();

        // --------------------------------------------------------
        // 4. TYPUMWANDLUNG (Casting)
        // --------------------------------------------------------
        System.out.println("--- 4. Typumwandlung (Casting) ---");

        // Implizite Umwandlung (automatisch, von kleinem zu grossem Typ)
        int ganzzahl = 42;
        double kommazahl = ganzzahl;  // int → double automatisch
        System.out.println("Implizit  int → double : " + ganzzahl + " → " + kommazahl);

        // Explizite Umwandlung (manuell, von grossem zu kleinem Typ – Datenverlust möglich!)
        double pi = 3.99999;
        int piGanzzahl = (int) pi;   // Nachkommastellen werden abgeschnitten!
        System.out.println("Explizit double → int  : " + pi + " → " + piGanzzahl + " (Nachkomma abgeschnitten!)");

        // char ↔ int Umwandlung
        char buchstabe = 'A';
        int ascii = buchstabe;
        System.out.println("char 'A' als int (ASCII): " + ascii);
        System.out.println();

        // --------------------------------------------------------
        // 5. VAR – Typinferenz (seit Java 10)
        // --------------------------------------------------------
        System.out.println("--- 5. var – Typinferenz (seit Java 10) ---");

        var name = "Mike";           // Compiler erkennt: String
        var alter = 20;              // Compiler erkennt: int
        var preis = 19.99;           // Compiler erkennt: double
        System.out.println("var name  = \"" + name + "\"  → Typ: String");
        System.out.println("var alter = " + alter + "              → Typ: int");
        System.out.println("var preis = " + preis + "           → Typ: double\n");

        System.out.println("✅ Lektion 01 abgeschlossen!\n");
    }
}

