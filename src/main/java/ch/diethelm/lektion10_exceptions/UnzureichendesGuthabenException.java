package ch.diethelm.lektion10_exceptions;

/**
 * EIGENE EXCEPTION-KLASSE
 *
 * Durch Erben von Exception (Checked) oder RuntimeException (Unchecked)
 * kann man eigene, aussagekräftige Exception-Klassen erstellen.
 *
 * Hier: Checked Exception (erbt von Exception)
 * → Aufrufer MUSS die Exception abfangen oder weiterwerfen.
 */
public class UnzureichendesGuthabenException extends Exception {

    // Zusätzliche Information: wie viel Geld fehlt
    private double fehlenderBetrag;

    public UnzureichendesGuthabenException(String nachricht, double fehlenderBetrag) {
        super(nachricht);  // Nachricht an die Elternklasse weitergeben
        this.fehlenderBetrag = fehlenderBetrag;
    }

    public double getFehlenderBetrag() {
        return fehlenderBetrag;
    }
}

