package de.phl.crashkurs.k27;

import java.util.List;

/**
 * Kapitel 27, Aufgaben 1 bis 3: eine gespielte Saison der Hobby-Fußballliga.
 * Das Attribut matches, der Konstruktor und getMatches sind fertig und bleiben unverändert.
 * Löse jede Aufgabe mit einem Stream: matches.stream(), dann die Stationen. Die Liste matches selbst bleibt dabei unverändert.
 */
public class Season {

    private final List<Match> matches;

    /**
     * Legt eine Saison mit ihren Spielen an.
     *
     * @param matches alle Spiele der Saison, in der Reihenfolge, in der sie gespielt wurden
     */
    public Season(List<Match> matches) {
        this.matches = matches;
    }

    /** @return alle Spiele der Saison */
    public List<Match> getMatches() {
        return matches;
    }

    /**
     * Kapitel 27, Aufgabe 1: Zählt die Heimsiege.
     * Ein Heimsieg ist ein Spiel, in dem das Heimteam mehr Tore geschossen hat als das Gastteam.
     *
     * @return die Zahl der Heimsiege, 0 bei einer leeren Saison
     */
    public long homeWins() {
        // TODO: Ersetz die Zeile darunter. Die Zeile mit "public long homeWins" bleibt unverändert.
        return -1;
    }

    /**
     * Kapitel 27, Aufgabe 2: Die Ergebnisse eines Teams, eine Zeile je Spiel, in der Reihenfolge der Saison.
     * Spiele, in denen das Team nicht mitspielt, fallen weg.
     * Form einer Zeile: zuerst "H" (Heimspiel) oder "A" (Auswärtsspiel), ein Leerzeichen,
     * dann die Tore des Teams, ein Doppelpunkt, die Tore des Gegners. Zum Beispiel "H 2:1" oder "A 0:3".
     *
     * @param team der Name des Teams, zum Beispiel "Union"
     * @return eine neue Liste mit einer Zeile je Spiel des Teams; leer, wenn das Team nicht mitspielt
     */
    public List<String> resultsOf(String team) {
        // TODO: Ersetz die Zeile darunter. Die Zeile mit "public List<String> resultsOf" bleibt unverändert.
        return null;
    }

    /**
     * Kapitel 27, Aufgabe 3: Die Torzahlen der torreichen Spiele, aufsteigend sortiert.
     * Torreich ist ein Spiel mit mindestens 3 Toren (beide Teams zusammen).
     * Haben zwei Spiele gleich viele Tore, steht die Zahl zweimal in der Liste.
     *
     * @return eine neue Liste mit den Torzahlen der torreichen Spiele, die kleinste zuerst
     */
    public List<Integer> goalTotalsSorted() {
        // TODO: Ersetz die Zeile darunter. Die Zeile mit "public List<Integer> goalTotalsSorted" bleibt unverändert.
        return null;
    }

    /**
     * Kapitel 27, Aufgabe 3: Fiel in jedem Spiel der Saison mindestens ein Tor?
     * In einer leeren Saison gibt es kein Spiel ohne Tor. Dann ist das Ergebnis true.
     *
     * @return true, wenn kein Spiel 0:0 endete, sonst false
     */
    public boolean everyMatchHasGoals() {
        // TODO: Ersetz die Zeile darunter. Die Zeile mit "public boolean everyMatchHasGoals" bleibt unverändert.
        return false;
    }
}
