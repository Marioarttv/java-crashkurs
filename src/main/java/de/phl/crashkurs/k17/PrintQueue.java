package de.phl.crashkurs.k17;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/**
 * Kapitel 17: die Warteschlange am Kopierer im Copyshop.
 * Jeder Druckauftrag ist ein Dateiname, zum Beispiel "flyer.pdf". Wer zuerst kommt, wird zuerst gedruckt.
 * Aufgabe 1 sind die Methoden submit und printNext, Aufgabe 3 ist die Methode printAll (sie braucht submit aus Aufgabe 1).
 * Das Attribut jobs und die Methode waiting sind fertig und bleiben unverändert.
 */
public class PrintQueue {

    private Queue<String> jobs = new ArrayDeque<>();

    /**
     * Gibt zurück, wie viele Aufträge gerade warten.
     *
     * @return die Zahl der wartenden Aufträge
     */
    public int waiting() {
        return jobs.size();
    }

    /**
     * Kapitel 17, Aufgabe 1: Stellt einen Auftrag hinten an die Warteschlange.
     *
     * @param file der Dateiname des Auftrags
     */
    public void submit(String file) {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
    }

    /**
     * Kapitel 17, Aufgabe 1: Druckt den Auftrag, der vorn in der Warteschlange steht.
     * Die Methode nimmt ihn aus der Schlange und gibt seinen Dateinamen zurück.
     * Wartet gerade kein Auftrag, gibt sie den Text "Keine Aufträge" zurück.
     *
     * @return der Dateiname des gedruckten Auftrags oder "Keine Aufträge"
     */
    public String printNext() {
        // TODO: Ersetz die Zeile mit return null durch deinen Code. Die Zeile mit dem Methodenkopf bleibt unverändert.
        return null;
    }

    /**
     * Kapitel 17, Aufgabe 3: Druckt alle wartenden Aufträge, von vorn nach hinten.
     * Danach ist die Warteschlange leer. Entwürfe druckt der Kopierer nicht:
     * Ein Auftrag, dessen Dateiname mit "entwurf" beginnt, verlässt die Schlange,
     * kommt aber nicht in die Liste.
     *
     * @return die gedruckten Dateinamen in der Reihenfolge, in der sie gedruckt wurden
     */
    public List<String> printAll() {
        // TODO: Ersetz die Zeile mit return null durch deinen Code. Die Zeile mit dem Methodenkopf bleibt unverändert.
        return null;
    }
}
