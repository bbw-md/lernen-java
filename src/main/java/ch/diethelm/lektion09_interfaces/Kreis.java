package ch.diethelm.lektion09_interfaces;

/** Kreis implementiert das Interface Geometrisch */
public class Kreis implements Geometrisch {

    private double radius;

    public Kreis(double radius) {
        this.radius = radius;
    }

    @Override
    public double flaeche() {
        return PI * radius * radius;
    }

    @Override
    public double umfang() {
        return 2 * PI * radius;
    }
}

