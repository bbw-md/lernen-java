package ch.diethelm.lektion11_collections;

import java.util.*;

/**
 * ============================================================
 *  LEKTION 11 – Collections (Sammlungen)
 * ============================================================
 *
 *  In dieser Lektion lernst du:
 *  - ArrayList  – dynamische Liste (geordnet, Duplikate erlaubt)
 *  - LinkedList – verkettete Liste (gut für Einfügen/Löschen)
 *  - HashSet    – Menge (keine Duplikate, ungeordnet)
 *  - TreeSet    – Menge (sortiert, keine Duplikate)
 *  - HashMap    – Schlüssel-Wert-Paare (ungeordnet)
 *  - TreeMap    – Schlüssel-Wert-Paare (sortiert nach Schlüssel)
 *  - Collections-Utility-Klasse
 *  - Iterieren über Collections
 */
public class Lektion11_Collections {

    public static void main(String[] args) {
        starten();
    }

    public static void starten() {
        System.out.println("========================================");
        System.out.println("  LEKTION 11 – Collections");
        System.out.println("========================================\n");

        arrayListDemo();
        hashSetDemo();
        hashMapDemo();
        collectionsUtilDemo();
    }

    // ============================================================
    //  ARRAYLIST
    // ============================================================
    static void arrayListDemo() {
        System.out.println("--- 1. ArrayList<E> – Dynamische Liste ---");
        System.out.println("  Vorteile: schneller Zugriff per Index, dynamische Grösse");
        System.out.println("  Nachteile: Einfügen/Löschen in der Mitte langsam\n");

        // Erstellen: ArrayList<Datentyp> name = new ArrayList<>();
        ArrayList<String> einkaufsliste = new ArrayList<>();

        // Hinzufügen
        einkaufsliste.add("Milch");
        einkaufsliste.add("Brot");
        einkaufsliste.add("Käse");
        einkaufsliste.add("Milch");  // Duplikate erlaubt!
        einkaufsliste.add(1, "Butter"); // An Index 1 einfügen

        System.out.println("Einkaufsliste: " + einkaufsliste);
        System.out.println("Grösse: " + einkaufsliste.size());
        System.out.println("Element an Index 0: " + einkaufsliste.get(0));
        System.out.println("Enthält 'Käse': " + einkaufsliste.contains("Käse"));

        // Ändern
        einkaufsliste.set(0, "Vollmilch");
        System.out.println("Nach set(0, 'Vollmilch'): " + einkaufsliste);

        // Entfernen
        einkaufsliste.remove("Butter");         // Nach Wert entfernen
        einkaufsliste.remove(einkaufsliste.size() - 1); // Letztes Element
        System.out.println("Nach remove: " + einkaufsliste);

        // Durchlaufen
        System.out.print("for-each: ");
        for (String artikel : einkaufsliste) {
            System.out.print(artikel + " | ");
        }
        System.out.println();

        // Sortieren
        Collections.sort(einkaufsliste);
        System.out.println("Sortiert: " + einkaufsliste);
        System.out.println();

        // ArrayList von Integers – praktisches Beispiel
        ArrayList<Integer> noten = new ArrayList<>(Arrays.asList(5, 6, 4, 3, 6, 5, 4));
        System.out.println("Noten: " + noten);
        System.out.println("Beste Note:    " + Collections.max(noten));
        System.out.println("Schlechteste:  " + Collections.min(noten));

        double schnitt = noten.stream().mapToInt(Integer::intValue).average().orElse(0);
        System.out.printf("Notenschnitt:  %.2f%n%n", schnitt);
    }

    // ============================================================
    //  HASHSET
    // ============================================================
    static void hashSetDemo() {
        System.out.println("--- 2. HashSet<E> – Menge (keine Duplikate) ---");
        System.out.println("  Vorteile: Sehr schnelle Suche, keine Duplikate automatisch");
        System.out.println("  Nachteile: Keine Reihenfolge garantiert, kein Indexzugriff\n");

        HashSet<String> staedte = new HashSet<>();
        staedte.add("Zürich");
        staedte.add("Bern");
        staedte.add("Basel");
        staedte.add("Zürich");  // Duplikat – wird IGNORIERT

        System.out.println("Städte: " + staedte);
        System.out.println("Enthält 'Bern': " + staedte.contains("Bern"));

        staedte.remove("Basel");
        System.out.println("Nach remove('Basel'): " + staedte);

        // Mengenlehre
        HashSet<Integer> mengeA = new HashSet<>(Arrays.asList(1, 2, 3, 4, 5));
        HashSet<Integer> mengeB = new HashSet<>(Arrays.asList(3, 4, 5, 6, 7));

        // Vereinigung (A ∪ B)
        HashSet<Integer> vereinigung = new HashSet<>(mengeA);
        vereinigung.addAll(mengeB);

        // Schnittmenge (A ∩ B)
        HashSet<Integer> schnitt = new HashSet<>(mengeA);
        schnitt.retainAll(mengeB);

        System.out.println("Menge A: " + new TreeSet<>(mengeA) + "  Menge B: " + new TreeSet<>(mengeB));
        System.out.println("Vereinigung A∪B: " + new TreeSet<>(vereinigung));
        System.out.println("Schnittmenge A∩B: " + new TreeSet<>(schnitt));
        System.out.println();
    }

    // ============================================================
    //  HASHMAP
    // ============================================================
    static void hashMapDemo() {
        System.out.println("--- 3. HashMap<K,V> – Schlüssel-Wert-Paare ---");
        System.out.println("  Vorteile: Sehr schneller Zugriff über Schlüssel");
        System.out.println("  Nachteile: Keine Reihenfolge der Einträge garantiert\n");

        HashMap<String, String> telefonbuch = new HashMap<>();

        // Einträge hinzufügen (Nummern als String, da führende 0)
        telefonbuch.put("Alice",   "079 123 45 67");
        telefonbuch.put("Bob",     "079 765 43 21");
        telefonbuch.put("Charlie", "079 876 54 32");

        System.out.println("Telefonbuch: " + telefonbuch);
        System.out.println("Bobs Nummer: " + telefonbuch.get("Bob"));
        System.out.println("Enthält 'Alice': " + telefonbuch.containsKey("Alice"));
        System.out.println("Grösse: " + telefonbuch.size());

        // Eintrag aktualisieren
        telefonbuch.put("Bob", "079 111 11 11");  // Überschreibt vorherigen Wert
        System.out.println("Nach Aktualisierung: Bob → " + telefonbuch.get("Bob"));

        // Eintrag löschen
        telefonbuch.remove("Charlie");

        // Alle Einträge durchlaufen
        System.out.println("\nAlle Einträge:");
        for (Map.Entry<String, String> eintrag : new TreeMap<>(telefonbuch).entrySet()) {
            System.out.println("  " + eintrag.getKey() + " → " + eintrag.getValue());
        }

        // Nur Schlüssel oder Werte
        System.out.println("Alle Namen: " + telefonbuch.keySet());
        System.out.println("Alle Nummern: " + telefonbuch.values());

        // getOrDefault: sicherer Zugriff wenn Schlüssel nicht vorhanden
        System.out.println("Dave's Nummer: " + telefonbuch.getOrDefault("Dave", "n/a") + " (nicht vorhanden)");
        System.out.println();
    }

    // ============================================================
    //  COLLECTIONS-UTILITY-KLASSE
    // ============================================================
    static void collectionsUtilDemo() {
        System.out.println("--- 4. Collections-Hilfsmethoden ---");

        List<Integer> zahlen = new ArrayList<>(Arrays.asList(5, 2, 8, 1, 9, 3, 7));
        System.out.println("Original:  " + zahlen);

        Collections.sort(zahlen);
        System.out.println("Sortiert:  " + zahlen);

        Collections.reverse(zahlen);
        System.out.println("Umgekehrt: " + zahlen);

        Collections.shuffle(zahlen);
        System.out.println("Zufällig:  " + zahlen);

        System.out.println("Maximum:   " + Collections.max(zahlen));
        System.out.println("Minimum:   " + Collections.min(zahlen));

        Collections.sort(zahlen);
        int pos = Collections.binarySearch(zahlen, 7);
        System.out.println("Position von 7 (sortiert): Index " + pos);
        System.out.println();

        System.out.println("✅ Lektion 11 abgeschlossen!\n");
    }
}




