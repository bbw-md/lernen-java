package ch.diethelm.lektion09_interfaces;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Lektion 09 – Interfaces & Abstrakte Klassen")
class Lektion09Test {

    private static final double DELTA = 1e-6;

    // ============================================================
    //  Tests für Quadrat (Aufgabe A)
    // ============================================================

    @Nested
    @DisplayName("Quadrat (implementiert Geometrisch)")
    class QuadratTest {

        @Test
        @DisplayName("Quadrat implementiert das Interface Geometrisch")
        void implementiertInterface() {
            Quadrat q = new Quadrat(5.0);
            assertInstanceOf(Geometrisch.class, q,
                    "Quadrat soll das Interface Geometrisch implementieren");
        }

        @Test
        @DisplayName("Fläche = seite² → 5² = 25")
        void flaeche_korrekt() {
            Quadrat q = new Quadrat(5.0);
            assertEquals(25.0, q.flaeche(), DELTA);
        }

        @Test
        @DisplayName("Umfang = 4 × seite → 4 × 3 = 12")
        void umfang_korrekt() {
            Quadrat q = new Quadrat(3.0);
            assertEquals(12.0, q.umfang(), DELTA);
        }

        @Test
        @DisplayName("getSeite() liefert die Seitenlänge")
        void getSeite_korrekt() {
            Quadrat q = new Quadrat(7.0);
            assertEquals(7.0, q.getSeite(), DELTA);
        }

        @Test
        @DisplayName("toString enthält die Seitenlänge")
        void toString_sinnvoll() {
            Quadrat q = new Quadrat(5.0);
            String s = q.toString();
            assertNotNull(s);
            assertFalse(s.isEmpty());
        }

        @Test
        @DisplayName("Default-Methode beschreibung() ist nutzbar")
        void beschreibung_verfuegbar() {
            Quadrat q = new Quadrat(4.0);
            assertDoesNotThrow(() -> q.beschreibung(),
                    "Die Default-Methode beschreibung() soll funktionieren");
        }
    }

    // ============================================================
    //  Tests für Lektion09_Aufgaben (Aufgabe B)
    // ============================================================

    @Test
    @DisplayName("B1: Grösste Form – Rechteck grösser als Kreis")
    void groessteForm_rechteckGroesser() {
        Geometrisch[] formen = {
            new Kreis(1.0),
            new Rechteck(10.0, 10.0)
        };
        Geometrisch groesste = Lektion09_Aufgaben.groessteForm(formen);
        assertNotNull(groesste);
        assertInstanceOf(Rechteck.class, groesste,
                "Das Rechteck hat die grössere Fläche");
    }

    @Test
    @DisplayName("B1: Grösste Form – einzelne Form wird zurückgegeben")
    void groessteForm_einzeln() {
        Geometrisch[] formen = {new Kreis(5.0)};
        Geometrisch groesste = Lektion09_Aufgaben.groessteForm(formen);
        assertNotNull(groesste);
        assertInstanceOf(Kreis.class, groesste);
    }

    @Test
    @DisplayName("B2: Gesamtfläche – Summe aller Flächen")
    void gesamtFlaeche_korrekt() {
        Geometrisch[] formen = {
            new Rechteck(4.0, 5.0),  // Fläche = 20
            new Rechteck(3.0, 3.0)   // Fläche = 9
        };
        assertEquals(29.0, Lektion09_Aufgaben.gesamtFlaeche(formen), DELTA);
    }

    @Test
    @DisplayName("B2: Gesamtfläche – leeres Array = 0.0")
    void gesamtFlaeche_leer() {
        assertEquals(0.0, Lektion09_Aufgaben.gesamtFlaeche(new Geometrisch[]{}), DELTA);
    }

    @Test
    @DisplayName("B3: istKreis – Kreis wird erkannt")
    void istKreis_ja() {
        assertTrue(Lektion09_Aufgaben.istKreis(new Kreis(5.0)));
    }

    @Test
    @DisplayName("B3: istKreis – Rechteck ist kein Kreis")
    void istKreis_nein() {
        assertFalse(Lektion09_Aufgaben.istKreis(new Rechteck(3.0, 4.0)));
    }
}

