package ch.diethelm.lektion08_vererbung;

/** Unterklasse Katze */
public class Katze extends Tier {

    private boolean istHauskatze;

    public Katze(String name, int alter) {
        super(name, alter);
        this.istHauskatze = true;
    }

    @Override
    public void lautGeben() {
        System.out.println("Miau~ 🐱");
    }

    public void schnurren() {
        System.out.println(name + " schnurrt zufrieden... 😸");
    }

    @Override
    public String toString() {
        return "Katze{name='" + name + "', alter=" + alter + ", istHauskatze=" + istHauskatze + "}";
    }
}

