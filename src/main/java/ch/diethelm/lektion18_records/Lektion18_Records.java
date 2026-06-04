package ch.diethelm.lektion18_records;

import java.util.*;
import java.util.stream.*;

/**
 * ============================================================
 *  LEKTION 18 – Records & Pattern Matching (Java 16–21)
 * ============================================================
 *
 *  In dieser Lektion lernst du:
 *  - Records: kompakte, immutable Datenklassen (Java 16+)
 *  - Compact Constructor: Validierung in Records
 *  - Eigene Methoden in Records
 *  - instanceof Pattern Matching (Java 16+): if (obj instanceof String s)
 *  - switch Pattern Matching (Java 21): switch(obj) { case String s -> ... }
 *  - Sealed Interfaces: sealed interface Shape permits ...
 *  - Kombination: sealed + records + switch Pattern Matching
 */
public class Lektion18_Records {

    public static void main(String[] args) {
        starten();
    }

    public static void starten() {
        System.out.println("========================================");
        System.out.println("  LEKTION 18 – Records & Pattern Matching");
        System.out.println("========================================\n");

        recordGrundlagenDemo();
        recordMethodenDemo();
        recordValidierungDemo();
        instanceofPatternDemo();
        switchPatternDemo();
        sealedInterfaceDemo();
    }

    // ============================================================
    //  1. RECORD-GRUNDLAGEN
    // ============================================================

    // Ein Record ist eine IMMUTABLE Datenklasse.
    // Java generiert automatisch: Konstruktor, Getter, equals(), hashCode(), toString()

    // Traditionelle Klasse (viel Boilerplate-Code):
    static class PunktAlteArt {
        private final double x;
        private final double y;
        public PunktAlteArt(double x, double y) { this.x = x; this.y = y; }
        public double getX() { return x; }
        public double getY() { return y; }
        @Override public String toString() { return "Punkt(" + x + ", " + y + ")"; }
        @Override public boolean equals(Object o) {
            if (!(o instanceof PunktAlteArt p)) return false;
            return x == p.x && y == p.y;
        }
        @Override public int hashCode() { return Objects.hash(x, y); }
    }

    // Als Record – nur 1 Zeile! Alles automatisch generiert:
    record Punkt(double x, double y) {}

    // Weitere einfache Records:
    record Person(String name, int alter) {}
    record Farbe(int rot, int gruen, int blau) {}
    record Koordinate(String name, double breite, double laenge) {}

    static void recordGrundlagenDemo() {
        System.out.println("--- 1. Record-Grundlagen ---");
        System.out.println("  record Punkt(double x, double y) {}  ← eine Zeile!\n");

        Punkt p1 = new Punkt(3.0, 4.0);
        Punkt p2 = new Punkt(1.5, 2.5);
        Punkt p3 = new Punkt(3.0, 4.0);

        // Zugriff auf Komponenten (accessor methods, kein "get" Präfix!)
        System.out.println("p1.x()   = " + p1.x());
        System.out.println("p1.y()   = " + p1.y());

        // toString() automatisch generiert
        System.out.println("toString : " + p1);

        // equals() vergleicht Inhalt (nicht Referenz!)
        System.out.println("p1 == p3 : " + (p1 == p3) + "  (Referenz, false)");
        System.out.println("p1.equals(p3): " + p1.equals(p3) + "  (Inhalt, true!)");

        // hashCode() automatisch konsistent mit equals()
        System.out.println("p1.hashCode() == p3.hashCode(): " + (p1.hashCode() == p3.hashCode()));

        // Records sind IMMUTABLE (unveränderlich)
        // p1.x = 5.0;  // FEHLER! Keine Setter vorhanden.

        // Record in Collections
        Person alice = new Person("Alice", 30);
        Person bob   = new Person("Bob",   25);
        List<Person> personen = List.of(alice, bob);
        personen.stream()
                .sorted(Comparator.comparing(Person::name))
                .forEach(System.out::println);

        // Record als Map-Schlüssel (hashCode/equals korrekt!)
        Map<Punkt, String> beschriftungen = new HashMap<>();
        beschriftungen.put(new Punkt(0, 0), "Ursprung");
        System.out.println("\nPunkt(0,0) → " + beschriftungen.get(new Punkt(0, 0)));
        System.out.println();
    }

    // ============================================================
    //  2. METHODEN IN RECORDS
    // ============================================================

    record PunktMitMethoden(double x, double y) {

        // Eigene Instanzmethoden sind möglich!
        public double distanzZumUrsprung() {
            return Math.sqrt(x * x + y * y);
        }

        public double distanzZu(PunktMitMethoden anderer) {
            double dx = this.x - anderer.x;
            double dy = this.y - anderer.y;
            return Math.sqrt(dx * dx + dy * dy);
        }

        // Statische Methoden auch möglich
        public static PunktMitMethoden ursprung() {
            return new PunktMitMethoden(0, 0);
        }

        // "With"-Pattern: neues Objekt mit geändertem Feld zurückgeben
        public PunktMitMethoden mitX(double neuesX) {
            return new PunktMitMethoden(neuesX, this.y);
        }
    }

    record Rechteck(double breite, double hoehe) {
        public double flaeche()    { return breite * hoehe; }
        public double umfang()     { return 2 * (breite + hoehe); }
        public boolean istQuadrat() { return breite == hoehe; }
    }

    static void recordMethodenDemo() {
        System.out.println("--- 2. Methoden in Records ---");

        PunktMitMethoden p = new PunktMitMethoden(3.0, 4.0);
        System.out.println("Punkt:                    " + p);
        System.out.printf ("Distanz zum Ursprung:     %.2f%n", p.distanzZumUrsprung());

        PunktMitMethoden q = new PunktMitMethoden(6.0, 8.0);
        System.out.printf ("Distanz zu %s:   %.2f%n", q, p.distanzZu(q));

        PunktMitMethoden ursprung = PunktMitMethoden.ursprung();
        System.out.println("Statisch: Ursprung:       " + ursprung);

        PunktMitMethoden verschoben = p.mitX(10.0);
        System.out.println("Mit x=10.0:               " + verschoben);

        Rechteck r1 = new Rechteck(5.0, 3.0);
        Rechteck r2 = new Rechteck(4.0, 4.0);
        System.out.printf("\nRechteck %s → Fläche: %.1f, Umfang: %.1f, Quadrat: %s%n",
                r1, r1.flaeche(), r1.umfang(), r1.istQuadrat());
        System.out.printf("Rechteck %s → Fläche: %.1f, Umfang: %.1f, Quadrat: %s%n",
                r2, r2.flaeche(), r2.umfang(), r2.istQuadrat());
        System.out.println();
    }

    // ============================================================
    //  3. COMPACT CONSTRUCTOR – Validierung
    // ============================================================

    record Alter(int jahre) {
        // Compact Constructor: Parameter heissen gleich wie Komponenten
        // Kein this.jahre = jahre nötig – wird automatisch zugewiesen!
        Alter {
            if (jahre < 0 || jahre > 150) {
                throw new IllegalArgumentException("Alter muss zwischen 0 und 150 liegen, war: " + jahre);
            }
        }
    }

    record Email(String adresse) {
        Email {
            if (adresse == null || !adresse.contains("@")) {
                throw new IllegalArgumentException("Ungültige E-Mail: " + adresse);
            }
            adresse = adresse.toLowerCase().strip();  // Normalisierung
        }
    }

    static void recordValidierungDemo() {
        System.out.println("--- 3. Compact Constructor – Validierung ---");

        Alter a1 = new Alter(25);
        System.out.println("Alter(25): " + a1);

        try {
            Alter ungueltig = new Alter(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Alter(-5): " + e.getMessage());
        }

        Email mail = new Email("  USER@Example.COM  ");
        System.out.println("Email normalisiert: " + mail);  // Lowercase + strip

        try {
            Email ungueltig = new Email("keinAtZeichen");
        } catch (IllegalArgumentException e) {
            System.out.println("Ungültige Email: " + e.getMessage());
        }
        System.out.println();
    }

    // ============================================================
    //  4. INSTANCEOF PATTERN MATCHING (Java 16+)
    // ============================================================

    static void instanceofPatternDemo() {
        System.out.println("--- 4. instanceof Pattern Matching (Java 16+) ---");

        List<Object> objekte = List.of("Hallo", 42, 3.14, true, List.of(1, 2, 3));

        System.out.println("Ohne Pattern Matching (alt):");
        for (Object o : objekte) {
            if (o instanceof String) {
                String s = (String) o;          // Expliziter Cast nötig
                System.out.println("  String[" + s.length() + "]: " + s);
            } else if (o instanceof Integer) {
                Integer i = (Integer) o;
                System.out.println("  Integer: " + i);
            }
        }

        System.out.println("\nMit Pattern Matching (Java 16+):");
        for (Object o : objekte) {
            // Pattern Variable 's' direkt verfügbar – kein Cast mehr!
            if (o instanceof String s) {
                System.out.println("  String[" + s.length() + "]: " + s);
            } else if (o instanceof Integer i) {
                System.out.println("  Integer: " + (i * 2) + " (verdoppelt)");
            } else if (o instanceof Double d) {
                System.out.printf("  Double:  %.4f%n", d);
            } else if (o instanceof Boolean b) {
                System.out.println("  Boolean: " + (b ? "wahr" : "falsch"));
            } else if (o instanceof List<?> liste) {
                System.out.println("  List(" + liste.size() + "): " + liste);
            }
        }

        // Bedingungen kombinierbar mit && (Java 16+)
        Object wert = "Hallo Java";
        if (wert instanceof String s && s.length() > 5) {
            System.out.println("\nString länger als 5: " + s);
        }
        System.out.println();
    }

    // ============================================================
    //  5. SWITCH PATTERN MATCHING (Java 21)
    // ============================================================

    static String beschreibe(Object obj) {
        return switch (obj) {
            case Integer i when i < 0     -> "Negative Zahl: " + i;
            case Integer i                -> "Positive Zahl: " + i;
            case Double d                 -> String.format("Kommazahl: %.2f", d);
            case String s when s.isBlank()-> "Leerer String";
            case String s                 -> "Text[" + s.length() + "]: \"" + s + "\"";
            case null                     -> "Null-Wert";
            default                       -> "Unbekannter Typ: " + obj.getClass().getSimpleName();
        };
    }

    static void switchPatternDemo() {
        System.out.println("--- 5. switch Pattern Matching (Java 21) ---");

        List<Object> testWerte = Arrays.asList(42, -7, 3.14, "Hallo", "   ", null, true);
        for (Object o : testWerte) {
            System.out.println("  " + beschreibe(o));
        }
        System.out.println();
    }

    // ============================================================
    //  6. SEALED INTERFACES + RECORDS + PATTERN MATCHING
    // ============================================================

    // Sealed Interface: nur die erlaubten Klassen dürfen implementieren
    sealed interface Form permits Kreis, Rechteck18, Dreieck {
        double flaeche();
        double umfang();
    }

    record Kreis(double radius) implements Form {
        public double flaeche() { return Math.PI * radius * radius; }
        public double umfang()  { return 2 * Math.PI * radius; }
    }

    record Rechteck18(double breite, double hoehe) implements Form {
        public double flaeche() { return breite * hoehe; }
        public double umfang()  { return 2 * (breite + hoehe); }
    }

    record Dreieck(double a, double b, double c) implements Form {
        public double flaeche() {
            double s = (a + b + c) / 2;
            return Math.sqrt(s * (s-a) * (s-b) * (s-c)); // Heron-Formel
        }
        public double umfang() { return a + b + c; }
    }

    // switch ist EXHAUSTIV (vollständig) – kein default nötig!
    static String formBeschreibung(Form f) {
        return switch (f) {
            case Kreis k       -> String.format("Kreis (r=%.1f): Fläche=%.2f", k.radius(), k.flaeche());
            case Rechteck18 r  -> String.format("Rechteck (%.1f×%.1f): Fläche=%.2f", r.breite(), r.hoehe(), r.flaeche());
            case Dreieck d     -> String.format("Dreieck (%.1f,%.1f,%.1f): Fläche=%.2f", d.a(), d.b(), d.c(), d.flaeche());
        };
    }

    static void sealedInterfaceDemo() {
        System.out.println("--- 6. Sealed Interface + Records + switch Pattern ---");
        System.out.println("  sealed interface Form permits Kreis, Rechteck18, Dreieck\n");

        List<Form> formen = List.of(
                new Kreis(5.0),
                new Rechteck18(4.0, 6.0),
                new Dreieck(3.0, 4.0, 5.0),
                new Kreis(1.0)
        );

        for (Form f : formen) {
            System.out.println("  " + formBeschreibung(f));
        }

        // Gesamtfläche mit Streams
        double gesamtFlaeche = formen.stream()
                .mapToDouble(Form::flaeche)
                .sum();
        System.out.printf("%nGesamtfläche: %.2f%n", gesamtFlaeche);

        // Grösste Form finden
        formen.stream()
                .max(Comparator.comparingDouble(Form::flaeche))
                .ifPresent(f -> System.out.println("Grösste Form: " + formBeschreibung(f)));

        System.out.println();
        System.out.println("✅ Lektion 18 abgeschlossen!\n");
    }
}

