package de.phl.crashkurs.k31;

import java.util.List;

/**
 * Kapitel 31, Aufgabe 4: die Tafel mit den Ergebnissen aller Teams.
 * Das Attribut results, der Konstruktor und getResults sind fertig und bleiben unverändert.
 * Löse beide Methoden mit einem Stream: results.stream(), dann die Stationen. Die Liste results selbst bleibt unverändert.
 */
public class Scoreboard {

    private final List<TeamResult> results;

    /**
     * Legt die Tafel an.
     *
     * @param results die Ergebnisse aller Teams, in der Reihenfolge, in der sie gespielt haben
     */
    public Scoreboard(List<TeamResult> results) {
        this.results = results;
    }

    /** @return die Ergebnisse aller Teams */
    public List<TeamResult> getResults() {
        return results;
    }

    /**
     * Kapitel 31, Aufgabe 4: Die besten Zeiten.
     * Es zählen nur Teams, die herausgekommen sind. Die beste (kleinste) Zeit steht vorn.
     * Haben zwei Teams gleich viele Minuten gebraucht, steht die Zahl zweimal in der Liste.
     *
     * @return eine neue Liste mit den Minuten der Teams, die herausgekommen sind, aufsteigend sortiert
     */
    public List<Integer> bestTimes() {
        // TODO: Ersetz die Zeile darunter. Die Zeile mit "public List<Integer> bestTimes" bleibt unverändert.
        return null;
    }

    /**
     * Kapitel 31, Aufgabe 4: Welche Teams waren schnell genug?
     * Gesucht sind die Teams, die herausgekommen sind und dafür höchstens maxMinutes Minuten gebraucht haben.
     *
     * @param maxMinutes die längste erlaubte Zeit in Minuten
     * @return eine neue Liste mit den Namen dieser Teams, in der Reihenfolge der Ergebnisse
     */
    public List<String> teamsWithin(int maxMinutes) {
        // TODO: Ersetz die Zeile darunter. Die Zeile mit "public List<String> teamsWithin" bleibt unverändert.
        return null;
    }
}
