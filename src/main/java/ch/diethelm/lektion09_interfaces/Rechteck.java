package ch.diethelm.lektion09_interfaces;

/** Rechteck implementiert das Interface Geometrisch */
public class Rechteck implements Geometrisch {

    private double breite;
    private double hoehe;

    public Rechteck(double breite, double hoehe) {
        this.breite = breite;
        this.hoehe  = hoehe;
    }

    @Override
    public double flaeche() {
        return breite * hoehe;
    }

    @Override
    public double umfang() {
        return 2 * (breite + hoehe);
    }
}

