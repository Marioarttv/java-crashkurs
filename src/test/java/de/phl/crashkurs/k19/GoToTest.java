package de.phl.crashkurs.k19;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.fail;

@DisplayName("Kapitel 19, Aufgabe 1: Elevator.goTo prüft das Stockwerk")
class GoToTest {

    /** Fährt zu einem erlaubten Stockwerk und meldet eine Exception auf Deutsch. */
    private static void fahre(Elevator lift, int floor) {
        try {
            lift.goTo(floor);
        } catch (IllegalArgumentException e) {
            fail("goTo(" + floor + ") wirft eine IllegalArgumentException, obwohl das Stockwerk erlaubt ist. "
                    + "Das unterste und das oberste Stockwerk zählen mit: Prüf mit floor < lowest und floor > highest, nicht mit <= und >=.");
        }
    }

    @Test
    @DisplayName("Ein erlaubtes Stockwerk: Der Aufzug fährt hin")
    void erlaubt() {
        Elevator lift = new Elevator(-2, 8);
        fahre(lift, 5);
        assertEquals(5, lift.getFloor(), "Nach goTo(5) muss getFloor() 5 liefern. Setzt goTo das Attribut floor (this.floor = floor)?");
        fahre(lift, -1);
        assertEquals(-1, lift.getFloor(), "Nach goTo(-1) muss getFloor() -1 liefern. Auch Stockwerke unter dem Erdgeschoss sind erlaubt.");
    }

    @Test
    @DisplayName("Unterstes und oberstes Stockwerk zählen mit")
    void grenzen() {
        Elevator lift = new Elevator(-2, 8);
        fahre(lift, 8);
        assertEquals(8, lift.getFloor(), "8 ist das oberste Stockwerk und erlaubt. Prüfst du mit floor > highest (nicht >=)?");
        fahre(lift, -2);
        assertEquals(-2, lift.getFloor(), "-2 ist das unterste Stockwerk und erlaubt. Prüfst du mit floor < lowest (nicht <=)?");
    }

    @Test
    @DisplayName("Zu hoch: IllegalArgumentException mit dem richtigen Text, der Aufzug bleibt stehen")
    void zuHoch() {
        Elevator lift = new Elevator(-2, 8);
        fahre(lift, 3);
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> lift.goTo(9),
                "goTo(9) muss eine IllegalArgumentException werfen: Das oberste Stockwerk ist 8. Prüfst du ganz am Anfang, ob floor größer als highest ist?");
        assertEquals("Stockwerk 9 liegt nicht zwischen -2 und 8", e.getMessage(), "Der Text der Exception stimmt noch nicht. Bau ihn aus floor, lowest und highest zusammen, genau wie in der Aufgabe.");
        assertEquals(3, lift.getFloor(), "Nach der Exception muss der Aufzug in Stockwerk 3 bleiben. Prüf zuerst und ändere erst danach.");
    }

    @Test
    @DisplayName("Zu tief: IllegalArgumentException, der Aufzug bleibt stehen")
    void zuTief() {
        Elevator lift = new Elevator(-2, 8);
        fahre(lift, 4);
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> lift.goTo(-3),
                "goTo(-3) muss eine IllegalArgumentException werfen: Das unterste Stockwerk ist -2. Prüfst du auch, ob floor kleiner als lowest ist?");
        assertEquals("Stockwerk -3 liegt nicht zwischen -2 und 8", e.getMessage(), "Der Text der Exception stimmt noch nicht.");
        assertEquals(4, lift.getFloor(), "Nach der Exception muss der Aufzug in Stockwerk 4 bleiben. Prüf zuerst und ändere erst danach.");
    }

    @Test
    @DisplayName("Ein anderes Haus: Die Grenzen kommen aus den Attributen")
    void anderesHaus() {
        Elevator lift = new Elevator(0, 3);
        fahre(lift, 3);
        assertEquals(3, lift.getFloor(), "In einem Haus von 0 bis 3 ist Stockwerk 3 erlaubt.");
        assertThrows(IllegalArgumentException.class, () -> lift.goTo(4),
                "In einem Haus von 0 bis 3 gibt es Stockwerk 4 nicht. Vergleichst du mit den Attributen lowest und highest statt mit festen Zahlen?");
        assertThrows(IllegalArgumentException.class, () -> lift.goTo(-1),
                "In einem Haus von 0 bis 3 gibt es Stockwerk -1 nicht.");
        assertEquals(3, lift.getFloor(), "Nach den Exceptions muss der Aufzug in Stockwerk 3 bleiben.");
    }
}
