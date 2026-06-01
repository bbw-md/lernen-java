package ch.diethelm.lektion08_vererbung;

/**
 * ============================================================
 *  AUFGABE A – Lektion 08: Wellensittich
 * ============================================================
 *
 *  Implementiere diese Klasse vollständig.
 *  Wellensittich erbt von Vogel, welcher von Tier erbt.
 *
 *  Vererbungshierarchie:
 *    Tier  ←  Vogel  ←  Wellensittich
 *
 *  Ein Wellensittich hat zusätzlich zum Vogel:
 *    - kannSprechen (boolean): Kann dieser Wellensittich menschliche Worte imitieren?
 *
 *  Überschreibe lautGeben():
 *    - Wenn kannSprechen = false: gibt "Zwitschert!" aus
 *    - Wenn kannSprechen = true:  gibt "Hallo Mensch!" aus
 */
public class Wellensittich extends Vogel {

    // TODO: Deklariere das Attribut:
    //   - kannSprechen (boolean) – private

    // ============================================================
    //  KONSTRUKTOR
    // ============================================================

    /**
     * Erstellt einen neuen Wellensittich.
     *
     * @param name        Der Name des Wellensittichs
     * @param alter       Das Alter in Jahren
     * @param kannSprechen true wenn der Wellensittich sprechen kann
     */
    public Wellensittich(String name, int alter, boolean kannSprechen) {
        super(name, alter); // Pflichtaufruf des Vogel-Konstruktors (nicht verändern!)
        // TODO: Setze das Attribut kannSprechen
    }

    // ============================================================
    //  METHODEN
    // ============================================================

    /**
     * Gibt einen Laut aus, der davon abhängt, ob der Wellensittich sprechen kann.
     * Überschreibt die Methode von Tier.
     *
     * - kannSprechen = false → gibt "Zwitschert!" aus (via System.out.println)
     * - kannSprechen = true  → gibt "Hallo Mensch!" aus
     */
    @Override
    public void lautGeben() {
        // TODO: Gib je nach kannSprechen den passenden Laut aus
    }

    /**
     * @return true wenn dieser Wellensittich sprechen kann
     */
    public boolean kannSprechen() {
        // TODO: Gib den Wert von kannSprechen zurück
        return false;
    }

    @Override
    public String toString() {
        // TODO: Format: "Wellensittich{name='Hansi', alter=3, spricht=true}"
        return "";
    }
}


