package de.phl.crashkurs.k27;

/**
 * Kapitel 27: ein gespieltes Spiel der Hobby-Fußballliga.
 * Ein Spiel ist ein fester Datensatz: Das Ergebnis steht fest und ändert sich nie (unveränderliche Klasse, Kapitel 21).
 * Diese Datei ist fertig und bleibt unverändert.
 */
public class Match {

    private final String home;
    private final String away;
    private final int homeGoals;
    private final int awayGoals;

    /**
     * Legt ein gespieltes Spiel an.
     *
     * @param home      das Heimteam, zum Beispiel "Union"
     * @param away      das Gastteam, zum Beispiel "Dynamo"
     * @param homeGoals die Tore des Heimteams
     * @param awayGoals die Tore des Gastteams
     */
    public Match(String home, String away, int homeGoals, int awayGoals) {
        this.home = home;
        this.away = away;
        this.homeGoals = homeGoals;
        this.awayGoals = awayGoals;
    }

    /** @return das Heimteam */
    public String getHome() {
        return home;
    }

    /** @return das Gastteam */
    public String getAway() {
        return away;
    }

    /** @return die Tore des Heimteams */
    public int getHomeGoals() {
        return homeGoals;
    }

    /** @return die Tore des Gastteams */
    public int getAwayGoals() {
        return awayGoals;
    }

    /** @return die Tore beider Teams zusammen */
    public int totalGoals() {
        return homeGoals + awayGoals;
    }

    /** @return das Spiel als Text, zum Beispiel "Union 2:1 Dynamo" */
    @Override
    public String toString() {
        return home + " " + homeGoals + ":" + awayGoals + " " + away;
    }
}
