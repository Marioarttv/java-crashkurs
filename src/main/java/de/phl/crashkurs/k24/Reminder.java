package de.phl.crashkurs.k24;

import java.util.Optional;

/**
 * Kapitel 24: eine Erinnerung an einen Termin. Wann sie klingelt, rechnet die Regel aus, die der Konstruktor bekommt.
 * Aufgabe 2 ist die Methode alarmMinute, Aufgabe 3 die Methode compareTo.
 * Alles andere in dieser Datei ist fertig und bleibt unverändert.
 */
public class Reminder implements Comparable<Reminder> {

    public static final int MINUTES_PER_DAY = 1440;

    private String title;
    private int startMinute;
    private int priority;
    private ReminderRule rule;

    /**
     * @param title       Titel des Termins
     * @param startMinute Beginn in Minuten nach Mitternacht (0 bis 1439)
     * @param priority    Wichtigkeit, 1 bis 3
     * @param rule        die Regel, die den Vorlauf ausrechnet
     */
    public Reminder(String title, int startMinute, int priority, ReminderRule rule) {
        this.title = title;
        this.startMinute = startMinute;
        this.priority = priority;
        this.rule = rule;
    }

    public String getTitle() {
        return title;
    }

    public int getStartMinute() {
        return startMinute;
    }

    public int getPriority() {
        return priority;
    }

    /**
     * Soll diese Erinnerung überhaupt klingeln? Das entscheidet die Regel.
     *
     * @return true, wenn die Regel für diese Wichtigkeit gilt
     */
    public boolean isActive() {
        return rule.appliesTo(priority);
    }

    /**
     * Rechnet eine Minutenzahl vor Mitternacht (negativ) auf die Uhrzeit am Vortag um.
     * Beispiel: -30 wird 1410, also 23:30 Uhr am Vortag. Zahlen ab 0 bleiben, wie sie sind.
     */
    private int toDayMinute(int minute) {
        if (minute < 0) {
            return minute + MINUTES_PER_DAY;
        }
        return minute;
    }

    /**
     * Kapitel 24, Aufgabe 2: Wann klingelt die Erinnerung?
     * Ist sie nicht aktiv (isActive()), ist das Ergebnis leer.
     * Sonst: Startzeit minus den Vorlauf, den die Regel mit minutesBefore(startMinute, priority) liefert,
     * umgerechnet mit toDayMinute (ein Alarm vor Mitternacht liegt am Vortag).
     *
     * @return die Minute des Alarms nach Mitternacht, oder ein leeres Optional
     */
    public Optional<Integer> alarmMinute() {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
        return Optional.empty();
    }

    /**
     * Kapitel 24, Aufgabe 3: Reihenfolge zweier Erinnerungen.
     * Zuerst nach Startzeit (die frühere kommt zuerst). Bei gleicher Startzeit nach dem Titel (Alphabet).
     *
     * @param other die andere Erinnerung
     * @return negativ, wenn diese Erinnerung vor other kommt; 0, wenn beide gleich sind; positiv, wenn sie danach kommt
     */
    @Override
    public int compareTo(Reminder other) {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
        return 0;
    }
}
