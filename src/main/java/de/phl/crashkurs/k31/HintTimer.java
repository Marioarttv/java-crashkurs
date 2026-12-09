package de.phl.crashkurs.k31;

/**
 * Kapitel 31, Aufgabe 5: der Takt, in dem die Spielleitung Hinweise gibt. Diese Datei ist fertig und bleibt unverändert.
 * Du testest dieses Interface. Das Objekt holst du immer mit {@link GameMaster#hintTimer()}.
 *
 * <p>Ein Spiel dauert 60 Minuten. Die Spielleitung gibt Hinweise nach einem festen Takt:</p>
 * <ul>
 *   <li>bis Minute 9: noch kein Hinweis</li>
 *   <li>Minute 10 bis 24: 1 Hinweis</li>
 *   <li>Minute 25 bis 39: 2 Hinweise</li>
 *   <li>Minute 40 bis 54: 3 Hinweise</li>
 *   <li>Minute 55 bis 60: 4 Hinweise</li>
 * </ul>
 */
public interface HintTimer {

    /**
     * Wie viele Hinweise darf das Team bis jetzt bekommen haben?
     *
     * @param minutes die gespielten Minuten, 0 bis 60
     * @return die Zahl der Hinweise, 0 bis 4
     * @throws IllegalArgumentException wenn {@code minutes} kleiner als 0 oder größer als 60 ist
     */
    int hintsAvailable(int minutes);
}
