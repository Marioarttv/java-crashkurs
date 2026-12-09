package de.phl.crashkurs.k25;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Kapitel 25, Aufgabe 3: läuft die Stockwerke von oben bis 0 ab.
 * Das Attribut current ist das Stockwerk, das next() als Nächstes liefert.
 * Klassenkopf, Attribut und Konstruktor bleiben unverändert.
 */
public class DownIterator implements Iterator<Integer> {

    private int current;

    public DownIterator(int top) {
        this.current = top;
    }

    /**
     * Kapitel 25, Aufgabe 3: Gibt es noch ein Stockwerk? Das Erdgeschoss (0) zählt mit.
     *
     * @return true, solange current nicht unter 0 liegt
     */
    @Override
    public boolean hasNext() {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
        return false;
    }

    /**
     * Kapitel 25, Aufgabe 3: Liefert das nächste Stockwerk und zählt current eins herunter.
     * Gibt es kein Stockwerk mehr, wirf eine NoSuchElementException mit dem Text "Unten angekommen".
     *
     * @return das Stockwerk
     */
    @Override
    public Integer next() {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
        return null;
    }
}
