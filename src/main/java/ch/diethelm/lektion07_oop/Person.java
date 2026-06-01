package ch.diethelm.lektion07_oop;

import java.util.Objects;

/**
 * Die Klasse "Person" ist ein BAUPLAN für Person-Objekte.
 *
 * Konzepte in dieser Klasse:
 * - private Attribute (Kapselung)
 * - Konstruktoren (Standard + parametrisiert)
 * - Getter & Setter mit Validierung
 * - this-Schlüsselwort
 * - Statische Felder und Methoden
 * - toString(), equals() – Überschreiben von Object-Methoden
 */
public class Person {

    // ============================================================
    //  ATTRIBUTE (Felder)
    //  private = nur innerhalb dieser Klasse direkt zugreifbar
    // ============================================================

    private String name;
    private int alter;
    private String email;

    // Statisches Feld: gehört zur KLASSE, nicht zu einem einzelnen Objekt.
    // Zählt, wie viele Person-Objekte bisher erstellt wurden.
    private static int anzahlPersonen = 0;

    // ============================================================
    //  KONSTRUKTOREN
    //  Ein Konstruktor wird beim Erstellen eines Objekts aufgerufen.
    //  Er hat denselben Namen wie die Klasse und keinen Rückgabetyp.
    // ============================================================

    /**
     * Standard-Konstruktor (kein Parameter)
     * Wird aufgerufen bei: new Person()
     */
    public Person() {
        this.name  = "Unbekannt";
        this.alter = 0;
        this.email = "";
        anzahlPersonen++;
    }

    /**
     * Parametrisierter Konstruktor
     * Wird aufgerufen bei: new Person("Alice", 30, "alice@example.com")
     *
     * @param name  Name der Person
     * @param alter Alter der Person
     * @param email E-Mail-Adresse der Person
     */
    public Person(String name, int alter, String email) {
        // "this." bezieht sich auf das aktuelle Objekt.
        // Es unterscheidet den Parameter "name" vom Feld "this.name".
        this.name  = name;
        this.alter = alter;
        this.email = email;
        anzahlPersonen++;
    }

    // ============================================================
    //  METHODEN (Verhalten)
    // ============================================================

    /**
     * Gibt eine Vorstellung der Person aus.
     */
    public void vorstellen() {
        System.out.println("Hallo, ich bin " + name + ", " + alter + " Jahre alt. E-Mail: " + email);
    }

    /**
     * Prüft, ob die Person volljährig ist.
     * @return true wenn Alter >= 18
     */
    public boolean istVolljährig() {
        return this.alter >= 18;
    }

    /**
     * Erhöht das Alter um 1 (Geburtstag feiern).
     */
    public void geburtstagsFeieren() {
        this.alter++;
        System.out.println("🎂 Herzlichen Glückwunsch, " + name + "! Du bist jetzt " + alter + ".");
    }

    // ============================================================
    //  STATISCHE METHODEN
    //  Können ohne Objekt aufgerufen werden: Person.methodenName()
    // ============================================================

    /**
     * Gibt die Anzahl erstellter Person-Objekte zurück.
     */
    public static int getAnzahlPersonen() {
        return anzahlPersonen;
    }

    /**
     * Erstellt einen Gruss-String (statische Hilfsmethode).
     */
    public static String erstelleGruss(String empfaenger) {
        return "Hallo, " + empfaenger + "! Schön, dich zu sehen.";
    }

    // ============================================================
    //  GETTER & SETTER (Kapselung)
    //  Kontrollierter Zugriff auf private Felder
    // ============================================================

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.isBlank()) {
            this.name = name;
        }
    }

    public int getAlter() {
        return alter;
    }

    public void setAlter(int alter) {
        // Validierung: Alter muss zwischen 0 und 150 liegen
        if (alter >= 0 && alter <= 150) {
            this.alter = alter;
        } else {
            System.out.println("⚠️ Ungültiges Alter: " + alter + " – Wert wurde nicht übernommen.");
        }
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // ============================================================
    //  ÜBERSCHRIEBENE OBJECT-METHODEN
    // ============================================================

    /**
     * toString() wird automatisch aufgerufen, wenn ein Objekt in einen
     * String umgewandelt wird (z.B. bei System.out.println(person)).
     */
    @Override
    public String toString() {
        return "Person{name='" + name + "', alter=" + alter + ", email='" + email + "'}";
    }

    /**
     * equals() vergleicht zwei Objekte inhaltlich.
     * Ohne Überschreiben würde == verwendet (Referenzvergleich).
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;          // Gleiches Objekt
        if (!(obj instanceof Person)) return false; // Anderer Typ
        Person andere = (Person) obj;
        return this.alter == andere.alter
            && Objects.equals(this.name, andere.name)
            && Objects.equals(this.email, andere.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, alter, email);
    }
}

