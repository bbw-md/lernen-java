package ch.diethelm.lektion06_methoden;

/**
 * ============================================================
 *  LEKTION 06 – Methoden
 * ============================================================
 *
 *  In dieser Lektion lernst du:
 *  - Was eine Methode ist und warum man sie verwendet
 *  - Methoden ohne Rückgabewert (void)
 *  - Methoden mit Rückgabewert
 *  - Parameter und Argumente
 *  - Methoden-Überladen (Overloading)
 *  - Rekursion (eine Methode ruft sich selbst auf)
 *  - Sichtbarkeit (static vs. Instanzmethoden – Vorschau)
 */
public class Lektion06_Methoden {

    public static void main(String[] args) {
        starten();
    }

    public static void starten() {
        System.out.println("========================================");
        System.out.println("  LEKTION 06 – Methoden");
        System.out.println("========================================\n");

        // --------------------------------------------------------
        // 1. METHODEN OHNE RÜCKGABEWERT (void)
        // --------------------------------------------------------
        // void bedeutet: Diese Methode gibt nichts zurück.
        // Sie tut etwas (z.B. etwas ausgeben), gibt aber keinen Wert zurück.

        System.out.println("--- 1. Methoden ohne Rückgabewert (void) ---");
        begruessung("Alice");
        begruessung("Bob");
        trennlinie();
        System.out.println();

        // --------------------------------------------------------
        // 2. METHODEN MIT RÜCKGABEWERT
        // --------------------------------------------------------
        System.out.println("--- 2. Methoden mit Rückgabewert ---");

        int summe = addieren(12, 8);
        System.out.println("addieren(12, 8) = " + summe);

        double kreisflaeche = kreisFlaeche(5.0);
        System.out.printf("kreisFlaeche(5.0) = %.4f%n", kreisflaeche);

        boolean istVolljährig = istVolljährig(17);
        System.out.println("istVolljährig(17) = " + istVolljährig);
        System.out.println();

        // --------------------------------------------------------
        // 3. METHODEN-ÜBERLADEN (Overloading)
        // --------------------------------------------------------
        // Java erlaubt mehrere Methoden mit DEMSELBEN Namen,
        // wenn sie sich in Anzahl oder Typ der Parameter unterscheiden.
        // Java wählt automatisch die passende Methode.

        System.out.println("--- 3. Methoden-Überladen (Overloading) ---");

        System.out.println("addieren(5, 3)           = " + addieren(5, 3));          // int
        System.out.println("addieren(2.5, 3.1)       = " + addieren(2.5, 3.1));      // double
        System.out.println("addieren(1, 2, 3)        = " + addieren(1, 2, 3));       // drei ints
        System.out.println("addieren(\"Hallo\", \" Welt\") = " + addieren("Hallo", " Welt")); // Strings
        System.out.println();

        // --------------------------------------------------------
        // 4. PARAMETER – ÜBERGABE VON WERTEN
        // --------------------------------------------------------
        System.out.println("--- 4. Wertübergabe (Call by Value) ---");
        // In Java werden primitive Typen immer als KOPIE übergeben.
        // Die Originale werden NICHT verändert!

        int x = 10;
        System.out.println("Vor dem Aufruf: x = " + x);
        verdoppeln(x);
        System.out.println("Nach dem Aufruf: x = " + x + " (unverändert!)");

        // Arrays hingegen werden als REFERENZ übergeben:
        int[] arr = {1, 2, 3};
        System.out.println("Array vor Änderung: " + java.util.Arrays.toString(arr));
        erstesElementSetzen(arr, 99);
        System.out.println("Array nach Änderung: " + java.util.Arrays.toString(arr) + " (geändert!)");
        System.out.println();

        // --------------------------------------------------------
        // 5. REKURSION
        // --------------------------------------------------------
        // Eine Methode, die sich selbst aufruft, nennt man rekursiv.
        // WICHTIG: Es muss immer einen Basisfall geben (Abbruchbedingung),
        // sonst entsteht eine endlose Rekursion (StackOverflowError).

        System.out.println("--- 5. Rekursion ---");

        // Fakultät: 5! = 5 × 4 × 3 × 2 × 1 = 120
        System.out.println("Fakultät(5) = " + fakultaet(5));
        System.out.println("Fakultät(10) = " + fakultaet(10));

        // Fibonacci-Folge: 0, 1, 1, 2, 3, 5, 8, 13, 21, ...
        System.out.print("Fibonacci: ");
        for (int i = 0; i < 10; i++) {
            System.out.print(fibonacci(i) + " ");
        }
        System.out.println("\n");

        // --------------------------------------------------------
        // 6. VARARGS – variable Anzahl Parameter
        // --------------------------------------------------------
        System.out.println("--- 6. Varargs (variable Anzahl Parameter) ---");
        System.out.println("summe(1, 2, 3)           = " + summeVarargs(1, 2, 3));
        System.out.println("summe(10, 20, 30, 40, 50) = " + summeVarargs(10, 20, 30, 40, 50));
        System.out.println();

        System.out.println("✅ Lektion 06 abgeschlossen!\n");
    }

    // ============================================================
    //  METHODEN-DEFINITIONEN
    // ============================================================

    /**
     * Gibt eine Begrüssungsnachricht aus.
     * @param name Der Name der Person
     */
    static void begruessung(String name) {
        System.out.println("Hallo, " + name + "! Willkommen zu Lektion 06.");
    }

    /**
     * Zeichnet eine Trennlinie.
     */
    static void trennlinie() {
        System.out.println("─────────────────────────────");
    }

    /**
     * Addiert zwei ganze Zahlen.
     * @param a Erste Zahl
     * @param b Zweite Zahl
     * @return Die Summe von a und b
     */
    static int addieren(int a, int b) {
        return a + b;
    }

    // Überladene Version für double
    static double addieren(double a, double b) {
        return a + b;
    }

    // Überladene Version für drei ints
    static int addieren(int a, int b, int c) {
        return a + b + c;
    }

    // Überladene Version für Strings (Verkettung)
    static String addieren(String a, String b) {
        return a + b;
    }

    /**
     * Berechnet die Fläche eines Kreises.
     * @param radius Radius des Kreises
     * @return Fläche = π × r²
     */
    static double kreisFlaeche(double radius) {
        return Math.PI * radius * radius;
    }

    /**
     * Prüft ob eine Person volljährig ist.
     * @param alter Das Alter der Person
     * @return true wenn Alter >= 18
     */
    static boolean istVolljährig(int alter) {
        return alter >= 18;
    }

    /**
     * Versucht x zu verdoppeln – hat aber keinen Effekt auf das Original,
     * da primitive Typen per Wert übergeben werden.
     */
    static void verdoppeln(int x) {
        x = x * 2;
        System.out.println("  In der Methode: x = " + x + " (nur die Kopie wird geändert)");
    }

    /**
     * Setzt das erste Element eines Arrays.
     * Arrays werden als Referenz übergeben – Änderungen wirken auf das Original!
     */
    static void erstesElementSetzen(int[] array, int wert) {
        array[0] = wert;
    }

    /**
     * Berechnet die Fakultät einer Zahl rekursiv.
     * Basisfall: fakultaet(0) = 1, fakultaet(1) = 1
     * Rekursionsfall: fakultaet(n) = n × fakultaet(n-1)
     */
    static long fakultaet(int n) {
        if (n <= 1) return 1;       // Basisfall (Abbruchbedingung!)
        return n * fakultaet(n - 1); // Rekursiver Aufruf
    }

    /**
     * Berechnet die n-te Fibonacci-Zahl rekursiv.
     * Basisfall: fib(0) = 0, fib(1) = 1
     * Rekursionsfall: fib(n) = fib(n-1) + fib(n-2)
     */
    static int fibonacci(int n) {
        if (n == 0) return 0;  // Basisfall
        if (n == 1) return 1;  // Basisfall
        return fibonacci(n - 1) + fibonacci(n - 2);  // Rekursiver Aufruf
    }

    /**
     * Summiert eine variable Anzahl von Zahlen (Varargs).
     * @param zahlen Beliebig viele int-Werte
     * @return Die Summe aller Zahlen
     */
    static int summeVarargs(int... zahlen) {
        int summe = 0;
        for (int z : zahlen) {
            summe += z;
        }
        return summe;
    }
}

