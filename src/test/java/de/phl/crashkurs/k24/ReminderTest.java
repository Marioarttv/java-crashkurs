package de.phl.crashkurs.k24;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Prüft Reminder.alarmMinute mit PriorityRule, EarlyRule und einer dritten Regel, die es nur in diesem Test gibt.
 */
@DisplayName("Kapitel 24, Aufgabe 2: Reminder.alarmMinute")
class ReminderTest {

    /** Eine Regel nur für diesen Test: immer 100 Minuten vorher, aber nicht bei Wichtigkeit 2. */
    static class TestRule implements ReminderRule {
        @Override
        public int minutesBefore(int startMinute, int priority) {
            return 100;
        }

        @Override
        public boolean appliesTo(int priority) {
            return priority != 2;
        }
    }

    private static void klingelt(int erwartet, Reminder r, String fall) {
        Optional<Integer> o = r.alarmMinute();
        assertNotNull(o, fall + ": alarmMinute darf nie null zurückgeben, sondern immer ein Optional.");
        assertTrue(o.isPresent(), fall + ": Die Erinnerung ist aktiv, also muss das Optional die Alarmminute enthalten. "
                + "Optional.empty() gehört nur zu Erinnerungen, für die isActive() false liefert.");
        assertEquals(erwartet, o.get(), fall + ": erwartet Minute " + erwartet + ".");
    }

    private static void stumm(Reminder r, String fall) {
        Optional<Integer> o = r.alarmMinute();
        assertNotNull(o, fall + ": alarmMinute darf nie null zurückgeben, sondern Optional.empty().");
        assertTrue(o.isEmpty(), fall + ": Die Erinnerung ist nicht aktiv (isActive() liefert false). Dann muss das Ergebnis leer sein. Prüfst du isActive() zuerst?");
    }

    @Test
    @DisplayName("Mit PriorityRule: 15 Minuten je Wichtigkeitsstufe, Wichtigkeit 1 klingelt nicht")
    void prioritaet() {
        klingelt(570, new Reminder("Arzt", 600, 2, new PriorityRule()), "Arzt um 10:00 (600), Wichtigkeit 2: 30 Minuten vorher, also 570. "
                + "Rechnest du startMinute minus rule.minutesBefore(startMinute, priority)?");
        klingelt(555, new Reminder("Arzt", 600, 3, new PriorityRule()), "Arzt um 10:00 (600), Wichtigkeit 3: 45 Minuten vorher, also 555");
        stumm(new Reminder("Arzt", 600, 1, new PriorityRule()), "Arzt um 10:00, Wichtigkeit 1, PriorityRule");
    }

    @Test
    @DisplayName("Mit EarlyRule: vor 8:00 Uhr am Vorabend um 20:00 Uhr, sonst 30 Minuten vorher")
    void frueh() {
        klingelt(450, new Reminder("Yoga", 480, 1, new EarlyRule()), "Yoga um 8:00 (480): 30 Minuten vorher, also 450");
        klingelt(1140, new Reminder("Kino", 1170, 2, new EarlyRule()), "Kino um 19:30 (1170): 30 Minuten vorher, also 1140");
        klingelt(1200, new Reminder("Zug", 420, 1, new EarlyRule()), "Zug um 7:00 (420): 420 - 660 = -240, am Vortag ist das 1200 (20:00 Uhr). "
                + "Gibst du das Ergebnis durch toDayMinute zurück?");
        klingelt(1200, new Reminder("Zug", 479, 3, new EarlyRule()), "Zug um 7:59 (479): Alarm am Vorabend um 20:00 Uhr (1200)");
    }

    @Test
    @DisplayName("Ein Alarm vor Mitternacht liegt am Vortag")
    void vortag() {
        klingelt(1415, new Reminder("Nachtzug", 20, 3, new PriorityRule()), "Nachtzug um 0:20 (20), Wichtigkeit 3: 20 - 45 = -25, am Vortag ist das 1415 (23:35 Uhr). "
                + "Gibst du das Ergebnis durch toDayMinute zurück?");
    }

    @Test
    @DisplayName("Jede Regel funktioniert, auch eine, die Reminder nicht kennt")
    void andereRegel() {
        klingelt(400, new Reminder("Probe", 500, 1, new TestRule()), "Eine Regel mit immer 100 Minuten Vorlauf, Termin um 500: Alarm um 400. "
                + "Frag das Attribut rule, statt selbst nach der Art der Regel zu unterscheiden");
        stumm(new Reminder("Probe", 500, 2, new TestRule()), "Eine Regel, die bei Wichtigkeit 2 nicht gilt");
    }
}
