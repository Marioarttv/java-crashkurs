package de.phl.crashkurs.k17;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

@DisplayName("Kapitel 17, Aufgabe 2: UndoHistory.change und undo")
class UndoHistoryTest {

    private static final String GRUND = "A4 schwarz-weiß";

    /** Ruft undo auf und meldet eine Exception auf Deutsch. */
    private static String zurueck(UndoHistory history) {
        try {
            return history.undo();
        } catch (NoSuchElementException e) {
            return fail("undo bricht mit einer NoSuchElementException ab. Das passiert, wenn du pop() auf einem leeren Stapel aufrufst. "
                    + "Frag vorher mit isEmpty(), ob überhaupt etwas auf dem Stapel liegt.");
        }
    }

    @Test
    @DisplayName("change stellt die neue Einstellung ein")
    void neueEinstellung() {
        UndoHistory history = new UndoHistory();
        history.change("A3 schwarz-weiß");
        assertEquals("A3 schwarz-weiß", history.getCurrent(), "Nach change(\"A3 schwarz-weiß\") muss getCurrent() \"A3 schwarz-weiß\" liefern. Setzt change das Attribut current?");
        history.change("A3 farbig");
        assertEquals("A3 farbig", history.getCurrent(), "Nach change(\"A3 farbig\") muss getCurrent() \"A3 farbig\" liefern.");
    }

    @Test
    @DisplayName("Ein undo holt die vorige Einstellung zurück")
    void einmalZurueck() {
        UndoHistory history = new UndoHistory();
        history.change("A3 schwarz-weiß");
        assertEquals(GRUND, zurueck(history), "Vor change(\"A3 schwarz-weiß\") galt die Grundeinstellung. undo muss sie zurückgeben. "
                + "Legt change die bisherige Einstellung mit push auf den Stapel, bevor es current ändert?");
        assertEquals(GRUND, history.getCurrent(), "Nach undo muss wieder die Grundeinstellung gelten. Setzt undo das Attribut current auf die Einstellung vom Stapel?");
    }

    @Test
    @DisplayName("Mehrere undo nacheinander: die zuletzt abgelöste Einstellung zuerst (LIFO)")
    void lifo() {
        UndoHistory history = new UndoHistory();
        history.change("A3 schwarz-weiß");
        history.change("A3 farbig");
        history.change("A3 farbig, beidseitig");
        assertEquals("A3 farbig", zurueck(history), "Zuletzt galt \"A3 farbig\", bevor \"A3 farbig, beidseitig\" kam. Das erste undo muss \"A3 farbig\" liefern. "
                + "Kommt etwas anderes? Dann prüf, ob du mit push oben auflegst und mit pop oben wegnimmst, und ob change die bisherige Einstellung auflegt, nicht die neue.");
        assertEquals("A3 farbig", history.getCurrent(), "Nach dem ersten undo muss \"A3 farbig\" gelten.");
        assertEquals("A3 schwarz-weiß", zurueck(history), "Das zweite undo muss \"A3 schwarz-weiß\" liefern. Kommt dasselbe wie beim ersten Mal? Dann schaut undo nur (peek), statt wegzunehmen (pop).");
        assertEquals(GRUND, zurueck(history), "Das dritte undo muss die Grundeinstellung liefern.");
        assertEquals(GRUND, history.getCurrent(), "Nach drei undo muss wieder die Grundeinstellung gelten.");
    }

    @Test
    @DisplayName("undo bei leerem Stapel: kein Absturz, die Grundeinstellung bleibt")
    void leererStapel() {
        UndoHistory history = new UndoHistory();
        assertEquals(GRUND, zurueck(history), "Ein neuer Verlauf hat nichts zurückzunehmen. undo muss die Grundeinstellung zurückgeben, nicht null.");
        history.change("A3 farbig");
        zurueck(history);
        assertEquals(GRUND, zurueck(history), "Der Stapel ist leer. undo muss weiter die Grundeinstellung zurückgeben.");
        assertEquals(GRUND, history.getCurrent(), "Bei leerem Stapel ändert undo nichts. Es gilt weiter die Grundeinstellung.");
    }

    @Test
    @DisplayName("Ändern nach einem undo: Der Verlauf geht von dort weiter")
    void aendernNachUndo() {
        UndoHistory history = new UndoHistory();
        history.change("A3 schwarz-weiß");
        history.change("A3 farbig");
        assertEquals("A3 schwarz-weiß", zurueck(history), "Das undo muss \"A3 schwarz-weiß\" liefern.");
        history.change("A5 schwarz-weiß");
        assertEquals("A5 schwarz-weiß", history.getCurrent(), "Nach change(\"A5 schwarz-weiß\") muss diese Einstellung gelten.");
        assertEquals("A3 schwarz-weiß", zurueck(history), "Vor \"A5 schwarz-weiß\" galt \"A3 schwarz-weiß\". undo muss dorthin zurück.");
        assertEquals(GRUND, zurueck(history), "Danach kommt die Grundeinstellung.");
    }
}
