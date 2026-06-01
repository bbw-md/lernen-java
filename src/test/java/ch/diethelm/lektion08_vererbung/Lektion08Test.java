package ch.diethelm.lektion08_vererbung;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Lektion 08 – Vererbung")
class Lektion08Test {

    // ============================================================
    //  Tests für Wellensittich (Aufgabe A)
    // ============================================================

    @Test
    @DisplayName("Wellensittich erbt von Vogel und Tier")
    void wellensittich_vererbung() {
        Wellensittich ws = new Wellensittich("Hansi", 3, true);
        assertInstanceOf(Vogel.class, ws,
                "Wellensittich soll von Vogel erben");
        assertInstanceOf(Tier.class, ws,
                "Wellensittich soll von Tier erben");
    }

    @Test
    @DisplayName("Wellensittich – Getter liefern richtige Werte")
    void wellensittich_getter() {
        Wellensittich ws = new Wellensittich("Hansi", 3, true);
        assertEquals("Hansi", ws.getName());
        assertEquals(3, ws.getAlter());
        assertTrue(ws.kannSprechen());
    }

    @Test
    @DisplayName("Wellensittich – nicht sprechend")
    void wellensittich_sprichtNicht() {
        Wellensittich ws = new Wellensittich("Piepi", 1, false);
        assertFalse(ws.kannSprechen());
    }

    @Test
    @DisplayName("Wellensittich – toString enthält Namen und Alter")
    void wellensittich_toString() {
        Wellensittich ws = new Wellensittich("Hansi", 3, true);
        String s = ws.toString();
        assertNotNull(s);
        assertTrue(s.contains("Hansi"), "toString() soll den Namen enthalten");
        assertTrue(s.contains("3") || s.contains("alter"),
                "toString() soll das Alter enthalten");
    }

    // ============================================================
    //  Tests für Lektion08_Aufgaben (Aufgabe B)
    // ============================================================

    @Test
    @DisplayName("B1: Ältestes Tier – findet Tier mit höchstem Alter")
    void aeltestesTier_korrekt() {
        Tier[] tiere = {
            new Hund("Rex", 5),
            new Katze("Mimi", 8),
            new Vogel("Tweety", 2)
        };
        Tier aeltestes = Lektion08_Aufgaben.aeltestesTier(tiere);
        assertNotNull(aeltestes);
        assertEquals(8, aeltestes.getAlter(),
                "Das älteste Tier soll Alter 8 haben");
        assertEquals("Mimi", aeltestes.getName());
    }

    @Test
    @DisplayName("B1: Ältestes Tier – einzelnes Tier im Array")
    void aeltestesTier_einzeln() {
        Tier[] tiere = {new Hund("Bello", 3)};
        Tier aeltestes = Lektion08_Aufgaben.aeltestesTier(tiere);
        assertNotNull(aeltestes);
        assertEquals("Bello", aeltestes.getName());
    }

    @Test
    @DisplayName("B2: Anzahl Hunde – zählt nur Hunde")
    void anzahlHunde_gemischt() {
        Tier[] tiere = {
            new Hund("Rex", 5),
            new Katze("Mimi", 3),
            new Hund("Bello", 2),
            new Vogel("Tweety", 1)
        };
        assertEquals(2, Lektion08_Aufgaben.anzahlHunde(tiere),
                "Es sollen genau 2 Hunde gezählt werden");
    }

    @Test
    @DisplayName("B2: Anzahl Hunde – keine Hunde")
    void anzahlHunde_keiner() {
        Tier[] tiere = {new Katze("Mimi", 3), new Vogel("Tweety", 1)};
        assertEquals(0, Lektion08_Aufgaben.anzahlHunde(tiere));
    }

    @Test
    @DisplayName("B3: AlleGebeLaut – Methode existiert und wirft keine Exception")
    void alleGebeLaut_keineFehler() {
        Tier[] tiere = {
            new Hund("Rex", 5),
            new Katze("Mimi", 3)
        };
        assertDoesNotThrow(() -> Lektion08_Aufgaben.alleGebeLaut(tiere),
                "alleGebeLaut() soll keine Exception werfen");
    }
}

