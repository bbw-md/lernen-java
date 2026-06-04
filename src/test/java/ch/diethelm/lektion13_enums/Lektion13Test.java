package ch.diethelm.lektion13_enums;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static ch.diethelm.lektion13_enums.Lektion13_Aufgaben.*;

@DisplayName("Lektion 13 – Enums")
class Lektion13Test {

    // ============================================================
    //  Tests für Aufgabe 1: istArbeitstag
    // ============================================================

    @Test
    @DisplayName("A1: Arbeitstag – Montag bis Freitag = true")
    void istArbeitstag_wochentage() {
        assertTrue(istArbeitstag(Wochentag.MONTAG));
        assertTrue(istArbeitstag(Wochentag.DIENSTAG));
        assertTrue(istArbeitstag(Wochentag.MITTWOCH));
        assertTrue(istArbeitstag(Wochentag.DONNERSTAG));
        assertTrue(istArbeitstag(Wochentag.FREITAG));
    }

    @Test
    @DisplayName("A1: Arbeitstag – Samstag und Sonntag = false")
    void istArbeitstag_wochenende() {
        assertFalse(istArbeitstag(Wochentag.SAMSTAG));
        assertFalse(istArbeitstag(Wochentag.SONNTAG));
    }

    // ============================================================
    //  Tests für Aufgabe 2: naechsterTag
    // ============================================================

    @Test
    @DisplayName("A2: Nächster Tag – Montag → Dienstag")
    void naechsterTag_montag() {
        assertEquals(Wochentag.DIENSTAG, naechsterTag(Wochentag.MONTAG));
    }

    @Test
    @DisplayName("A2: Nächster Tag – Freitag → Samstag")
    void naechsterTag_freitag() {
        assertEquals(Wochentag.SAMSTAG, naechsterTag(Wochentag.FREITAG));
    }

    @Test
    @DisplayName("A2: Nächster Tag – Sonntag → Montag (zyklisch)")
    void naechsterTag_sonntag() {
        assertEquals(Wochentag.MONTAG, naechsterTag(Wochentag.SONNTAG),
                "Nach Sonntag kommt wieder Montag");
    }

    @Test
    @DisplayName("A2: Nächster Tag – Samstag → Sonntag")
    void naechsterTag_samstag() {
        assertEquals(Wochentag.SONNTAG, naechsterTag(Wochentag.SAMSTAG));
    }

    // ============================================================
    //  Tests für Aufgabe 3: ampelAnweisung
    // ============================================================

    @Test
    @DisplayName("A3: Ampel ROT → 'Stopp'")
    void ampel_rot() {
        assertEquals("Stopp", ampelAnweisung(Ampelfarbe.ROT));
    }

    @Test
    @DisplayName("A3: Ampel GELB → 'Achtung'")
    void ampel_gelb() {
        assertEquals("Achtung", ampelAnweisung(Ampelfarbe.GELB));
    }

    @Test
    @DisplayName("A3: Ampel GRUEN → 'Fahren'")
    void ampel_gruen() {
        assertEquals("Fahren", ampelAnweisung(Ampelfarbe.GRUEN));
    }

    // ============================================================
    //  Tests für Aufgabe 4: prioritaetWert
    // ============================================================

    @Test
    @DisplayName("A4: Priorität NIEDRIG → 1")
    void prioritaet_niedrig() {
        assertEquals(1, prioritaetWert(Prioritaet.NIEDRIG));
    }

    @Test
    @DisplayName("A4: Priorität MITTEL → 5")
    void prioritaet_mittel() {
        assertEquals(5, prioritaetWert(Prioritaet.MITTEL));
    }

    @Test
    @DisplayName("A4: Priorität HOCH → 10")
    void prioritaet_hoch() {
        assertEquals(10, prioritaetWert(Prioritaet.HOCH));
    }

    @Test
    @DisplayName("A4: Priorität KRITISCH → 100")
    void prioritaet_kritisch() {
        assertEquals(100, prioritaetWert(Prioritaet.KRITISCH));
    }

    // ============================================================
    //  Tests für Aufgabe 5: himmelsrichtungGrad
    // ============================================================

    @Test
    @DisplayName("A5: Himmelsrichtung – NORD = 0°")
    void himmelsrichtung_nord() {
        assertEquals(0, himmelsrichtungGrad(Himmelsrichtung.NORD));
    }

    @Test
    @DisplayName("A5: Himmelsrichtung – OST = 90°")
    void himmelsrichtung_ost() {
        assertEquals(90, himmelsrichtungGrad(Himmelsrichtung.OST));
    }

    @Test
    @DisplayName("A5: Himmelsrichtung – SUED = 180°")
    void himmelsrichtung_sued() {
        assertEquals(180, himmelsrichtungGrad(Himmelsrichtung.SUED));
    }

    @Test
    @DisplayName("A5: Himmelsrichtung – WEST = 270°")
    void himmelsrichtung_west() {
        assertEquals(270, himmelsrichtungGrad(Himmelsrichtung.WEST));
    }

    // ============================================================
    //  Tests für Aufgabe 6: tagAusZahl
    // ============================================================

    @Test
    @DisplayName("A6: Tag aus Zahl – 1 → MONTAG")
    void tagAusZahl_montag() {
        assertEquals(Wochentag.MONTAG, tagAusZahl(1));
    }

    @Test
    @DisplayName("A6: Tag aus Zahl – 5 → FREITAG")
    void tagAusZahl_freitag() {
        assertEquals(Wochentag.FREITAG, tagAusZahl(5));
    }

    @Test
    @DisplayName("A6: Tag aus Zahl – 7 → SONNTAG")
    void tagAusZahl_sonntag() {
        assertEquals(Wochentag.SONNTAG, tagAusZahl(7));
    }

    @Test
    @DisplayName("A6: Tag aus Zahl – 0 → null (ungültig)")
    void tagAusZahl_null_null() {
        assertNull(tagAusZahl(0), "0 ist keine gültige Tagesnummer");
    }

    @Test
    @DisplayName("A6: Tag aus Zahl – 8 → null (ungültig)")
    void tagAusZahl_acht_null() {
        assertNull(tagAusZahl(8), "8 ist keine gültige Tagesnummer");
    }
}

