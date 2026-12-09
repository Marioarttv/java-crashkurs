package de.phl.crashkurs.k20;

import java.util.ArrayList;
import java.util.List;

/**
 * Kapitel 20: ein Beet im Gemeinschaftsgarten. Es hat einen Namen, eine Liste von Pflanzen und höchstens eine Patin.
 * Ein Beet hat von Anfang an alle drei Attribute. Am Anfang ist die Liste leer und gardener ist null (noch niemand).
 * Aufgabe 2: die beiden Konstruktoren, plant und toString. Alles andere in dieser Datei ist fertig und bleibt unverändert.
 */
public class Bed {

    private String name;
    private List<Plant> plants = new ArrayList<>();
    private Gardener gardener;

    /**
     * Kapitel 20, Aufgabe 2: ein leeres Beet mit diesem Namen.
     *
     * @param name der Name des Beets, zum Beispiel "Kräuter"
     */
    public Bed(String name) {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
    }

    /**
     * Kapitel 20, Aufgabe 2: ein Beet mit diesem Namen, in dem schon die erste Pflanze steht.
     *
     * @param name  der Name des Beets
     * @param first die erste Pflanze im Beet
     */
    public Bed(String name, Plant first) {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
    }

    public String getName() {
        return name;
    }

    /** Die Patin oder der Pate dieses Beets, oder null, wenn es noch niemanden gibt. */
    public Gardener getGardener() {
        return gardener;
    }

    /**
     * Trägt die Patin in dieses Beet ein. Ändert nur diese Seite der Patenschaft.
     * Ohne Sichtbarkeit davor: Nur Klassen im Ordner k20 dürfen diese Methode aufrufen (Kapitel 19).
     */
    void setGardener(Gardener gardener) {
        this.gardener = gardener;
    }

    /** Die Zahl der Pflanzen in diesem Beet. */
    public int count() {
        return plants.size();
    }

    /**
     * Pflanzentage dieses Beets: die Tage bis zur Ernte aller Pflanzen in diesem Beet, zusammengezählt.
     * Das Beet fragt dafür jede Pflanze nach getDays() (Delegieren).
     */
    public int harvestDays() {
        int total = 0;
        for (Plant p : plants) {
            total = total + p.getDays();
        }
        return total;
    }

    /**
     * Kapitel 20, Aufgabe 2: setzt eine Pflanze hinten in die Liste dieses Beets.
     *
     * @param p die neue Pflanze
     */
    public void plant(Plant p) {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
    }

    /**
     * Kapitel 20, Aufgabe 2: der Name des Beets, ein Leerzeichen und dahinter die Pflanzen so, wie Java eine Liste ausgibt.
     * Beispiele: "Kräuter [BASIL, MINT]", ohne Pflanzen "Kräuter []".
     */
    @Override
    public String toString() {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
        return "";
    }
}
