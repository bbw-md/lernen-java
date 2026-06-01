package ch.diethelm.lektion07_oop;

import java.util.ArrayList;
import java.util.List;

/**
 * ============================================================
 *  AUFGABE – Lektion 07: Student (OOP-Grundlagen)
 * ============================================================
 *
 *  Implementiere die Klasse Student.
 *  Ein Student hat einen Namen, eine Matrikelnummer und eine Liste
 *  von Prüfungsnoten (Skala 1–6).
 */
public class Student {

    // TODO: Deklariere folgende private Attribute:
    //   - name            (String)
    //   - matrikelnummer  (String)  – unveränderlich (final)
    //   - noten           (List<Double>) – Liste der Prüfungsnoten, anfangs leer

    // ============================================================
    //  KONSTRUKTOR
    // ============================================================

    /**
     * Erstellt einen neuen Studenten.
     *
     * @param name           Der vollständige Name
     * @param matrikelnummer Die eindeutige Matrikelnummer (z.B. "S-2024-001")
     */
    public Student(String name, String matrikelnummer) {
        // TODO: Initialisiere alle Attribute.
        //       Die Notenliste soll eine leere ArrayList sein.
    }

    // ============================================================
    //  METHODEN
    // ============================================================

    /**
     * Fügt eine Note zur Notenliste hinzu.
     *
     * Validierung: Noten müssen im Bereich 1.0 bis 6.0 liegen.
     * Ungültige Noten werden ignoriert.
     *
     * Beispiele:
     *   noteHinzufuegen(5.5) → Note wird hinzugefügt
     *   noteHinzufuegen(7.0) → wird ignoriert (> 6.0)
     *   noteHinzufuegen(0.5) → wird ignoriert (< 1.0)
     *
     * @param note Die hinzuzufügende Note (1.0–6.0)
     */
    public void noteHinzufuegen(double note) {
        // TODO: Füge die Note hinzu, wenn sie im gültigen Bereich liegt
    }

    /**
     * Berechnet den Notendurchschnitt aller eingetragenen Noten.
     *
     * Sonderfall: Falls noch keine Noten vorhanden sind, gib 0.0 zurück.
     *
     * Beispiele:
     *   Bei Noten [4.0, 5.0, 6.0] → 5.0
     *   Bei Noten []               → 0.0
     *
     * @return Der Durchschnitt aller Noten, oder 0.0 wenn keine vorhanden
     */
    public double notendurchschnitt() {
        // TODO: Berechne den Durchschnitt der Noten
        return 0.0;
    }

    /**
     * Prüft, ob der Student alle Prüfungen bestanden hat.
     *
     * Eine Prüfung gilt als bestanden, wenn die Note >= 4.0 ist.
     * Der Student hat bestanden, wenn ALLE Noten >= 4.0 sind UND
     * mindestens eine Note vorhanden ist.
     *
     * Beispiele:
     *   Bei Noten [4.0, 5.0, 6.0] → true
     *   Bei Noten [4.0, 3.5, 5.0] → false  (3.5 ist zu tief)
     *   Bei Noten []               → false  (keine Noten)
     *
     * @return true wenn alle Prüfungen bestanden
     */
    public boolean hatBestanden() {
        // TODO: Prüfe ob alle Noten >= 4.0 sind
        return false;
    }

    /**
     * Gibt die Anzahl der eingetragenen Noten zurück.
     *
     * @return Anzahl der Noten
     */
    public int anzahlNoten() {
        // TODO: Gib die Anzahl der Noten zurück
        return 0;
    }

    // ============================================================
    //  GETTER & SETTER
    // ============================================================

    public String getName() {
        // TODO
        return null;
    }

    public String getMatrikelnummer() {
        // TODO
        return null;
    }

    /** @return Eine Kopie der Notenliste (Original nicht veränderbar von aussen) */
    public List<Double> getNoten() {
        // TODO: Gib eine neue ArrayList mit allen Noten zurück (Kopie!)
        return new ArrayList<>();
    }

    public void setName(String name) {
        // TODO: Setze den Namen nur wenn er nicht leer ist
    }

    @Override
    public String toString() {
        // TODO: Format: "Student{name='Max Muster', matrikel='S-2024-001', noten=3, schnitt=5.00}"
        return "";
    }
}

