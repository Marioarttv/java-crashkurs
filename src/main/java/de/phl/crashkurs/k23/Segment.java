package de.phl.crashkurs.k23;

/**
 * Kapitel 23: ein Abschnitt einer Wanderroute.
 * Die Klasse ist abstrakt: Es gibt keine Objekte von Segment selbst, nur von ihren Unterklassen
 * (FlatSegment, ClimbSegment, FerrySegment und StairsSegment aus Aufgabe 1).
 * Diese Datei ist fertig und bleibt unverändert.
 */
public abstract class Segment {

    /**
     * Wie viele Minuten braucht die Gruppe für diesen Abschnitt?
     * Jede Unterklasse rechnet das aus ihren eigenen Attributen aus.
     *
     * @return die Gehzeit in Minuten
     */
    public abstract int minutes();
}
