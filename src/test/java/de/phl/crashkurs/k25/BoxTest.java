package de.phl.crashkurs.k25;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Prüft Box mit zwei Typen: Box<String> und Box<Integer>.
 */
@DisplayName("Kapitel 25, Aufgabe 1: Box<T>")
class BoxTest {

    @Test
    @DisplayName("Mit Box<String>: pack, dann unpack liefert dasselbe Ding")
    void text() {
        Box<String> dishes = new Box<>();
        dishes.pack("Teller");
        String thing = dishes.unpack();
        assertEquals("Teller", thing, "Erst pack(\"Teller\"), dann unpack(): Heraus muss \"Teller\" kommen. Speicherst du thing in pack im Attribut item?");
    }

    @Test
    @DisplayName("Mit Box<Integer>: pack, dann unpack liefert dieselbe Zahl")
    void zahl() {
        Box<Integer> meter = new Box<>();
        meter.pack(4711);
        int stand = meter.unpack();
        assertEquals(4711, stand, "Erst pack(4711), dann unpack(): Heraus muss 4711 kommen.");
    }

    @Test
    @DisplayName("isEmpty: neu leer, nach pack voll, nach unpack wieder leer")
    void leerUndVoll() {
        Box<String> b = new Box<>();
        assertTrue(b.isEmpty(), "Eine neue Kiste ist leer: isEmpty() muss true liefern. Leer heißt: item ist null.");
        b.pack("Lampe");
        assertFalse(b.isEmpty(), "Nach pack(\"Lampe\") ist die Kiste voll: isEmpty() muss false liefern.");
        b.unpack();
        assertTrue(b.isEmpty(), "Nach unpack() ist die Kiste wieder leer. Setzt unpack das Attribut item wieder auf null?");
    }

    @Test
    @DisplayName("unpack auf leerer Kiste wirft NoSuchElementException")
    void leerAuspacken() {
        Box<String> b = new Box<>();
        b.pack("Buch");
        b.unpack();
        NoSuchElementException e = assertThrows(NoSuchElementException.class, b::unpack,
                "Die Kiste ist leer, unpack() muss eine NoSuchElementException werfen. Prüf am Anfang von unpack, ob item null ist.");
        assertEquals("Die Kiste ist leer", e.getMessage(), "Der Text der Exception stimmt noch nicht. Schreib ihn genau so wie in der Aufgabe.");
        Box<Integer> neu = new Box<>();
        assertThrows(NoSuchElementException.class, neu::unpack, "Auch eine neue, leere Box<Integer> wirft bei unpack() eine NoSuchElementException.");
    }

    @Test
    @DisplayName("pack auf voller Kiste wirft IllegalStateException, das alte Ding bleibt")
    void vollPacken() {
        Box<String> b = new Box<>();
        b.pack("Teller");
        IllegalStateException e = assertThrows(IllegalStateException.class, () -> b.pack("Tasse"),
                "In der Kiste liegt schon ein Ding. pack muss dann eine IllegalStateException werfen. Prüf am Anfang von pack, ob item schon gesetzt ist.");
        assertEquals("Die Kiste ist schon voll", e.getMessage(), "Der Text der Exception stimmt noch nicht. Schreib ihn genau so wie in der Aufgabe.");
        assertEquals("Teller", b.unpack(), "Nach dem misslungenen pack(\"Tasse\") muss immer noch \"Teller\" in der Kiste liegen. Wirf die Exception, bevor du item änderst.");
    }
}
