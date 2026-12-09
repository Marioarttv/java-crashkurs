package de.phl.crashkurs.k21;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

@DisplayName("Kapitel 21, Aufgabe 2: Booking mit Optional")
class BookingTest {

    private static Booking neu() {
        Booking b = new Booking("Lea");
        try {
            b.hasSeat();
        } catch (NullPointerException e) {
            fail("hasSeat() bricht mit einer NullPointerException ab: seat ist noch null. Gib dem Attribut den Startwert Optional.empty().");
        }
        return b;
    }

    @Test
    @DisplayName("Neue Buchung: kein Platz, seatText liefert \"freie Platzwahl\"")
    void neueBuchung() {
        Booking b = neu();
        assertFalse(b.hasSeat(), "Eine neue Buchung hat noch keinen Platz.");
        assertEquals("freie Platzwahl", b.seatText(), "Ohne Reservierung muss seatText() \"freie Platzwahl\" liefern. Benutzt du seat.orElse(\"freie Platzwahl\")?");
    }

    @Test
    @DisplayName("Neue Buchung: getSeat wirft NoSuchElementException")
    void getSeatLeer() {
        Booking b = neu();
        assertThrows(NoSuchElementException.class, b::getSeat,
                "Ohne Reservierung muss getSeat() eine NoSuchElementException werfen. seat.get() auf einer leeren Hülle macht genau das.");
    }

    @Test
    @DisplayName("Nach reserve: Platz da, getSeat und seatText liefern ihn")
    void reserviert() {
        Booking b = neu();
        b.reserve("Wagen 5, Platz 61");
        assertTrue(b.hasSeat(), "Nach reserve(…) muss ein Platz reserviert sein. Setzt du seat auf Optional.of(seat)?");
        assertEquals("Wagen 5, Platz 61", b.getSeat(), "getSeat() muss den reservierten Platz liefern.");
        assertEquals("Wagen 5, Platz 61", b.seatText(), "Mit Reservierung muss seatText() den Platz liefern, nicht den Ersatztext.");
    }

    @Test
    @DisplayName("Zweites reserve ersetzt den Platz")
    void ersetzen() {
        Booking b = neu();
        b.reserve("Wagen 5, Platz 61");
        b.reserve("Wagen 7, Platz 12");
        assertEquals("Wagen 7, Platz 12", b.getSeat(), "Nach einem zweiten reserve(…) gilt der neue Platz.");
    }

    @Test
    @DisplayName("reserve(null): IllegalArgumentException, die Buchung bleibt, wie sie war")
    void nullAbweisen() {
        Booking b = neu();
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> b.reserve(null),
                "reserve(null) muss eine IllegalArgumentException werfen. Prüfst du am Anfang, ob seat null ist?");
        assertEquals("Ohne Platz keine Reservierung", e.getMessage(), "Der Text der Exception stimmt noch nicht. Schreib ihn genau so wie in der Aufgabe.");
        assertFalse(b.hasSeat(), "Nach reserve(null) darf kein Platz reserviert sein.");
        b.reserve("Wagen 5, Platz 61");
        assertThrows(IllegalArgumentException.class, () -> b.reserve(null), "Auch mit Reservierung muss reserve(null) eine IllegalArgumentException werfen.");
        assertEquals("Wagen 5, Platz 61", b.getSeat(), "Nach reserve(null) muss der alte Platz bleiben. Prüf zuerst und ändere erst danach etwas.");
    }
}
