package ch.diethelm.lektion09_interfaces;

/**
 * ============================================================
 *  LEKTION 09 – Interfaces & Abstrakte Klassen
 * ============================================================
 *
 *  In dieser Lektion lernst du:
 *  - Was ein Interface ist (Vertrag / Schnittstelle)
 *  - Wie man ein Interface implementiert (implements)
 *  - Was eine abstrakte Klasse ist
 *  - Unterschied: Interface vs. abstrakte Klasse
 *  - Mehrfaches Implementieren von Interfaces
 *  - Default-Methoden in Interfaces (seit Java 8)
 */
public class Lektion09_Interfaces {

    public static void main(String[] args) {
        starten();
    }

    public static void starten() {
        System.out.println("========================================");
        System.out.println("  LEKTION 09 – Interfaces & Abstrakte Klassen");
        System.out.println("========================================\n");

        // --------------------------------------------------------
        // 1. INTERFACE VERWENDEN
        // --------------------------------------------------------
        System.out.println("--- 1. Interface verwenden ---");

        // Objekte, die Formular implementieren:
        Geometrisch kreis   = new Kreis(5.0);
        Geometrisch rechteck = new Rechteck(4.0, 6.0);
        Geometrisch dreieck  = new Dreieck(3.0, 4.0, 5.0, 6.0);

        Geometrisch[] formen = {kreis, rechteck, dreieck};

        System.out.printf("%-15s %-15s %-15s%n", "Form", "Fläche", "Umfang");
        System.out.println("─".repeat(45));

        for (Geometrisch form : formen) {
            System.out.printf("%-15s %-15.4f %-15.4f%n",
                form.getClass().getSimpleName(),
                form.flaeche(),
                form.umfang());
        }
        System.out.println();

        // --------------------------------------------------------
        // 2. MEHRERE INTERFACES IMPLEMENTIEREN
        // --------------------------------------------------------
        System.out.println("--- 2. Mehrere Interfaces implementieren ---");

        Drucker drucker = new ModernerDrucker();
        drucker.drucken("Mein Dokument");
        drucker.scannen();  // kommt aus Scannergerät-Interface
        System.out.println();

        // --------------------------------------------------------
        // 3. ABSTRAKTE KLASSE
        // --------------------------------------------------------
        System.out.println("--- 3. Abstrakte Klasse ---");

        Fahrzeug auto    = new Auto("VW Golf", 150);
        Fahrzeug fahrrad = new Fahrrad("Trek", 3);

        fahrzeugInfo(auto);
        fahrzeugInfo(fahrrad);
        System.out.println();

        // --------------------------------------------------------
        // 4. INTERFACE VS. ABSTRAKTE KLASSE – Zusammenfassung
        // --------------------------------------------------------
        System.out.println("--- 4. Vergleich: Interface vs. Abstrakte Klasse ---");
        System.out.println("  Interface:");
        System.out.println("   ✔ Kein Konstruktor");
        System.out.println("   ✔ Alle Methoden öffentlich (implizit)");
        System.out.println("   ✔ Klasse kann MEHRERE Interfaces implementieren");
        System.out.println("   ✔ Kein Zustand (nur Konstanten erlaubt)");
        System.out.println("   ✔ Ideal für: 'Was kann das Objekt?' (Fähigkeiten)");
        System.out.println();
        System.out.println("  Abstrakte Klasse:");
        System.out.println("   ✔ Kann Konstruktoren haben");
        System.out.println("   ✔ Kann konkrete Methoden UND abstrakte Methoden haben");
        System.out.println("   ✔ Kann Felder mit verschiedener Sichtbarkeit haben");
        System.out.println("   ✔ Klasse kann nur EINE abstrakte Klasse erweitern");
        System.out.println("   ✔ Ideal für: 'Was ist das Objekt?' (Typhierarchie)");
        System.out.println();

        System.out.println("✅ Lektion 09 abgeschlossen!\n");
    }

    static void fahrzeugInfo(Fahrzeug fz) {
        System.out.print(fz.marke + " (" + fz.getClass().getSimpleName() + "): ");
        fz.fahren();
        System.out.println("  Reichweite: " + fz.reichweiteBerechnen() + " km");
    }
}

