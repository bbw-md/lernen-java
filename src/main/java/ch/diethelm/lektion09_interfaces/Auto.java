package ch.diethelm.lektion09_interfaces;

/** Auto erbt von der abstrakten Klasse Fahrzeug */
public class Auto extends Fahrzeug {

    private int tankgroesse; // Liter

    public Auto(String marke, int geschwindigkeit) {
        super(marke, geschwindigkeit);
        this.tankgroesse = 50;
    }

    @Override
    public void fahren() {
        System.out.println("🚗 " + marke + " fährt mit " + geschwindigkeit + " km/h auf der Strasse.");
    }

    @Override
    public int reichweiteBerechnen() {
        // Annahme: 8 Liter/100 km Verbrauch
        return (tankgroesse * 100) / 8;
    }
}

