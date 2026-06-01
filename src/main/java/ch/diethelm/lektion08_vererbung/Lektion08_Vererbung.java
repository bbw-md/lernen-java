package ch.diethelm.lektion08_vererbung;

/**
 * ============================================================
 *  LEKTION 08 – Vererbung (Inheritance)
 * ============================================================
 *
 *  In dieser Lektion lernst du:
 *  - Was Vererbung ist und warum man sie nutzt
 *  - extends – eine Klasse von einer anderen erben lassen
 *  - super – auf die Elternklasse zugreifen
 *  - Methoden überschreiben (@Override)
 *  - Polymorphismus – verschiedene Objekte durch den gleichen Typ ansprechen
 *  - instanceof-Operator
 *  - final – Vererbung verhindern
 */
public class Lektion08_Vererbung {

    public static void main(String[] args) {
        starten();
    }

    public static void starten() {
        System.out.println("========================================");
        System.out.println("  LEKTION 08 – Vererbung");
        System.out.println("========================================\n");

        // --------------------------------------------------------
        // 1. OBJEKTE DER UNTERKLASSEN ERSTELLEN
        // --------------------------------------------------------
        System.out.println("--- 1. Objekte erstellen ---");

        Tier hund = new Hund("Rex", 5);
        Tier katze = new Katze("Mimi", 3);
        Tier vogel = new Vogel("Tweety", 2);

        System.out.println(hund);
        System.out.println(katze);
        System.out.println(vogel);
        System.out.println();

        // --------------------------------------------------------
        // 2. METHODEN AUFRUFEN (Polymorphismus)
        // --------------------------------------------------------
        // Polymorphismus: Verschiedene Klassen reagieren unterschiedlich
        // auf denselben Methodenaufruf.
        System.out.println("--- 2. Polymorphismus – lautGeben() ---");

        Tier[] tiere = {hund, katze, vogel};
        for (Tier tier : tiere) {
            System.out.print(tier.getName() + ": ");
            tier.lautGeben();  // Jedes Tier reagiert anders!
        }
        System.out.println();

        // --------------------------------------------------------
        // 3. METHODEN AUS ELTERNKLASSE NUTZEN
        // --------------------------------------------------------
        System.out.println("--- 3. Gemeinsame Methoden aus der Elternklasse ---");
        hund.essen();
        katze.essen();
        System.out.println();

        // --------------------------------------------------------
        // 4. INSTANCEOF
        // --------------------------------------------------------
        System.out.println("--- 4. instanceof-Operator ---");

        System.out.println("hund instanceof Hund  : " + (hund instanceof Hund));
        System.out.println("hund instanceof Tier  : " + (hund instanceof Tier));   // true, weil Hund extends Tier
        System.out.println("hund instanceof Katze : " + (hund instanceof Katze));  // false

        // Pattern Matching für instanceof (seit Java 16):
        if (hund instanceof Hund konkreterHund) {
            konkreterHund.apportieren();  // Methode nur in Hund vorhanden
        }
        System.out.println();

        // --------------------------------------------------------
        // 5. CASTING
        // --------------------------------------------------------
        System.out.println("--- 5. Casting ---");

        Tier tier = new Hund("Bello", 4);
        // Upcast: Hund → Tier (automatisch, immer sicher)
        // Downcast: Tier → Hund (manuell, nur wenn Objekt wirklich ein Hund ist)
        if (tier instanceof Hund) {
            Hund bello = (Hund) tier;   // Downcast
            bello.apportieren();
        }
        System.out.println();

        System.out.println("✅ Lektion 08 abgeschlossen!\n");
    }
}

