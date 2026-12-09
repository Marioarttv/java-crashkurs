package de.phl.crashkurs.k29;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

@DisplayName("Kapitel 29, Aufgabe 1: BookingApp.book")
class BookTest {

    private static SalonCalendar kalender() {
        return new SalonCalendar(new String[] { "09:00", "11:00", "14:00" });
    }

    @Test
    @DisplayName("Freie Zeit: \"Gebucht: …\", danach ist sie reserviert")
    void freieZeit() {
        SalonCalendar calendar = kalender();
        BookingApp app = new BookingApp(calendar);
        assertEquals("Gebucht: 11:00", app.book("11:00"), "11:00 ist frei: book muss \"Gebucht: 11:00\" zurückgeben (mit Leerzeichen nach dem Doppelpunkt).");
        assertEquals(2, calendar.countFree(), "Nach dem Buchen von 11:00 sind nur noch 2 Zeiten frei. Rufst du calendar.reserve(slot) auf, wenn die Zeit frei ist?");
        assertFalse(calendar.isFree("11:00"), "Nach dem Buchen ist 11:00 nicht mehr frei.");
    }

    @Test
    @DisplayName("Belegte Zeit: \"Belegt: …\", der Kalender bleibt, wie er war")
    void belegteZeit() {
        SalonCalendar calendar = kalender();
        BookingApp app = new BookingApp(calendar);
        assertEquals("Belegt: 10:00", app.book("10:00"), "10:00 ist nicht frei: book muss \"Belegt: 10:00\" zurückgeben.");
        assertEquals(3, calendar.countFree(), "Bei einer belegten Zeit reserviert book nichts. Es sind weiter 3 Zeiten frei.");
    }

    @Test
    @DisplayName("Wie im Diagramm: book fragt den Kalender genau einmal mit isFree")
    void fragtZuerst() {
        SalonCalendar calendar = kalender();
        BookingApp app = new BookingApp(calendar);
        app.book("09:00");
        assertEquals(1, calendar.getRequests(), "Im Diagramm schickt app genau eine Nachricht isFree(slot) an den Kalender, bevor es reserviert. "
                + "Nach book(\"09:00\") muss der Kalender genau 1 Anfrage gezählt haben.");
        app.book("09:00");
        assertEquals(2, calendar.getRequests(), "Auch beim zweiten Mal fragt book genau einmal. Jetzt ist 09:00 belegt.");
        assertEquals(2, calendar.countFree(), "09:00 ist nur einmal reserviert worden: Es sind noch 2 Zeiten frei.");
    }
}
