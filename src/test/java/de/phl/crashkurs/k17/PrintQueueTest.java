package de.phl.crashkurs.k17;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

@DisplayName("Kapitel 17, Aufgabe 1: PrintQueue.submit und printNext")
class PrintQueueTest {

    /** Ruft printNext auf und meldet eine Exception auf Deutsch. */
    private static String drucke(PrintQueue queue) {
        try {
            return queue.printNext();
        } catch (NoSuchElementException e) {
            return fail("printNext bricht mit einer NoSuchElementException ab. Das passiert, wenn du remove() oder element() auf einer leeren Schlange aufrufst. "
                    + "Nimm poll(): Es liefert bei leerer Schlange null statt abzubrechen.");
        }
    }

    @Test
    @DisplayName("Drei Aufträge kommen in derselben Reihenfolge heraus (FIFO)")
    void reihenfolge() {
        PrintQueue queue = new PrintQueue();
        queue.submit("hausarbeit.pdf");
        queue.submit("flyer.pdf");
        queue.submit("plakat.pdf");
        assertEquals("hausarbeit.pdf", drucke(queue), "Der erste Auftrag war hausarbeit.pdf. Er muss als Erster gedruckt werden. "
                + "Stellt submit den Auftrag mit offer hinten an, und gibt printNext zurück, was poll liefert?");
        assertEquals("flyer.pdf", drucke(queue), "Als Zweites muss flyer.pdf kommen. Kommt hausarbeit.pdf noch einmal? Dann schaut printNext nur (peek), statt den Auftrag wegzunehmen (poll).");
        assertEquals("plakat.pdf", drucke(queue), "Als Drittes muss plakat.pdf kommen.");
    }

    @Test
    @DisplayName("Mit jedem submit wartet ein Auftrag mehr, mit jedem printNext einer weniger")
    void anzahl() {
        PrintQueue queue = new PrintQueue();
        queue.submit("flyer.pdf");
        queue.submit("plakat.pdf");
        assertEquals(2, queue.waiting(), "Nach zwei Aufrufen von submit müssen zwei Aufträge warten. Stellt submit den Auftrag in die Schlange jobs?");
        drucke(queue);
        assertEquals(1, queue.waiting(), "Nach printNext darf nur noch ein Auftrag warten. printNext muss den vorderen Auftrag aus der Schlange nehmen (poll), nicht nur anschauen (peek).");
    }

    @Test
    @DisplayName("Später gekommene Aufträge stellen sich hinten an")
    void hintenAn() {
        PrintQueue queue = new PrintQueue();
        queue.submit("flyer.pdf");
        queue.submit("plakat.pdf");
        assertEquals("flyer.pdf", drucke(queue), "flyer.pdf kam zuerst und muss zuerst gedruckt werden.");
        queue.submit("lebenslauf.pdf");
        assertEquals("plakat.pdf", drucke(queue), "lebenslauf.pdf kam nach plakat.pdf. Es muss sich hinten anstellen, plakat.pdf ist zuerst dran.");
        assertEquals("lebenslauf.pdf", drucke(queue), "Jetzt ist lebenslauf.pdf dran.");
    }

    @Test
    @DisplayName("Leere Schlange: printNext gibt \"Keine Aufträge\" zurück")
    void leer() {
        PrintQueue queue = new PrintQueue();
        assertEquals("Keine Aufträge", drucke(queue), "Wartet kein Auftrag, muss printNext den Text \"Keine Aufträge\" zurückgeben, nicht null. "
                + "poll() liefert bei leerer Schlange null. Prüf das mit if, oder frag vorher mit isEmpty().");
    }

    @Test
    @DisplayName("Nach dem letzten Auftrag ist die Schlange leer, und printNext meldet das")
    void leerNachDrucken() {
        PrintQueue queue = new PrintQueue();
        queue.submit("flyer.pdf");
        assertEquals("flyer.pdf", drucke(queue), "Der einzige Auftrag flyer.pdf muss gedruckt werden.");
        assertEquals("Keine Aufträge", drucke(queue), "Jetzt wartet kein Auftrag mehr. printNext muss \"Keine Aufträge\" zurückgeben.");
        assertEquals(0, queue.waiting(), "Danach darf kein Auftrag mehr warten.");
    }
}
