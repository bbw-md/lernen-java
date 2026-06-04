package ch.diethelm.lektion13_enums;

/**
 * ============================================================
 *  LEKTION 13 – Enums (Aufzählungstypen)
 * ============================================================
 *
 *  In dieser Lektion lernst du:
 *  - Was ein Enum ist und warum man ihn verwendet
 *  - Einfache Enums deklarieren und verwenden
 *  - Enums mit Feldern, Konstruktoren und Methoden
 *  - values(), valueOf(), ordinal(), name()
 *  - switch-Ausdruck mit Enums (Java 14+)
 *  - Enums in der Praxis (Wochentage, Ampel, Himmelsrichtungen)
 */
public class Lektion13_Enums {

    public static void main(String[] args) {
        starten();
    }

    public static void starten() {
        System.out.println("========================================");
        System.out.println("  LEKTION 13 – Enums");
        System.out.println("========================================\n");

        einfacherEnumDemo();
        enumMitFelderDemo();
        enumMethodenDemo();
        switchMitEnumDemo();
        enumInPraxisDemo();
    }

    // ============================================================
    //  1. EINFACHER ENUM
    // ============================================================

    // Ein Enum ist ein spezieller Datentyp mit einer festen Menge
    // vordefinierter Konstanten. Besser als "magic numbers" oder Strings!

    enum Wochentag {
        MONTAG, DIENSTAG, MITTWOCH, DONNERSTAG, FREITAG, SAMSTAG, SONNTAG
    }

    static void einfacherEnumDemo() {
        System.out.println("--- 1. Einfacher Enum: Wochentag ---");

        // Enum-Wert zuweisen
        Wochentag heute = Wochentag.MITTWOCH;
        System.out.println("Heute ist: " + heute);

        // name() – gibt den Namen als String zurück
        System.out.println("name()    : " + heute.name());

        // ordinal() – gibt die Position (0-basiert) zurück
        System.out.println("ordinal() : " + heute.ordinal()
                + "  (MONTAG=0, DIENSTAG=1, MITTWOCH=2, ...)");

        // values() – gibt alle Enum-Werte als Array zurück
        System.out.println("\nAlle Wochentage (values()):");
        for (Wochentag tag : Wochentag.values()) {
            System.out.println("  " + tag.ordinal() + " → " + tag);
        }

        // valueOf() – String → Enum
        Wochentag freitag = Wochentag.valueOf("FREITAG");
        System.out.println("\nvalueOf(\"FREITAG\") : " + freitag);

        // Vergleichen: Enums mit == vergleichen (kein .equals() nötig!)
        System.out.println("heute == MITTWOCH  : " + (heute == Wochentag.MITTWOCH));
        System.out.println("heute == MONTAG    : " + (heute == Wochentag.MONTAG));
        System.out.println();
    }

    // ============================================================
    //  2. ENUM MIT FELDERN UND KONSTRUKTOR
    // ============================================================

    // Enums können Felder, Konstruktoren und Methoden haben.
    // Der Konstruktor ist IMMER private (automatisch).

    enum Planet {
        MERKUR  (3.303e+23, 2.4397e6),
        VENUS   (4.869e+24, 6.0518e6),
        ERDE    (5.976e+24, 6.37814e6),
        MARS    (6.421e+23, 3.3972e6);

        private final double masse;      // in Kilogramm
        private final double radius;     // in Meter

        // Enum-Konstruktor (immer private)
        Planet(double masse, double radius) {
            this.masse  = masse;
            this.radius = radius;
        }

        // Methode: Gewicht auf diesem Planeten
        double oberflaechenGewicht(double erdGewicht) {
            final double G = 6.67300E-11;  // Gravitationskonstante
            double g = (G * masse) / (radius * radius);
            return erdGewicht * g / 9.81;
        }

        double getMasse()  { return masse; }
        double getRadius() { return radius; }
    }

    static void enumMitFelderDemo() {
        System.out.println("--- 2. Enum mit Feldern: Planet ---");

        double erdGewicht = 75.0; // kg auf der Erde
        System.out.printf("Gewicht einer Person (%.0f kg auf der Erde) auf anderen Planeten:%n",
                erdGewicht);

        for (Planet p : Planet.values()) {
            System.out.printf("  %-8s → %.2f kg%n",
                    p, p.oberflaechenGewicht(erdGewicht));
        }
        System.out.println();
    }

    // ============================================================
    //  3. ENUM MIT ABSTRAKTEN METHODEN
    // ============================================================

    // Jeder Enum-Wert kann eine Methode unterschiedlich implementieren!

    enum Rechenoperation {
        PLUS("+") {
            @Override
            public double berechne(double x, double y) { return x + y; }
        },
        MINUS("-") {
            @Override
            public double berechne(double x, double y) { return x - y; }
        },
        MAL("×") {
            @Override
            public double berechne(double x, double y) { return x * y; }
        },
        GETEILT("÷") {
            @Override
            public double berechne(double x, double y) { return x / y; }
        };

        private final String symbol;

        Rechenoperation(String symbol) { this.symbol = symbol; }

        // Abstrakte Methode – jeder Wert implementiert sie selbst
        public abstract double berechne(double x, double y);

        public String getSymbol() { return symbol; }
    }

    static void enumMethodenDemo() {
        System.out.println("--- 3. Enum mit abstrakten Methoden: Rechenoperation ---");

        double a = 10, b = 4;
        for (Rechenoperation op : Rechenoperation.values()) {
            System.out.printf("  %.0f %s %.0f = %.2f%n",
                    a, op.getSymbol(), b, op.berechne(a, b));
        }
        System.out.println();
    }

    // ============================================================
    //  4. SWITCH-AUSDRUCK MIT ENUM (Java 14+)
    // ============================================================

    enum Ampel { ROT, GELB, GRUEN }

    static void switchMitEnumDemo() {
        System.out.println("--- 4. switch-Ausdruck mit Enum ---");

        for (Ampel zustand : Ampel.values()) {
            // Moderner switch-Ausdruck (Java 14+) – keine break-Anweisung nötig!
            String anweisung = switch (zustand) {
                case ROT   -> "Stopp! Nicht fahren.";
                case GELB  -> "Achtung! Bremsen oder fahren.";
                case GRUEN -> "Fahren!";
            };
            System.out.println("  " + zustand + " → " + anweisung);
        }
        System.out.println();
    }

    // ============================================================
    //  5. ENUM IN DER PRAXIS
    // ============================================================

    enum Himmelsrichtung {
        NORD(0), OST(90), SUED(180), WEST(270);

        private final int grad;
        Himmelsrichtung(int grad) { this.grad = grad; }
        public int getGrad() { return grad; }

        // Gegenrichtung berechnen
        public Himmelsrichtung gegenrichtung() {
            return switch (this) {
                case NORD -> SUED;
                case OST  -> WEST;
                case SUED -> NORD;
                case WEST -> OST;
            };
        }
    }

    enum Jahreszeit {
        FRUEHLING("März–Mai",      "🌸"),
        SOMMER   ("Juni–August",   "☀️"),
        HERBST   ("September–Nov", "🍂"),
        WINTER   ("Dezember–Feb",  "❄️");

        private final String monate;
        private final String emoji;

        Jahreszeit(String monate, String emoji) {
            this.monate = monate;
            this.emoji  = emoji;
        }

        public String getMonate() { return monate; }
        public String getEmoji()  { return emoji; }
    }

    static void enumInPraxisDemo() {
        System.out.println("--- 5. Enums in der Praxis ---");

        System.out.println("Himmelsrichtungen:");
        for (Himmelsrichtung h : Himmelsrichtung.values()) {
            System.out.printf("  %-4s  %3d°  Gegenrichtung: %s%n",
                    h, h.getGrad(), h.gegenrichtung());
        }

        System.out.println("\nJahreszeiten:");
        for (Jahreszeit j : Jahreszeit.values()) {
            System.out.printf("  %s %-10s  %s%n",
                    j.getEmoji(), j, j.getMonate());
        }

        System.out.println();
        System.out.println("✅ Lektion 13 abgeschlossen!\n");
    }
}

