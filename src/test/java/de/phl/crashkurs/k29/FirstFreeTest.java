package de.phl.crashkurs.k29;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Kapitel 29, Aufgabe 2: BookingApp.firstFree")
class FirstFreeTest {

    private static SalonCalendar kalender() {
        return new SalonCalendar(new String[] { "09:00", "11:00", "14:00" });
    }

    private static List<String> zeiten(String... z) {
        return new ArrayList<>(List.of(z));
    }

    @Test
    @DisplayName("Die erste freie Zeit in der Liste")
    void ersteFreie() {
        BookingApp app = new BookingApp(kalender());
        assertEquals(Optional.of("11:00"), app.firstFree(zeiten("10:00", "11:00", "14:00")),
                "10:00 ist belegt, 11:00 ist frei: firstFree muss Optional.of(\"11:00\") liefern.");
        assertEquals(Optional.of("09:00"), app.firstFree(zeiten("09:00", "10:00")), "09:00 ist gleich die erste und frei.");
    }

    @Test
    @DisplayName("Wie im Diagramm: Die Schleife hört bei der ersten freien Zeit auf")
    void hoertAuf() {
        SalonCalendar calendar = kalender();
        BookingApp app = new BookingApp(calendar);
        app.firstFree(zeiten("10:00", "11:00", "14:00", "15:00"));
        assertEquals(2, calendar.getRequests(), "Für 10:00 (belegt) und 11:00 (frei) fragt die App zweimal. Danach fragt sie nicht weiter: "
                + "Die Bedingung des loop [noch keine frei] ist nicht mehr erfüllt. Gib die freie Zeit sofort mit return zurück.");
        assertEquals(3, calendar.countFree(), "firstFree sucht nur und reserviert nichts.");
    }

    @Test
    @DisplayName("Keine Zeit frei: leeres Optional, jede Zeit einmal gefragt")
    void keineFrei() {
        SalonCalendar calendar = kalender();
        BookingApp app = new BookingApp(calendar);
        List<String> belegt = zeiten("10:00", "12:00", "16:00");
        assertEquals(Optional.empty(), app.firstFree(belegt), "Keine der Zeiten ist frei: firstFree muss Optional.empty() liefern.");
        assertEquals(3, calendar.getRequests(), "Ist keine Zeit frei, fragt die App jede der 3 Zeiten genau einmal.");
        assertEquals(3, belegt.size(), "firstFree darf die übergebene Liste nicht ändern.");
        assertEquals(Optional.empty(), app.firstFree(zeiten()), "Eine leere Liste: Es gibt nichts zu fragen, das Ergebnis ist leer.");
        assertEquals(3, calendar.getRequests(), "Bei einer leeren Liste fragt die App gar nicht.");
    }
}
