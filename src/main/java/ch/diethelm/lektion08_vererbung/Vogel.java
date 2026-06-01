package ch.diethelm.lektion08_vererbung;

/** Unterklasse Vogel */
public class Vogel extends Tier {

    private boolean kannFliegen;

    public Vogel(String name, int alter) {
        super(name, alter);
        this.kannFliegen = true;
    }

    @Override
    public void lautGeben() {
        System.out.println("Zwitscheeeer! 🐦");
    }

    public void fliegen() {
        if (kannFliegen) {
            System.out.println(name + " fliegt davon! ✈️");
        } else {
            System.out.println(name + " kann leider nicht fliegen.");
        }
    }

    @Override
    public String toString() {
        return "Vogel{name='" + name + "', alter=" + alter + ", kannFliegen=" + kannFliegen + "}";
    }
}

