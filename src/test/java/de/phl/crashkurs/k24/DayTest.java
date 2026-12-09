package de.phl.crashkurs.k24;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.SortedSet;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Prüft Reminder.compareTo und Day.upcoming. Die Titel stehen absichtlich in einer anderen Reihenfolge
 * im Alphabet als die Uhrzeiten.
 */
@DisplayName("Kapitel 24, Aufgabe 3: Reminder.compareTo und Day.upcoming")
class DayTest {

    private static Reminder r(String title, int start) {
        return new Reminder(title, start, 2, new EarlyRule());
    }

    private static List<String> titel(Set<Reminder> s) {
        List<String> l = new ArrayList<>();
        for (Reminder x : s) {
            l.add(x.getTitle());
        }
        return l;
    }

    @Test
    @DisplayName("compareTo: die frühere Startzeit kommt zuerst")
    void vergleich() {
        Reminder yoga = r("Yoga", 420), arzt = r("Arzt", 900);
        assertTrue(yoga.compareTo(arzt) < 0, "Yoga um 7:00 kommt vor Arzt um 15:00: yoga.compareTo(arzt) muss negativ sein. "
                + "Vergleich zuerst die Startzeiten, nicht die Titel.");
        assertTrue(arzt.compareTo(yoga) > 0, "Arzt um 15:00 kommt nach Yoga um 7:00: arzt.compareTo(yoga) muss positiv sein.");
    }

    @Test
    @DisplayName("compareTo: bei gleicher Startzeit entscheidet der Titel")
    void gleicheUhrzeit() {
        Reminder kino = r("Kino", 1140), eltern = r("Elternabend", 1140);
        assertTrue(eltern.compareTo(kino) < 0, "Elternabend und Kino beginnen beide um 19:00. Dann entscheidet der Titel: Elternabend kommt vor Kino, "
                + "eltern.compareTo(kino) muss negativ sein. Vergleich die Titel mit compareTo von String.");
        assertTrue(kino.compareTo(eltern) > 0, "Kino kommt nach Elternabend (gleiche Uhrzeit): kino.compareTo(eltern) muss positiv sein.");
        assertEquals(0, kino.compareTo(r("Kino", 1140)), "Gleicher Titel und gleiche Uhrzeit: compareTo muss 0 liefern.");
    }

    @Test
    @DisplayName("upcoming liefert alle Erinnerungen als TreeSet, die früheste zuerst")
    void upcoming() {
        Day d = new Day();
        d.add(r("Friseur", 600));
        d.add(r("Elternabend", 1140));
        d.add(r("Yoga", 420));
        d.add(r("Arzt", 900));
        Set<Reminder> s = d.upcoming();
        assertNotNull(s, "upcoming darf nicht null zurückgeben.");
        assertEquals(List.of("Yoga", "Friseur", "Arzt", "Elternabend"), titel(s),
                "Die Erinnerungen müssen nach Uhrzeit sortiert sein: Yoga (7:00), Friseur (10:00), Arzt (15:00), Elternabend (19:00). "
                        + "Leg ein neues TreeSet an und füg jede Erinnerung aus reminders mit add hinzu.");
        assertTrue(s instanceof SortedSet, "upcoming soll ein TreeSet liefern: Set<Reminder> sorted = new TreeSet<>();");
    }

    @Test
    @DisplayName("upcoming verliert keine Erinnerung mit gleicher Uhrzeit")
    void keineGehtVerloren() {
        Day d = new Day();
        d.add(r("Kino", 1140));
        d.add(r("Arzt", 900));
        d.add(r("Elternabend", 1140));
        assertEquals(List.of("Arzt", "Elternabend", "Kino"), titel(d.upcoming()),
                "Kino und Elternabend beginnen beide um 19:00. Liefert compareTo bei ihnen 0, hält das TreeSet sie für gleich und nimmt die zweite nicht auf. "
                        + "Vergleich bei gleicher Startzeit die Titel.");
    }
}
