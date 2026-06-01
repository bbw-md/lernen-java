package ch.diethelm.lektion08_vererbung;

/**
 * UNTERKLASSE (Kindklasse / Subklasse)
 *
 * Hund ERBT von Tier (mit "extends Tier").
 * → Hund hat automatisch alle Felder und Methoden von Tier.
 * → Hund kann zusätzliche Felder und Methoden hinzufügen.
 * → Hund kann Methoden von Tier ÜBERSCHREIBEN (@Override).
 */
public class Hund extends Tier {

    // Eigene Felder der Unterklasse
    private String rasse;

    /**
     * Konstruktor des Hundes.
     * Mit "super(...)" wird der Konstruktor der Elternklasse aufgerufen.
     * Das MUSS als ERSTE Anweisung im Konstruktor stehen!
     */
    public Hund(String name, int alter) {
        super(name, alter);   // Ruft Tier(name, alter) auf
        this.rasse = "Unbekannt";
    }

    public Hund(String name, int alter, String rasse) {
        super(name, alter);
        this.rasse = rasse;
    }

    /**
     * Überschreibt lautGeben() aus der Elternklasse.
     * @Override ist eine Annotation – sie sagt dem Compiler,
     * dass wir bewusst eine Methode der Elternklasse überschreiben.
     */
    @Override
    public void lautGeben() {
        System.out.println("Wuff! Wuff! 🐕");
    }

    /**
     * Eigene Methode des Hundes (nur in Hund verfügbar)
     */
    public void apportieren() {
        System.out.println(name + " apportiert den Ball! 🎾");
    }

    public String getRasse() { return rasse; }

    @Override
    public String toString() {
        return "Hund{name='" + name + "', alter=" + alter + ", rasse='" + rasse + "'}";
    }
}

