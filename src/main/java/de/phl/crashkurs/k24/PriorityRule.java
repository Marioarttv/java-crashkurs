package de.phl.crashkurs.k24;

/**
 * Kapitel 24: Je wichtiger der Termin, desto früher die Erinnerung: 15 Minuten je Stufe.
 * Termine der Wichtigkeit 1 bekommen gar keine Erinnerung.
 * Diese Datei ist fertig und bleibt unverändert.
 */
public class PriorityRule implements ReminderRule {

    public static final int MINUTES_PER_LEVEL = 15;

    @Override
    public int minutesBefore(int startMinute, int priority) {
        return MINUTES_PER_LEVEL * priority;
    }

    @Override
    public boolean appliesTo(int priority) {
        return priority >= 2;
    }
}
