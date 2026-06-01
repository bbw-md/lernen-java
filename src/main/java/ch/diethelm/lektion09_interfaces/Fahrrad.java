package ch.diethelm.lektion09_interfaces;

/** Fahrrad erbt von der abstrakten Klasse Fahrzeug */
public class Fahrrad extends Fahrzeug {

    private int ganganzahl;

    public Fahrrad(String marke, int ganganzahl) {
        super(marke, 30);
        this.ganganzahl = ganganzahl;
    }

    @Override
    public void fahren() {
        System.out.println("🚲 " + marke + " fährt mit " + geschwindigkeit + " km/h (mit " + ganganzahl + " Gängen).");
    }

    @Override
    public int reichweiteBerechnen() {
        // Fahrrad: Reichweite hängt von der Ausdauer ab – angenommen 80 km
        return 80;
    }
}

