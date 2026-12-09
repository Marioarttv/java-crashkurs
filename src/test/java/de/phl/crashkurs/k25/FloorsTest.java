package de.phl.crashkurs.k25;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

/**
 * Prüft Floors und DownIterator: for-each von oben bis 0, next() am Ende, zwei Schleifen über dasselbe Objekt.
 * Läuft eine Schleife endlos (etwa weil next() nicht herunterzählt), bricht der Test nach 20 Stockwerken ab.
 */
@DisplayName("Kapitel 25, Aufgabe 3: Floors und DownIterator")
@Timeout(10)
class FloorsTest {

    private static List<Integer> ablaufen(Floors floors) {
        assertNotNull(floors.iterator(), "iterator() darf nicht null zurückgeben. Gib einen neuen DownIterator zurück: return new DownIterator(top);");
        List<Integer> l = new ArrayList<>();
        for (int floor : floors) {
            l.add(floor);
            if (l.size() > 20) {
                fail("Die Schleife hört nicht auf: schon 20 Stockwerke, zuletzt " + l.subList(15, 21)
                        + ". Zählt next() current herunter, und liefert hasNext() false, sobald current unter 0 liegt?");
            }
        }
        return l;
    }

    @Test
    @DisplayName("for-each über Floors(3) liefert 3, 2, 1, 0")
    void vonObenNachUnten() {
        assertEquals(List.of(3, 2, 1, 0), ablaufen(new Floors(3)), "Von oben nach unten, das Erdgeschoss 0 zählt mit.");
        assertEquals(List.of(1, 0), ablaufen(new Floors(1)), "Floors(1) liefert 1 und 0.");
    }

    @Test
    @DisplayName("for-each über Floors(0) liefert nur das Erdgeschoss")
    void nurErdgeschoss() {
        assertEquals(List.of(0), ablaufen(new Floors(0)), "Ein Haus ohne Stockwerke darüber: nur 0. Liefert hasNext() bei current 0 noch true (>=)?");
    }

    @Test
    @DisplayName("next() nach dem Erdgeschoss wirft NoSuchElementException")
    void amEnde() {
        Iterator<Integer> it = new Floors(1).iterator();
        assertNotNull(it, "iterator() darf nicht null zurückgeben. Gib einen neuen DownIterator zurück: return new DownIterator(top);");
        assertTrue(it.hasNext(), "Am Anfang gibt es ein Stockwerk: hasNext() muss true liefern.");
        assertEquals(1, it.next(), "Das erste Stockwerk von Floors(1) ist 1.");
        assertEquals(0, it.next(), "Danach kommt das Erdgeschoss 0.");
        assertFalse(it.hasNext(), "Nach dem Erdgeschoss gibt es nichts mehr: hasNext() muss false liefern.");
        NoSuchElementException e = assertThrows(NoSuchElementException.class, it::next,
                "next() nach dem Erdgeschoss muss eine NoSuchElementException werfen. Prüf am Anfang von next(), ob current unter 0 liegt.");
        assertEquals("Unten angekommen", e.getMessage(), "Der Text der Exception stimmt noch nicht. Schreib ihn genau so wie in der Aufgabe.");
    }

    @Test
    @DisplayName("Zwei Schleifen über dasselbe Floors-Objekt liefern beide alle Stockwerke")
    void zweiMal() {
        Floors floors = new Floors(2);
        assertEquals(List.of(2, 1, 0), ablaufen(floors), "Erste Schleife über Floors(2): 2, 1, 0.");
        assertEquals(List.of(2, 1, 0), ablaufen(floors), "Zweite Schleife über dasselbe Objekt: wieder 2, 1, 0. "
                + "Jede Schleife braucht ihren eigenen Iterator: iterator() muss jedes Mal einen neuen DownIterator anlegen.");
    }
}
