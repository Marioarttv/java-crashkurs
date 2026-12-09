package de.phl.crashkurs.k25;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Prüft Moving.countFull mit einer gemischten Liste (List<Box<?>>) und Moving.firstFull mit List<Box<String>>.
 */
@DisplayName("Kapitel 25, Aufgabe 2: Moving.countFull und Moving.firstFull")
class MovingTest {

    private static <T> Box<T> voll(T thing) {
        Box<T> b = new Box<>();
        b.pack(thing);
        return b;
    }

    @Test
    @DisplayName("countFull zählt die vollen Kisten in einer gemischten Liste")
    void zaehlen() {
        List<Box<?>> truck = new ArrayList<>();
        truck.add(voll("Teller"));
        truck.add(new Box<String>());
        truck.add(voll(4711));
        truck.add(voll("Lampe"));
        truck.add(new Box<Integer>());
        assertEquals(3, Moving.countFull(truck), "Im Wagen stehen 5 Kisten, 3 davon sind voll (Teller, 4711, Lampe). Zählst du nur die Kisten, bei denen isEmpty() false liefert?");
        List<Box<?>> leer = new ArrayList<>();
        leer.add(new Box<String>());
        assertEquals(0, Moving.countFull(leer), "Eine Liste mit nur einer leeren Kiste: 0 volle Kisten.");
        assertEquals(0, Moving.countFull(new ArrayList<>()), "Eine leere Liste: 0 volle Kisten.");
    }

    @Test
    @DisplayName("firstFull liefert die erste volle Kiste, ohne sie auszupacken")
    void erste() {
        Box<String> leer = new Box<>(), lampe = voll("Lampe"), buch = voll("Buch");
        List<Box<String>> boxes = new ArrayList<>();
        boxes.add(leer);
        boxes.add(lampe);
        boxes.add(buch);
        Box<String> b = Moving.firstFull(boxes);
        assertNotNull(b, "firstFull darf nicht null zurückgeben. Gib die erste Kiste zurück, bei der isEmpty() false liefert.");
        assertSame(lampe, b, "Leer, Lampe, Buch: Die erste volle Kiste ist die mit der Lampe.");
        assertFalse(lampe.isEmpty(), "firstFull darf die Kiste nicht auspacken. Ruf darin nicht unpack() auf, frag nur isEmpty().");
        String thing = Moving.firstFull(boxes).unpack();
        assertEquals("Lampe", thing, "Dank <T> ist das Ergebnis eine Box<String>, und unpack() liefert ohne Cast einen String.");
        assertSame(buch, Moving.firstFull(boxes), "Jetzt ist die Lampe ausgepackt. Leer, leer, Buch: Die erste volle Kiste ist die mit dem Buch.");
    }

    @Test
    @DisplayName("firstFull ohne volle Kiste wirft NoSuchElementException")
    void keine() {
        List<Box<String>> boxes = new ArrayList<>();
        boxes.add(voll("Kissen"));
        assertNotNull(Moving.firstFull(boxes), "Eine Liste mit einer vollen Kiste: firstFull muss diese Kiste liefern, nicht null.");
        boxes.get(0).unpack();
        NoSuchElementException e = assertThrows(NoSuchElementException.class, () -> Moving.firstFull(boxes),
                "Keine Kiste ist voll. Dann muss firstFull eine NoSuchElementException werfen, statt null zurückzugeben.");
        assertEquals("Keine volle Kiste", e.getMessage(), "Der Text der Exception stimmt noch nicht. Schreib ihn genau so wie in der Aufgabe.");
        assertThrows(NoSuchElementException.class, () -> Moving.firstFull(new ArrayList<Box<String>>()), "Auch bei einer leeren Liste wirft firstFull.");
    }
}
