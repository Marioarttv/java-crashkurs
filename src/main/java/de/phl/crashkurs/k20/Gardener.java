package de.phl.crashkurs.k20;

import java.util.ArrayList;
import java.util.List;

/**
 * Kapitel 20: eine Patin oder ein Pate im Gemeinschaftsgarten. Eine Patin betreut beliebig viele Beete.
 * Welche Beete sie betreut, steht in ihrer Liste beds. Die Patenschaft vermittelt der Garten (Garden.adopt).
 * Aufgabe 3 ist die Methode harvestDays. Alles andere in dieser Datei ist fertig und bleibt unverändert.
 */
public class Gardener {

    private String name;
    private List<Bed> beds = new ArrayList<>();

    public Gardener(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    /** Die Beete dieser Patin, in der Reihenfolge, in der sie dazukamen. */
    public List<Bed> getBeds() {
        return beds;
    }

    /**
     * Trägt ein Beet in die Liste dieser Patin ein. Ändert nur diese Seite der Patenschaft.
     * Ohne Sichtbarkeit davor: Nur Klassen im Ordner k20 dürfen diese Methode aufrufen (Kapitel 19).
     */
    void addBed(Bed bed) {
        beds.add(bed);
    }

    /**
     * Kapitel 20, Aufgabe 3: Gibt zurück, wie viele Pflanzentage alle Beete dieser Patin zusammen haben.
     * Frag dafür jedes Beet nach seinem harvestDays() und zähle die Ergebnisse zusammen.
     * Ohne Beete ist das Ergebnis 0.
     *
     * @return die Summe von harvestDays() über alle Beete dieser Patin
     */
    public int harvestDays() {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
        return -1;
    }

    @Override
    public String toString() {
        return name + ", Beete: " + beds.size();
    }
}
