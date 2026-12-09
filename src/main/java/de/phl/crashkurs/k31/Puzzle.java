package de.phl.crashkurs.k31;

/**
 * Kapitel 31, Aufgabe 3: ein Rätsel, dessen Lösung eine ganze Zahl ist.
 * Die Klasse ist abstrakt: Wie eine Antwort geprüft wird, schreibt jede Rätselart selbst (Methode check).
 * Ein Beispiel ist CandlePuzzle. Diese Datei ist fertig und bleibt unverändert.
 */
public abstract class Puzzle implements Solvable {

    private final int solution;
    private int attempts;

    /**
     * Legt ein Rätsel mit seiner Lösungszahl an.
     *
     * @param solution die Zahl, um die es im Rätsel geht
     */
    public Puzzle(int solution) {
        this.solution = solution;
    }

    /** @return die Zahl, um die es im Rätsel geht */
    public int getSolution() {
        return solution;
    }

    @Override
    public boolean tryAnswer(String answer) {
        attempts++;
        return check(answer);
    }

    @Override
    public int attempts() {
        return attempts;
    }

    /**
     * Stimmt die Antwort? Jede Rätselart prüft anders.
     *
     * @param answer die Antwort des Teams, nicht null
     * @return true, wenn die Antwort stimmt, sonst false
     */
    public abstract boolean check(String answer);
}
