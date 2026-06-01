package ch.diethelm.lektion09_interfaces;

/**
 * ModernerDrucker implementiert das Drucker-Interface.
 * Eine Klasse kann mehrere Interfaces implementieren (kommagetrennt).
 */
public class ModernerDrucker implements Drucker {

    @Override
    public void drucken(String dokument) {
        System.out.println("🖨️  Drucker: Drucke '" + dokument + "'...");
    }

    @Override
    public void scannen() {
        System.out.println("📄 Scanner: Scanne Dokument...");
    }
}

