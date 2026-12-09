package de.phl.crashkurs.k20;

import java.util.ArrayList;
import java.util.List;

/**
 * Kapitel 20: der Gemeinschaftsgarten mit seinen Beeten. Der Garten vermittelt die Patenschaften.
 * Aufgabe 3 ist die Methode adopt. Alles andere in dieser Datei ist fertig und bleibt unverändert.
 */
public class Garden {

    private List<Bed> beds = new ArrayList<>();

    public void addBed(Bed bed) {
        beds.add(bed);
    }

    /** Die Zahl aller Pflanzen im Garten. Der Garten fragt dafür jedes Beet (Delegieren). */
    public int countPlants() {
        int total = 0;
        for (Bed bed : beds) {
            total = total + bed.count();
        }
        return total;
    }

    /**
     * Kapitel 20, Aufgabe 3: Gibt das Beet bed in die Obhut von g. Beide Seiten der Patenschaft ändern sich:
     * Das Beet kennt danach g (getGardener), und g hat das Beet in seiner Liste (getBeds).
     * Hat das Beet schon jemanden, wirft die Methode eine IllegalStateException mit dem Text
     * "Das Beet hat schon eine Patenschaft". Dann ändert sich nichts.
     *
     * @param bed das Beet
     * @param g   die neue Patin oder der neue Pate
     * @throws IllegalStateException wenn das Beet schon jemanden hat
     */
    public void adopt(Bed bed, Gardener g) {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
    }
}
