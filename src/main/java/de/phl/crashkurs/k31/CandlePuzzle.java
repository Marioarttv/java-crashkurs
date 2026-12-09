package de.phl.crashkurs.k31;

/**
 * Kapitel 31: eine fertige Rätselart, als Vorbild für Aufgabe 3. Diese Datei ist fertig und bleibt unverändert.
 * Im Raum brennen Kerzen. Gesucht ist ein Wort mit so vielen Buchstaben, wie Kerzen brennen.
 */
public class CandlePuzzle extends Puzzle {

    /**
     * Legt das Rätsel an.
     *
     * @param candles wie viele Kerzen brennen
     */
    public CandlePuzzle(int candles) {
        super(candles);
    }

    @Override
    public boolean check(String answer) {
        return answer.length() == getSolution();
    }
}
