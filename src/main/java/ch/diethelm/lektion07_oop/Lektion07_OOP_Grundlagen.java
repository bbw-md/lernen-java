package ch.diethelm.lektion07_oop;

/**
 * ============================================================
 *  LEKTION 07 – OOP Grundlagen: Klassen & Objekte
 * ============================================================
 *
 *  In dieser Lektion lernst du:
 *  - Was eine Klasse ist (Bauplan)
 *  - Was ein Objekt ist (Instanz des Bauplans)
 *  - Attribute (Felder) und Methoden
 *  - Konstruktoren
 *  - Kapselung mit private + Getter/Setter
 *  - Das Schlüsselwort "this"
 *  - toString()-Methode
 */
public class Lektion07_OOP_Grundlagen {

    public static void main(String[] args) {
        starten();
    }

    public static void starten() {
        System.out.println("========================================");
        System.out.println("  LEKTION 07 – OOP: Klassen & Objekte");
        System.out.println("========================================\n");

        // --------------------------------------------------------
        // 1. OBJEKTE ERSTELLEN (Instanzierung)
        // --------------------------------------------------------
        System.out.println("--- 1. Objekte erstellen ---");

        // Mit "new" wird ein Objekt (Instanz) der Klasse erstellt
        Person person1 = new Person("Alice", 30, "alice@example.com");
        Person person2 = new Person("Bob", 25, "bob@example.com");
        Person person3 = new Person(); // Standard-Konstruktor

        System.out.println("Person 1: " + person1);  // ruft toString() auf
        System.out.println("Person 2: " + person2);
        System.out.println("Person 3: " + person3);
        System.out.println();

        // --------------------------------------------------------
        // 2. METHODEN AUFRUFEN
        // --------------------------------------------------------
        System.out.println("--- 2. Methoden aufrufen ---");

        person1.vorstellen();
        System.out.println("Alice ist volljährig: " + person1.istVolljährig());
        person1.geburtstagsFeieren();
        System.out.println("Alice nach Geburtstag: " + person1);
        System.out.println();

        // --------------------------------------------------------
        // 3. GETTER UND SETTER
        // --------------------------------------------------------
        System.out.println("--- 3. Getter und Setter (Kapselung) ---");

        System.out.println("Name von Bob: " + person2.getName());
        System.out.println("Alter von Bob: " + person2.getAlter());

        // Setter mit Validierung
        person2.setAlter(28);
        System.out.println("Alter nach setAlter(28): " + person2.getAlter());

        person2.setAlter(-5);  // ungültig – wird ignoriert (Validierung im Setter)
        System.out.println("Alter nach setAlter(-5): " + person2.getAlter() + " (unverändert)");
        System.out.println();

        // --------------------------------------------------------
        // 4. STATISCHE FELDER UND METHODEN
        // --------------------------------------------------------
        System.out.println("--- 4. Statische Felder & Methoden ---");

        // Statische Felder/Methoden gehören zur KLASSE, nicht zu einem Objekt.
        System.out.println("Anzahl erstellter Personen: " + Person.getAnzahlPersonen());

        String gruss = Person.erstelleGruss("Welt");
        System.out.println(gruss);
        System.out.println();

        // --------------------------------------------------------
        // 5. OBJEKT-VERGLEICH
        // --------------------------------------------------------
        System.out.println("--- 5. Objekt-Vergleich ---");

        Person a = new Person("Carla", 22, "carla@test.com");
        Person b = new Person("Carla", 22, "carla@test.com");
        Person c = a;  // c zeigt auf DASSELBE Objekt wie a

        // == prüft ob es DASSELBE Objekt (gleiche Referenz) ist:
        System.out.println("a == b  (gleiche Referenz?): " + (a == b));   // false
        System.out.println("a == c  (gleiche Referenz?): " + (a == c));   // true
        // equals() prüft ob Objekte INHALTLICH gleich sind (wir haben es überschrieben):
        System.out.println("a.equals(b) (gleicher Inhalt?): " + a.equals(b)); // true
        System.out.println();

        System.out.println("✅ Lektion 07 abgeschlossen!\n");
    }
}

