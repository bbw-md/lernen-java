package ch.diethelm.lektion19_unittesting;

import java.util.*;
import java.util.stream.*;

/**
 * ============================================================
 *  LEKTION 19 – Unit Testing mit JUnit 5
 * ============================================================
 *
 *  In dieser Lektion lernst du:
 *  - Was ist Unit Testing und warum ist es wichtig?
 *  - Aufbau eines Tests: Arrange – Act – Assert (AAA)
 *  - JUnit 5 Annotations: @Test, @DisplayName, @BeforeEach, @AfterEach
 *  - Assertions: assertEquals, assertTrue, assertFalse, assertNull,
 *                assertThrows, assertAll
 *  - @ParameterizedTest mit @ValueSource und @CsvSource
 *  - @Nested für strukturierte Testklassen
 *  - TDD – Test-Driven Development (Red → Green → Refactor)
 *  - Was macht einen guten Test aus?
 *
 *  HINWEIS: Diese Datei enthält die KLASSE die getestet wird.
 *           Die zugehörige Testdatei ist Lektion19_BeispielTest.java
 *           und zeigt wie JUnit 5 korrekt angewendet wird.
 */
public class Lektion19_UnitTesting {

    public static void main(String[] args) {
        starten();
    }

    public static void starten() {
        System.out.println("========================================");
        System.out.println("  LEKTION 19 – Unit Testing mit JUnit 5");
        System.out.println("========================================\n");

        System.out.println("Diese Lektion ist anders aufgebaut:");
        System.out.println("Anstatt Code hier auszuführen, schreiben und");
        System.out.println("lesen wir Test-Code in den *Test.java Dateien.\n");

        System.out.println("Wichtige Konzepte:\n");

        System.out.println("1. WARUM UNIT TESTS?");
        System.out.println("   - Fehler früh entdecken (vor dem Deployment)");
        System.out.println("   - Sicheres Refactoring: Tests schlagen an wenn etwas bricht");
        System.out.println("   - Dokumentation: Tests zeigen wie Code verwendet wird");
        System.out.println("   - Vertrauen: Grüne Tests = Code funktioniert korrekt\n");

        System.out.println("2. AAA-MUSTER (Arrange – Act – Assert):");
        System.out.println("   Arrange: Testdaten und Objekte vorbereiten");
        System.out.println("   Act:     Die zu testende Methode aufrufen");
        System.out.println("   Assert:  Ergebnis mit dem erwarteten Wert vergleichen\n");

        System.out.println("3. GUTE TESTS sind:");
        System.out.println("   F – Fast (schnell, Millisekunden)");
        System.out.println("   I – Independent (unabhängig voneinander)");
        System.out.println("   R – Repeatable (immer gleiches Ergebnis)");
        System.out.println("   S – Self-validating (klar Grün oder Rot)");
        System.out.println("   T – Timely (zeitnah zur Implementierung)\n");

        System.out.println("4. TDD – TEST DRIVEN DEVELOPMENT:");
        System.out.println("   🔴 Red:     Zuerst Test schreiben (schlägt fehl)");
        System.out.println("   🟢 Green:   Minimale Implementierung (Test wird grün)");
        System.out.println("   🔵 Refactor: Code verbessern, Tests bleiben grün\n");

        System.out.println("→ Öffne Lektion19_BeispielTest.java um die Beispiele zu sehen.");
        System.out.println("→ Öffne Lektion19_Aufgaben.java für deine Übungen.");
        System.out.println("→ Schreibe deine Tests in Lektion19Test.java\n");

        System.out.println("✅ Lektion 19 – Theorie bereit!\n");
    }
}

