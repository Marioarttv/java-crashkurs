package de.phl.crashkurs.k21;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

@DisplayName("Kapitel 21, Aufgabe 3: Fares mit Konstanten")
class FaresTest {

    private static void konstante(String name, int wert) {
        Field f;
        try {
            f = Fares.class.getDeclaredField(name);
        } catch (NoSuchFieldException e) {
            fail("In Fares fehlt die Konstante " + name + ". Schreib sie so: public static final int " + name + " = " + wert + ";");
            return;
        }
        int m = f.getModifiers();
        assertTrue(Modifier.isStatic(m) && Modifier.isFinal(m), name + " muss eine Konstante sein: static final.");
        assertTrue(Modifier.isPublic(m), name + " muss public sein.");
        assertEquals(int.class, f.getType(), name + " muss den Typ int haben.");
        try {
            assertEquals(wert, f.getInt(null), name + " muss den Wert " + wert + " haben.");
        } catch (IllegalAccessException e) {
            fail(name + " lässt sich nicht lesen: " + e);
        }
    }

    @Test
    @DisplayName("Die drei Konstanten: public static final int mit den richtigen Werten")
    void konstanten() {
        konstante("BASE_CENTS", 1490);
        konstante("CENTS_PER_STOP", 125);
        konstante("SEAT_CENTS", 450);
    }

    private static Journey fahrt(int halte) {
        List<String> stops = new ArrayList<>();
        for (int i = 0; i < halte; i++) {
            stops.add("Halt " + (i + 1));
        }
        return new Journey("Stuttgart", "Berlin", stops);
    }

    private static Booking buchung(boolean mitPlatz) {
        Booking b = new Booking("Lea");
        try {
            if (mitPlatz) {
                b.reserve("Wagen 5, Platz 61");
            }
            if (b.hasSeat() != mitPlatz) {
                fail("Dieser Test braucht Aufgabe 2: reserve(…) und hasSeat() müssen stimmen. Löse zuerst Aufgabe 2.");
            }
        } catch (NullPointerException e) {
            fail("Dieser Test braucht Aufgabe 2: seat braucht den Startwert Optional.empty(). Löse zuerst Aufgabe 2.");
        }
        return b;
    }

    @Test
    @DisplayName("Ohne Halt, ohne Platz: 14,90 Euro")
    void nurGrundpreis() {
        assertEquals(14.90, Fares.price(fahrt(0), buchung(false)), 0.001,
                "Ohne Halt und ohne Platz ist es nur der Grundpreis: 1490 Cent sind 14,90 Euro. Teilst du durch 100.0 (mit Komma)?");
    }

    @Test
    @DisplayName("Zwei Halte, ohne Platz: 17,40 Euro")
    void zweiHalte() {
        assertEquals(17.40, Fares.price(fahrt(2), buchung(false)), 0.001,
                "1490 + 2 * 125 = 1740 Cent sind 17,40 Euro. Rechnest du j.stopCount() * CENTS_PER_STOP dazu und teilst durch 100.0 (mit Komma)?");
    }

    @Test
    @DisplayName("Ein Halt, ohne Platz: 16,15 Euro")
    void einHalt() {
        assertEquals(16.15, Fares.price(fahrt(1), buchung(false)), 0.001,
                "1490 + 125 = 1615 Cent sind 16,15 Euro. Mit / 100 ohne Komma schneidet Java die Cent ab (Kapitel 14).");
    }

    @Test
    @DisplayName("Mit Platz: Aufpreis 4,50 Euro")
    void mitPlatz() {
        assertEquals(19.40, Fares.price(fahrt(0), buchung(true)), 0.001,
                "1490 + 450 = 1940 Cent sind 19,40 Euro. Rechnest du SEAT_CENTS dazu, wenn b.hasSeat() wahr ist?");
        assertEquals(23.15, Fares.price(fahrt(3), buchung(true)), 0.001,
                "1490 + 3 * 125 + 450 = 2315 Cent sind 23,15 Euro.");
    }
}
