package de.phl.crashkurs.k24;

/**
 * Kapitel 24: eine Regel, die sagt, wie lange vor einem Termin die App erinnert.
 * Ein Interface legt nur fest, welche Methoden es gibt. Wie gerechnet wird, schreibt jede Klasse,
 * die das Interface implementiert (PriorityRule, EarlyRule).
 * Diese Datei ist fertig und bleibt unverändert.
 */
public interface ReminderRule {

    /**
     * Wie viele Minuten vor dem Termin soll die Erinnerung kommen?
     *
     * @param startMinute Beginn des Termins in Minuten nach Mitternacht (0 bis 1439)
     * @param priority    Wichtigkeit des Termins, 1 bis 3
     * @return der Vorlauf in Minuten
     */
    int minutesBefore(int startMinute, int priority);

    /**
     * Gilt die Regel für einen Termin dieser Wichtigkeit? Ohne eigene Fassung: immer.
     *
     * @param priority Wichtigkeit des Termins, 1 bis 3
     * @return true, wenn die Regel erinnern soll
     */
    default boolean appliesTo(int priority) {
        return true;
    }
}
