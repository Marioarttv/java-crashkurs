package de.phl.crashkurs.k31;

/**
 * Kapitel 31, Aufgabe 3: alles, was ein Team im Escape Room lösen kann.
 * Diese Datei ist fertig und bleibt unverändert.
 */
public interface Solvable {

    /**
     * Das Team probiert eine Antwort. Der Versuch wird mitgezählt.
     *
     * @param answer die Antwort des Teams
     * @return true, wenn die Antwort stimmt, sonst false
     */
    boolean tryAnswer(String answer);

    /** @return wie viele Antworten das Team bisher probiert hat */
    int attempts();
}
