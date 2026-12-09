package de.phl.crashkurs.k19;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

@DisplayName("Kapitel 19, Aufgabe 2: Türen und Elevator.goTo bei offener Tür")
class DoorsTest {

    @Test
    @DisplayName("Ein neuer Aufzug hat die Tür zu")
    void neu() {
        Elevator lift = new Elevator(-2, 8);
        assertFalse(lift.isOpen(), "Ein neuer Aufzug hat die Tür zu. isOpen() muss false liefern. Gibt isOpen das Attribut open zurück?");
    }

    @Test
    @DisplayName("openDoors öffnet, closeDoors schließt, auch zweimal hintereinander")
    void tuer() {
        Elevator lift = new Elevator(-2, 8);
        lift.openDoors();
        assertTrue(lift.isOpen(), "Nach openDoors() muss isOpen() true liefern.");
        lift.openDoors();
        assertTrue(lift.isOpen(), "Eine offene Tür noch einmal öffnen ist erlaubt. Sie bleibt offen.");
        lift.closeDoors();
        assertFalse(lift.isOpen(), "Nach closeDoors() muss isOpen() false liefern.");
        lift.closeDoors();
        assertFalse(lift.isOpen(), "Eine geschlossene Tür noch einmal schließen ist erlaubt. Sie bleibt zu.");
    }

    @Test
    @DisplayName("goTo bei offener Tür: IllegalStateException, nichts ändert sich")
    void offen() {
        Elevator lift = new Elevator(-2, 8);
        lift.goTo(2);
        lift.openDoors();
        if (!lift.isOpen()) {
            fail("Nach openDoors() muss die Tür offen sein. Löse zuerst den Teil mit openDoors und isOpen.");
        }
        IllegalStateException e = assertThrows(IllegalStateException.class, () -> lift.goTo(5),
                "Die Tür ist offen. goTo(5) muss eine IllegalStateException werfen. Prüfst du in goTo, ob open wahr ist?");
        assertEquals("Die Tür ist offen", e.getMessage(), "Der Text der IllegalStateException stimmt noch nicht. Schreib ihn genau wie in der Aufgabe.");
        assertEquals(2, lift.getFloor(), "Nach der Exception muss der Aufzug in Stockwerk 2 bleiben. Prüf zuerst und ändere erst danach.");
        assertTrue(lift.isOpen(), "Nach der Exception muss die Tür offen bleiben. goTo schließt sie nicht selbst.");
    }

    @Test
    @DisplayName("Erst das Argument, dann die Tür: falsches Stockwerk bei offener Tür gibt IllegalArgumentException")
    void reihenfolge() {
        Elevator lift = new Elevator(-2, 8);
        lift.openDoors();
        if (!lift.isOpen()) {
            fail("Nach openDoors() muss die Tür offen sein. Löse zuerst den Teil mit openDoors und isOpen.");
        }
        assertThrows(IllegalArgumentException.class, () -> lift.goTo(99),
                "Stockwerk 99 gibt es nicht, und die Tür ist offen. Laut Javadoc prüft goTo zuerst das Argument, dann die Tür. "
                        + "Also muss eine IllegalArgumentException kommen. Steht deine Prüfung der Tür vor der Prüfung des Stockwerks?");
        assertEquals(0, lift.getFloor(), "Nach der Exception muss der Aufzug im Erdgeschoss bleiben.");
    }

    @Test
    @DisplayName("Tür zu: Der Aufzug fährt wieder, auch zum aktuellen Stockwerk")
    void wiederZu() {
        Elevator lift = new Elevator(-2, 8);
        lift.openDoors();
        lift.closeDoors();
        lift.goTo(6);
        assertEquals(6, lift.getFloor(), "Die Tür ist wieder zu. goTo(6) muss fahren.");
        lift.goTo(6);
        assertEquals(6, lift.getFloor(), "goTo zum Stockwerk, in dem der Aufzug schon steht, ist erlaubt.");
        lift.openDoors();
        assertThrows(IllegalStateException.class, () -> lift.goTo(6),
                "Auch zum aktuellen Stockwerk fährt der Aufzug nicht bei offener Tür. Die Regel hat keine Ausnahme.");
    }
}
