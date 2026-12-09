package de.phl.crashkurs.k14;

import java.util.ArrayList;

/**
 * Kapitel 14, Aufgabe 3: Die Fitnessuhr merkt sich die Schritte jedes Tages in einer Liste.
 * Das Attribut days und die Methode addDay sind fertig und bleiben unverändert.
 */
public class ActivityLog {

    private ArrayList<Integer> days = new ArrayList<>();

    /**
     * Hängt die Schritte eines Tages hinten an die Liste an.
     *
     * @param steps die Schritte des Tages
     */
    public void addDay(int steps) {
        days.add(steps);
    }

    /**
     * Rechnet den Durchschnitt der Schritte je Tag aus, mit Nachkommastellen.
     * Ohne Tage (leere Liste) ist der Durchschnitt 0.0.
     *
     * @return die Schritte je Tag im Durchschnitt, bei leerer Liste 0.0
     */
    public double average() {
        // TODO: Ersetz die Zeile darunter. Die Zeile mit "public double average" bleibt unverändert.
        return -1.0;
    }

    /**
     * Zählt die Tage mit mindestens goal Schritten (goal selbst zählt mit).
     *
     * @param goal das Tagesziel
     * @return die Zahl der Tage, an denen das Ziel erreicht wurde
     */
    public int daysAtLeast(int goal) {
        // TODO: Ersetz die Zeile darunter. Die Zeile mit "public int daysAtLeast" bleibt unverändert.
        return -1;
    }
}
