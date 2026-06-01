package ch.diethelm.lektion09_interfaces;

/**
 * ABSTRAKTE KLASSE: Fahrzeug
 *
 * Eine abstrakte Klasse:
 * - Kann NICHT direkt instanziert werden (kein "new Fahrzeug()")
 * - Kann sowohl konkrete als auch abstrakte Methoden haben
 * - Abstrakte Methoden MÜSSEN in der Unterklasse implementiert werden
 * - Kann Felder und Konstruktoren haben
 */
public abstract class Fahrzeug {

    protected String marke;
    protected int    geschwindigkeit;  // km/h

    public Fahrzeug(String marke, int geschwindigkeit) {
        this.marke            = marke;
        this.geschwindigkeit  = geschwindigkeit;
    }

    // Abstrakte Methode – KEINE Implementierung hier, muss unten definiert werden
    public abstract void fahren();

    // Abstrakte Methode – Unterklassen berechnen die Reichweite selbst
    public abstract int reichweiteBerechnen();

    // Konkrete Methode – wird vererbt und nicht überschrieben
    public void hupen() {
        System.out.println(marke + ": Hup! Hup! 📯");
    }
}

