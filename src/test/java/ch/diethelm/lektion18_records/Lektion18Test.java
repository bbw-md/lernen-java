package ch.diethelm.lektion18_records;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Lektion 18 – Records & Pattern Matching")
class Lektion18Test {

    // ============================================================
    //  Tests für Aufgabe 1: Punkt.distanzZu()
    // ============================================================

    @Test
    @DisplayName("A1: Punkt – Record hat korrekte Komponenten x und y")
    void punkt_komponenten() {
        Lektion18_Aufgaben.Punkt p = new Lektion18_Aufgaben.Punkt(3.0, 4.0);
        assertEquals(3.0, p.x(), 1e-9);
        assertEquals(4.0, p.y(), 1e-9);
    }

    @Test
    @DisplayName("A1: Punkt – toString wird automatisch generiert")
    void punkt_toString() {
        Lektion18_Aufgaben.Punkt p = new Lektion18_Aufgaben.Punkt(1.0, 2.0);
        String str = p.toString();
        assertTrue(str.contains("1.0") && str.contains("2.0"),
                "toString soll x und y enthalten: " + str);
    }

    @Test
    @DisplayName("A1: Punkt – equals vergleicht Inhalt")
    void punkt_equals() {
        Lektion18_Aufgaben.Punkt p1 = new Lektion18_Aufgaben.Punkt(3.0, 4.0);
        Lektion18_Aufgaben.Punkt p2 = new Lektion18_Aufgaben.Punkt(3.0, 4.0);
        assertEquals(p1, p2, "Gleiche Koordinaten → equals muss true liefern");
    }

    @Test
    @DisplayName("A1: Punkt.distanzZu – 3-4-5-Dreieck = 5.0")
    void punkt_distanz_345() {
        Lektion18_Aufgaben.Punkt ursprung = new Lektion18_Aufgaben.Punkt(0, 0);
        Lektion18_Aufgaben.Punkt ziel     = new Lektion18_Aufgaben.Punkt(3, 4);
        assertEquals(5.0, ursprung.distanzZu(ziel), 1e-9);
    }

    @Test
    @DisplayName("A1: Punkt.distanzZu – gleicher Punkt = 0.0")
    void punkt_distanz_gleich() {
        Lektion18_Aufgaben.Punkt p = new Lektion18_Aufgaben.Punkt(5, 5);
        assertEquals(0.0, p.distanzZu(p), 1e-9);
    }

    @Test
    @DisplayName("A1: Punkt.distanzZu – ist symmetrisch")
    void punkt_distanz_symmetrisch() {
        Lektion18_Aufgaben.Punkt a = new Lektion18_Aufgaben.Punkt(1, 2);
        Lektion18_Aufgaben.Punkt b = new Lektion18_Aufgaben.Punkt(4, 6);
        assertEquals(a.distanzZu(b), b.distanzZu(a), 1e-9,
                "Distanz muss symmetrisch sein");
    }

    // ============================================================
    //  Tests für Aufgabe 2: Produkt – Gesamtpreis + Validierung
    // ============================================================

    @Test
    @DisplayName("A2: Produkt.gesamtpreis – Apfel 0.90 × 5 = 4.5")
    void produkt_gesamtpreis_normal() {
        Lektion18_Aufgaben.Produkt p = new Lektion18_Aufgaben.Produkt("Apfel", 0.90, 5);
        assertEquals(4.5, p.gesamtpreis(), 1e-9);
    }

    @Test
    @DisplayName("A2: Produkt.gesamtpreis – Brot 3.50 × 2 = 7.0")
    void produkt_gesamtpreis_brot() {
        Lektion18_Aufgaben.Produkt p = new Lektion18_Aufgaben.Produkt("Brot", 3.50, 2);
        assertEquals(7.0, p.gesamtpreis(), 1e-9);
    }

    @Test
    @DisplayName("A2: Produkt – negativer Preis → IllegalArgumentException")
    void produkt_negativerPreis() {
        assertThrows(IllegalArgumentException.class,
                () -> new Lektion18_Aufgaben.Produkt("X", -1.0, 1),
                "Negativer Preis soll IllegalArgumentException werfen");
    }

    @Test
    @DisplayName("A2: Produkt – negative Anzahl → IllegalArgumentException")
    void produkt_negativAnzahl() {
        assertThrows(IllegalArgumentException.class,
                () -> new Lektion18_Aufgaben.Produkt("X", 1.0, -1),
                "Negative Anzahl soll IllegalArgumentException werfen");
    }

    @Test
    @DisplayName("A2: Produkt – Anzahl 0 ist gültig (Gesamtpreis = 0)")
    void produkt_anzahlNull() {
        Lektion18_Aufgaben.Produkt p = new Lektion18_Aufgaben.Produkt("Nichts", 5.0, 0);
        assertEquals(0.0, p.gesamtpreis(), 1e-9);
    }

    // ============================================================
    //  Tests für Aufgabe 3: typenBeschreibung
    // ============================================================

    @Test
    @DisplayName("A3: typenBeschreibung – null → 'Null'")
    void typen_null() {
        assertEquals("Null", Lektion18_Aufgaben.typenBeschreibung(null));
    }

    @Test
    @DisplayName("A3: typenBeschreibung – String mit Länge")
    void typen_string() {
        assertEquals("Text: Hallo (Länge: 5)",
                Lektion18_Aufgaben.typenBeschreibung("Hallo"));
    }

    @Test
    @DisplayName("A3: typenBeschreibung – Integer")
    void typen_integer() {
        assertEquals("Ganzzahl: 42",
                Lektion18_Aufgaben.typenBeschreibung(42));
    }

    @Test
    @DisplayName("A3: typenBeschreibung – Double")
    void typen_double() {
        assertEquals("Kommazahl: 3.14",
                Lektion18_Aufgaben.typenBeschreibung(3.14));
    }

    @Test
    @DisplayName("A3: typenBeschreibung – Boolean")
    void typen_boolean() {
        assertEquals("Wahrheitswert: true",
                Lektion18_Aufgaben.typenBeschreibung(true));
    }

    // ============================================================
    //  Tests für Aufgabe 4: flaecheBerechnen
    // ============================================================

    @Test
    @DisplayName("A4: flaecheBerechnen – Kreis r=1 ≈ 3.14159")
    void flaeche_kreis() {
        double ergebnis = Lektion18_Aufgaben.flaecheBerechnen(
                new Lektion18_Aufgaben.Aufgaben_Kreis(1.0));
        assertEquals(Math.PI, ergebnis, 1e-9);
    }

    @Test
    @DisplayName("A4: flaecheBerechnen – Rechteck 4×5 = 20.0")
    void flaeche_rechteck() {
        double ergebnis = Lektion18_Aufgaben.flaecheBerechnen(
                new Lektion18_Aufgaben.Aufgaben_Rechteck(4.0, 5.0));
        assertEquals(20.0, ergebnis, 1e-9);
    }

    @Test
    @DisplayName("A4: flaecheBerechnen – Quadrat 3×3 = 9.0")
    void flaeche_quadrat() {
        double ergebnis = Lektion18_Aufgaben.flaecheBerechnen(
                new Lektion18_Aufgaben.Aufgaben_Quadrat(3.0));
        assertEquals(9.0, ergebnis, 1e-9);
    }

    // ============================================================
    //  Tests für Aufgabe 5: Adresse.formatiert()
    // ============================================================

    @Test
    @DisplayName("A5: Adresse.formatiert – korrektes Format")
    void adresse_formatiert() {
        Lektion18_Aufgaben.Adresse a = new Lektion18_Aufgaben.Adresse(
                "Bahnhofstrasse", "1", "8001", "Zürich");
        assertEquals("Bahnhofstrasse 1\n8001 Zürich", a.formatiert());
    }

    @Test
    @DisplayName("A5: Adresse.formatiert – anderes Beispiel")
    void adresse_formatiert2() {
        Lektion18_Aufgaben.Adresse a = new Lektion18_Aufgaben.Adresse(
                "Musterstrasse", "42", "3000", "Bern");
        assertEquals("Musterstrasse 42\n3000 Bern", a.formatiert());
    }

    @Test
    @DisplayName("A5: Adresse – equals und toString automatisch")
    void adresse_equalsToString() {
        Lektion18_Aufgaben.Adresse a1 = new Lektion18_Aufgaben.Adresse("A", "1", "1234", "Ort");
        Lektion18_Aufgaben.Adresse a2 = new Lektion18_Aufgaben.Adresse("A", "1", "1234", "Ort");
        assertEquals(a1, a2);
        assertNotNull(a1.toString());
    }

    // ============================================================
    //  Tests für Aufgabe 6: klassifizieren
    // ============================================================

    @Test
    @DisplayName("A6: klassifizieren – null → 'kein Wert'")
    void klassif_null() {
        assertEquals("kein Wert", Lektion18_Aufgaben.klassifizieren(null));
    }

    @Test
    @DisplayName("A6: klassifizieren – negative Ganzzahl")
    void klassif_negInt() {
        assertEquals("negative Ganzzahl", Lektion18_Aufgaben.klassifizieren(-3));
    }

    @Test
    @DisplayName("A6: klassifizieren – Null (Integer 0)")
    void klassif_zero() {
        assertEquals("null", Lektion18_Aufgaben.klassifizieren(0));
    }

    @Test
    @DisplayName("A6: klassifizieren – positive Ganzzahl")
    void klassif_posInt() {
        assertEquals("positive Ganzzahl", Lektion18_Aufgaben.klassifizieren(7));
    }

    @Test
    @DisplayName("A6: klassifizieren – negative Kommazahl")
    void klassif_negDouble() {
        assertEquals("negative Kommazahl", Lektion18_Aufgaben.klassifizieren(-1.5));
    }

    @Test
    @DisplayName("A6: klassifizieren – positive Kommazahl")
    void klassif_posDouble() {
        assertEquals("positive Kommazahl", Lektion18_Aufgaben.klassifizieren(2.5));
    }

    @Test
    @DisplayName("A6: klassifizieren – String → 'keine Zahl'")
    void klassif_string() {
        assertEquals("keine Zahl", Lektion18_Aufgaben.klassifizieren("x"));
    }
}

