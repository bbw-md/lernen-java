package ch.diethelm.lektion02_operatoren;

/**
 * ============================================================
 *  LEKTION 02 – Operatoren
 * ============================================================
 *
 *  In dieser Lektion lernst du:
 *  - Arithmetische Operatoren (+, -, *, /, %)
 *  - Zuweisungsoperatoren (=, +=, -=, *=, /=, %=)
 *  - Inkrement & Dekrement (++, --)
 *  - Vergleichsoperatoren (==, !=, <, >, <=, >=)
 *  - Logische Operatoren (&&, ||, !)
 *  - Bitweise Operatoren (&, |, ^, ~, <<, >>)
 *  - Ternärer Operator (? :)
 */
public class Lektion02_Operatoren {

    public static void main(String[] args) {
        starten();
    }

    public static void starten() {
        System.out.println("========================================");
        System.out.println("  LEKTION 02 – Operatoren");
        System.out.println("========================================\n");

        // --------------------------------------------------------
        // 1. ARITHMETISCHE OPERATOREN
        // --------------------------------------------------------
        System.out.println("--- 1. Arithmetische Operatoren ---");

        int a = 17;
        int b = 5;

        System.out.println("a = " + a + ", b = " + b);
        System.out.println("Addition       a + b = " + (a + b));   // 22
        System.out.println("Subtraktion    a - b = " + (a - b));   // 12
        System.out.println("Multiplikation a * b = " + (a * b));   // 85
        System.out.println("Division       a / b = " + (a / b));   // 3  (Ganzzahldivision!)
        System.out.println("Modulo         a % b = " + (a % b));   // 2  (Rest der Division)

        // Achtung: Division zweier int ergibt immer einen int!
        double divDouble = (double) a / b;
        System.out.println("Echte Division (double): (double)a / b = " + divDouble + "\n");

        // --------------------------------------------------------
        // 2. ZUWEISUNGSOPERATOREN
        // --------------------------------------------------------
        System.out.println("--- 2. Zuweisungsoperatoren ---");

        int x = 10;
        System.out.println("Startwert x = " + x);
        x += 5;   System.out.println("x += 5  → x = " + x);  // 15
        x -= 3;   System.out.println("x -= 3  → x = " + x);  // 12
        x *= 2;   System.out.println("x *= 2  → x = " + x);  // 24
        x /= 4;   System.out.println("x /= 4  → x = " + x);  // 6
        x %= 4;   System.out.println("x %= 4  → x = " + x);  // 2
        System.out.println();

        // --------------------------------------------------------
        // 3. INKREMENT & DEKREMENT
        // --------------------------------------------------------
        System.out.println("--- 3. Inkrement & Dekrement ---");

        int i = 5;
        System.out.println("Startwert i = " + i);

        // Post-Inkrement: erst verwenden, dann erhöhen
        System.out.println("i++  (Post) : " + i++ + "  → i ist jetzt " + i);

        // Pre-Inkrement: erst erhöhen, dann verwenden
        System.out.println("++i  (Pre)  : " + ++i + "  → i ist jetzt " + i);

        // Post-Dekrement
        System.out.println("i--  (Post) : " + i-- + "  → i ist jetzt " + i);

        // Pre-Dekrement
        System.out.println("--i  (Pre)  : " + --i + "  → i ist jetzt " + i);
        System.out.println();

        // --------------------------------------------------------
        // 4. VERGLEICHSOPERATOREN
        // --------------------------------------------------------
        System.out.println("--- 4. Vergleichsoperatoren (Ergebnis immer boolean) ---");

        int p = 10, q = 20;
        System.out.println("p = " + p + ", q = " + q);
        System.out.println("p == q  : " + (p == q));   // false
        System.out.println("p != q  : " + (p != q));   // true
        System.out.println("p <  q  : " + (p < q));    // true
        System.out.println("p >  q  : " + (p > q));    // false
        System.out.println("p <= q  : " + (p <= q));   // true
        System.out.println("p >= q  : " + (p >= q));   // false
        System.out.println();

        // --------------------------------------------------------
        // 5. LOGISCHE OPERATOREN
        // --------------------------------------------------------
        System.out.println("--- 5. Logische Operatoren ---");

        boolean istSonnig = true;
        boolean hatSchirm = false;

        // && (UND): beide müssen true sein
        System.out.println("istSonnig && hatSchirm : " + (istSonnig && hatSchirm));  // false

        // || (ODER): mindestens einer muss true sein
        System.out.println("istSonnig || hatSchirm : " + (istSonnig || hatSchirm));  // true

        // ! (NICHT): kehrt den Wert um
        System.out.println("!istSonnig             : " + !istSonnig);                // false

        // Kurzschlussauswertung (Short-Circuit):
        // Bei && wird der rechte Teil NICHT ausgewertet, wenn der linke schon false ist.
        // Bei || wird der rechte Teil NICHT ausgewertet, wenn der linke schon true ist.
        System.out.println();

        // --------------------------------------------------------
        // 6. BITWEISE OPERATOREN
        // --------------------------------------------------------
        System.out.println("--- 6. Bitweise Operatoren ---");

        int bw1 = 0b1010;  // = 10 (binär: 1010)
        int bw2 = 0b1100;  // = 12 (binär: 1100)
        System.out.println("bw1 =  " + bw1 + " (binär: " + Integer.toBinaryString(bw1) + ")");
        System.out.println("bw2 = " + bw2 + " (binär: " + Integer.toBinaryString(bw2) + ")");
        System.out.println("bw1 &  bw2 = " + (bw1 & bw2)  + " (AND,  binär: " + Integer.toBinaryString(bw1 & bw2)  + ")");
        System.out.println("bw1 |  bw2 = " + (bw1 | bw2)  + " (OR,   binär: " + Integer.toBinaryString(bw1 | bw2)  + ")");
        System.out.println("bw1 ^  bw2 = " + (bw1 ^ bw2)  + " (XOR,  binär: " + Integer.toBinaryString(bw1 ^ bw2)  + ")");
        System.out.println("bw1 << 1   = " + (bw1 << 1)   + " (Links-Shift,  binär: " + Integer.toBinaryString(bw1 << 1)  + ")");
        System.out.println("bw1 >> 1   = " + (bw1 >> 1)   + " (Rechts-Shift, binär: " + Integer.toBinaryString(bw1 >> 1)  + ")");
        System.out.println();

        // --------------------------------------------------------
        // 7. TERNÄRER OPERATOR
        // --------------------------------------------------------
        System.out.println("--- 7. Ternärer Operator (Bedingung ? Wert_wenn_true : Wert_wenn_false) ---");

        int alter = 19;
        String status = (alter >= 18) ? "volljährig" : "minderjährig";
        System.out.println("Alter " + alter + " → " + status);

        int max = (p > q) ? p : q;
        System.out.println("Maximum von " + p + " und " + q + " = " + max);
        System.out.println();

        System.out.println("✅ Lektion 02 abgeschlossen!\n");
    }
}

