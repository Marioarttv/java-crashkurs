package de.phl.crashkurs.k24;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

/**
 * Kapitel 24: die Erinnerungen eines Tages, in der Reihenfolge, in der sie eingetragen wurden.
 * Aufgabe 3 ist die Methode upcoming. Alles andere in dieser Datei ist fertig und bleibt unverändert.
 */
public class Day {

    private List<Reminder> reminders = new ArrayList<>();

    public void add(Reminder reminder) {
        reminders.add(reminder);
    }

    /**
     * Kapitel 24, Aufgabe 3: Alle Erinnerungen des Tages, sortiert nach compareTo von Reminder.
     * Das Ergebnis ist ein neues TreeSet mit allen Erinnerungen aus reminders.
     *
     * @return alle Erinnerungen als TreeSet, die früheste zuerst
     */
    public Set<Reminder> upcoming() {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
        return new TreeSet<>();
    }
}
