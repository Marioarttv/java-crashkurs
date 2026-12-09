package de.phl.crashkurs.k31;

/**
 * Kapitel 31, Aufgabe 4: das Ergebnis eines Teams im Escape Room.
 * Ein fester Datensatz: Er ändert sich nach dem Konstruktor nie mehr (unveränderliche Klasse, Kapitel 21).
 * Diese Datei ist fertig und bleibt unverändert.
 */
public class TeamResult {

    private final String team;
    private final int minutes;
    private final boolean escaped;

    /**
     * Legt das Ergebnis eines Teams an.
     *
     * @param team    der Name des Teams, zum Beispiel "Komet"
     * @param minutes wie viele Minuten das Team im Raum war
     * @param escaped true, wenn das Team herausgekommen ist; false, wenn die Zeit abgelaufen ist oder es aufgegeben hat
     */
    public TeamResult(String team, int minutes, boolean escaped) {
        this.team = team;
        this.minutes = minutes;
        this.escaped = escaped;
    }

    /** @return der Name des Teams */
    public String getTeam() {
        return team;
    }

    /** @return wie viele Minuten das Team im Raum war */
    public int getMinutes() {
        return minutes;
    }

    /** @return true, wenn das Team herausgekommen ist */
    public boolean isEscaped() {
        return escaped;
    }

    /** @return das Ergebnis als Text, zum Beispiel "Komet 48 min (draußen)" */
    @Override
    public String toString() {
        return team + " " + minutes + " min (" + (escaped ? "draußen" : "nicht draußen") + ")";
    }
}
