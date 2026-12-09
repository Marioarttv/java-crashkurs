package de.phl.crashkurs.k25;

import java.util.Iterator;

/**
 * Kapitel 25, Aufgabe 3: die Stockwerke eines Hauses, von oben nach unten.
 * Weil die Klasse Iterable<Integer> implementiert, darf ein Floors-Objekt in einer for-each-Schleife stehen:
 * for (int floor : new Floors(3)) liefert 3, 2, 1, 0.
 * Klassenkopf, Attribut und Konstruktor bleiben unverändert.
 */
public class Floors implements Iterable<Integer> {

    private int top;

    /**
     * @param top das oberste Stockwerk (0 ist das Erdgeschoss), mindestens 0
     */
    public Floors(int top) {
        this.top = top;
    }

    /**
     * Kapitel 25, Aufgabe 3: Liefert für jede Schleife einen neuen DownIterator, der beim obersten Stockwerk beginnt.
     *
     * @return ein neuer Iterator über die Stockwerke von oben bis 0
     */
    @Override
    public Iterator<Integer> iterator() {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
        return null;
    }
}
