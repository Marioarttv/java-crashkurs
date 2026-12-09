package de.phl.crashkurs.k28;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

/**
 * Prüft Aufgabe 1: die Klasse Row nach dem Klassendiagramm „Saal, Reihe, Platz“.
 * Die Attribute sucht der Test über ihren Namen, damit das Projekt auch ohne sie kompiliert.
 */
@DisplayName("Kapitel 28, Aufgabe 1: Row aus dem Diagramm")
class RowTest {

    private static Field attribut(String name, String zeile) {
        try {
            return Row.class.getDeclaredField(name);
        } catch (NoSuchFieldException e) {
            return fail("Row braucht das Attribut " + name + " aus dem Diagramm. In Java heißt die Zeile: " + zeile);
        }
    }

    private static List<Integer> nummern(Row row) {
        return row.getSeats().stream().map(Seat::getNumber).toList();
    }

    @Test
    @DisplayName("Konstante MAX_SEATS: unterstrichen und {readOnly}, also private static final int = 30")
    void konstante() throws IllegalAccessException {
        Field f = attribut("MAX_SEATS", "private static final int MAX_SEATS = 30;");
        int m = f.getModifiers();
        assertEquals(int.class, f.getType(), "MAX_SEATS hat im Diagramm den Typ int.");
        assertTrue(Modifier.isPrivate(m), "Vor MAX_SEATS steht im Diagramm ein Minus: private.");
        assertTrue(Modifier.isStatic(m), "MAX_SEATS ist im Diagramm unterstrichen: Die Konstante gehört der Klasse, also static.");
        assertTrue(Modifier.isFinal(m), "Hinter MAX_SEATS steht im Diagramm {readOnly}: nur lesbar, in Java final.");
        f.setAccessible(true);
        assertEquals(30, f.getInt(null), "MAX_SEATS hat im Diagramm den Wert 30.");
    }

    @Test
    @DisplayName("Attribut number: private int")
    void nummer() {
        Field f = attribut("number", "private int number;");
        assertEquals(int.class, f.getType(), "number hat im Diagramm den Typ int.");
        assertTrue(Modifier.isPrivate(f.getModifiers()), "Vor number steht im Diagramm ein Minus: private.");
        assertFalse(Modifier.isStatic(f.getModifiers()), "number ist nicht unterstrichen: Jede Reihe hat ihre eigene Nummer, also kein static.");
    }

    @Test
    @DisplayName("Attribut seats aus der Komposition: private, eine Liste wegen {ordered}")
    void plaetzeAttribut() {
        Field f = attribut("seats", "private List<Seat> seats = new ArrayList<>();");
        assertTrue(List.class.isAssignableFrom(f.getType()),
                "seats steht an der Linie zu Seat mit {ordered}: in fester Reihenfolge, also eine List<Seat>. Jetzt hat es den Typ " + f.getType().getSimpleName() + ".");
        assertTrue(Modifier.isPrivate(f.getModifiers()), "Die Rolle heißt - seats: Das Minus heißt private.");
        assertFalse(Modifier.isStatic(f.getModifiers()), "seats ist kein static: Jede Reihe hat ihre eigenen Plätze.");
    }

    @Test
    @DisplayName("Der Konstruktor setzt die Nummer der Reihe")
    void nummerGesetzt() {
        assertEquals(3, new Row(3, 4).getNumber(), "new Row(3, 4).getNumber() muss 3 liefern. Setzt der Konstruktor das Attribut number, und gibt getNumber() es zurück?");
        assertEquals(12, new Row(12, 1).getNumber(), "new Row(12, 1).getNumber() muss 12 liefern.");
    }

    @Test
    @DisplayName("Der Konstruktor erzeugt die Plätze 1, 2, 3 … in dieser Reihenfolge")
    void plaetzeErzeugt() {
        assertEquals(List.of(1, 2, 3, 4), nummern(new Row(3, 4)),
                "new Row(3, 4) braucht vier Plätze mit den Nummern 1, 2, 3, 4, in dieser Reihenfolge. Zählt deine Schleife von 1 bis seatCount (einschließlich)?");
        assertEquals(List.of(1), nummern(new Row(1, 1)), "new Row(1, 1) hat genau einen Platz, Nummer 1.");
        for (Seat s : new Row(2, 3).getSeats()) {
            assertFalse(s.isBooked(), "Ein neuer Platz ist frei.");
        }
    }

    @Test
    @DisplayName("Grenzen: 1 und 30 Plätze sind erlaubt")
    void grenzenErlaubt() {
        assertEquals(30, new Row(1, 30).getSeats().size(), "new Row(1, 30) ist erlaubt (30 ist MAX_SEATS) und hat 30 Plätze. Prüfst du mit > statt >=?");
        assertEquals(1, new Row(1, 1).getSeats().size(), "new Row(1, 1) ist erlaubt und hat einen Platz.");
    }

    @Test
    @DisplayName("0 oder 31 Plätze: IllegalArgumentException")
    void ungueltig() {
        assertThrows(IllegalArgumentException.class, () -> new Row(1, 0),
                "new Row(1, 0) muss eine IllegalArgumentException werfen: Eine Reihe hat mindestens einen Platz.");
        assertThrows(IllegalArgumentException.class, () -> new Row(1, 31),
                "new Row(1, 31) muss eine IllegalArgumentException werfen: mehr als MAX_SEATS (30).");
        assertThrows(IllegalArgumentException.class, () -> new Row(1, -2),
                "new Row(1, -2) muss eine IllegalArgumentException werfen.");
    }

    @Test
    @DisplayName("Komposition: Die Reihe gibt eine Kopie ihrer Liste heraus")
    void kopie() {
        Row row = new Row(5, 4);
        row.getSeats().clear();
        assertEquals(4, row.getSeats().size(),
                "Wer die Liste aus getSeats() leert, darf die Reihe nicht ändern. Gib eine Kopie zurück: return new ArrayList<>(seats); (Kapitel 21)");
        Row other = new Row(6, 4);
        assertTrue(row.getSeats().get(0) != other.getSeats().get(0), "Jede Reihe erzeugt ihre eigenen Plätze. Zwei Reihen teilen sich keinen Platz.");
    }
}
