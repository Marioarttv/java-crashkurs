package de.phl.crashkurs.k22;

/**
 * Kapitel 22: eine Lampe ist ein Gerät, das sich dimmen lässt.
 * Sie erbt alles von Device und hat dazu ihre Helligkeit in Prozent (brightness, 0 bis 100).
 * Aufgabe 1 ist die Methode setBrightness. Alles andere in dieser Datei ist fertig und bleibt unverändert.
 */
public class Lamp extends Device {

    public static final int MAX_WATTS = 12;

    private int brightness = 100;

    public Lamp(String id, String room) {
        super(id, room, MAX_WATTS);
    }

    public int getBrightness() {
        return brightness;
    }

    /**
     * Kapitel 22, Aufgabe 1: Stellt die Helligkeit in Prozent ein.
     * Zuerst prüfen: Liegt percent nicht zwischen 0 und 100, wirf eine IllegalArgumentException
     * mit dem Text "Erlaubt sind 0 bis 100 Prozent". Dann ändert sich nichts.
     * Sonst: brightness bekommt den Wert von percent. Die geerbte Leistung watts wird die Höchstleistung MAX_WATTS
     * mal percent geteilt durch 100 (erst malnehmen, dann teilen).
     * Bei 0 Prozent schaltet sich die Lampe aus (switchOff). Ist sie aus und percent größer als 0,
     * schaltet sie sich ein (switchOn).
     *
     * @param percent die neue Helligkeit in Prozent
     */
    public void setBrightness(int percent) {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
    }
}
