package de.phl.crashkurs.k18;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Kapitel 18, Aufgabe 1: Poll.register")
class PollRegisterTest {

    @Test
    @DisplayName("Eine neue Person: true, beim zweiten Mal: false")
    void nurEinmal() {
        Poll poll = new Poll();
        assertTrue(poll.register("Mia"), "Mia hat sich noch nicht angemeldet. register(\"Mia\") muss true zurückgeben. Gibst du zurück, was voters.add(name) liefert?");
        assertFalse(poll.register("Mia"), "Mia ist schon angemeldet. Das zweite register(\"Mia\") muss false zurückgeben.");
    }

    @Test
    @DisplayName("Jede Person zählt nur einmal")
    void anzahl() {
        Poll poll = new Poll();
        poll.register("Mia");
        poll.register("Jonas");
        poll.register("Mia");
        poll.register("Lea");
        assertEquals(3, poll.voterCount(), "Angemeldet haben sich Mia, Jonas, Mia und Lea. Mia zählt nur einmal, also müssen es 3 Personen sein. Trägt register den Namen in die Menge voters ein?");
    }

    @Test
    @DisplayName("Andere Namen sind weiter neu")
    void andereNamen() {
        Poll poll = new Poll();
        poll.register("Mia");
        assertTrue(poll.register("Ben"), "Ben ist neu, auch wenn Mia schon angemeldet ist. register(\"Ben\") muss true zurückgeben.");
        assertFalse(poll.register("Ben"), "Jetzt ist Ben angemeldet. Das zweite register(\"Ben\") muss false zurückgeben.");
        assertEquals(2, poll.voterCount(), "Angemeldet sind Mia und Ben, also 2 Personen.");
    }
}
