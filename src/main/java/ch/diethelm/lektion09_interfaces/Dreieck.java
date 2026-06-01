package ch.diethelm.lektion09_interfaces;

/** Dreieck implementiert das Interface Geometrisch */
public class Dreieck implements Geometrisch {

    private double seiteA, seiteB, seiteC;
    private double grundlinie, hoehe;

    public Dreieck(double seiteA, double seiteB, double seiteC, double hoehe) {
        this.seiteA    = seiteA;
        this.seiteB    = seiteB;
        this.seiteC    = seiteC;
        this.grundlinie = seiteA;
        this.hoehe      = hoehe;
    }

    @Override
    public double flaeche() {
        return (grundlinie * hoehe) / 2.0;
    }

    @Override
    public double umfang() {
        return seiteA + seiteB + seiteC;
    }
}

