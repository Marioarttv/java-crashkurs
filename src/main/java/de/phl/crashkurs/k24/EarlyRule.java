package de.phl.crashkurs.k24;

/**
 * Kapitel 24: Termine vor 8:00 Uhr kündigt die App schon am Vorabend um 20:00 Uhr an,
 * alle anderen 30 Minuten vorher. Beispiel: Ein Termin um 7:00 Uhr (420) bekommt 420 + 240 = 660 Minuten Vorlauf;
 * 660 Minuten vor 7:00 Uhr ist 20:00 Uhr am Vorabend.
 * appliesTo übernimmt die Klasse aus dem Interface (sie gilt immer).
 * Diese Datei ist fertig und bleibt unverändert.
 */
public class EarlyRule implements ReminderRule {

    public static final int MORNING = 480;   // 8:00 Uhr
    public static final int EVENING = 1200;  // 20:00 Uhr
    public static final int LEAD = 30;

    @Override
    public int minutesBefore(int startMinute, int priority) {
        if (startMinute < MORNING) {
            return startMinute + (1440 - EVENING);
        }
        return LEAD;
    }
}
