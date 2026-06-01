package ch.diethelm.lektion08_vererbung;

/**
 * ELTERNKLASSE (Basisklasse / Superklasse)
 *
 * Tier ist der gemeinsame Bauplan für alle Tiere.
 * Gemeinsame Eigenschaften und Methoden werden hier definiert,
 * damit die Unterklassen sie ERBEN und nicht doppelt schreiben müssen.
 *
 * Schlüsselwörter:
 * - protected: Zugreifbar aus dieser Klasse UND allen Unterklassen
 * - abstract (später in Lektion 09): Methode MUSS in Unterklasse implementiert werden
 */
public class Tier {

    // protected: Unterklassen können direkt darauf zugreifen
    protected String name;
    protected int alter;

    /**
     * Konstruktor der Elternklasse
     */
    public Tier(String name, int alter) {
        this.name  = name;
        this.alter = alter;
    }

    /**
     * Gemeinsame Methode – alle Tiere können essen
     */
    public void essen() {
        System.out.println(name + " frisst gerade.");
    }

    /**
     * Diese Methode wird in den Unterklassen ÜBERSCHRIEBEN (@Override).
     * Sie hat hier eine Standard-Implementierung.
     */
    public void lautGeben() {
        System.out.println("...(kein Laut)...");
    }

    public String getName() { return name; }
    public int getAlter()   { return alter; }

    @Override
    public String toString() {
        return "Tier{name='" + name + "', alter=" + alter + "}";
    }
}

