package de.phl.crashkurs.k22;

/**
 * Kapitel 22: ein Gerät im Smart Home. Diese Klasse ist die Oberklasse aller Geräte.
 * Jedes Gerät hat eine Kennung (id), einen Raum (room), eine Leistung in Watt (watts) und ist an oder aus (on).
 * Aufgabe 3 steht ganz unten. Alles andere in dieser Datei ist fertig und bleibt unverändert.
 */
public class Device {

    private final String id;
    private final String room;
    private boolean on;
    protected int watts;

    public Device(String id, String room, int watts) {
        this.id = id;
        this.room = room;
        this.watts = watts;
    }

    public String getId() {
        return id;
    }

    public String getRoom() {
        return room;
    }

    public boolean isOn() {
        return on;
    }

    public void switchOn() {
        on = true;
    }

    public void switchOff() {
        on = false;
    }

    /**
     * Wie viele Wattstunden verbraucht das Gerät in so vielen Minuten?
     * Ist es aus, sind es 0. Ist es an, sind es watts * minutes / 60 (ganze Zahl, ohne Nachkommastellen).
     *
     * @param minutes die Zeit in Minuten
     * @return der Verbrauch in Wattstunden
     */
    public int wattHours(int minutes) {
        if (!on) {
            return 0;
        }
        return watts * minutes / 60;
    }

    /**
     * Kapitel 22, Aufgabe 3: Zwei Geräte sind gleich, wenn sie dieselbe Kennung (id) haben.
     * Die ersten Zeilen sind vorgegeben und bleiben unverändert.
     *
     * @param o das andere Objekt
     * @return true, wenn o ein Device mit derselben Kennung ist
     */
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Device)) {
            return false;
        }
        Device other = (Device) o;
        // TODO: Ersetze die nächste Zeile. Vergleiche die Kennung dieses Geräts mit der Kennung von other.
        return super.equals(o);
    }

    /**
     * Kapitel 22, Aufgabe 3: Geräte mit derselben Kennung liefern dieselbe Zahl.
     *
     * @return eine Zahl aus der Kennung
     */
    @Override
    public int hashCode() {
        // TODO: Ersetze die nächste Zeile. Bilde die Zahl aus der Kennung (id).
        return super.hashCode();
    }
}
