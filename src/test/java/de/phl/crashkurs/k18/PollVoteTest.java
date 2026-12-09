package de.phl.crashkurs.k18;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

@DisplayName("Kapitel 18, Aufgabe 2: Poll.vote und votesFor")
class PollVoteTest {

    /** Ruft vote auf und meldet eine Exception auf Deutsch. */
    private static void stimme(Poll poll, String idea) {
        try {
            poll.vote(idea);
        } catch (NullPointerException e) {
            fail("vote(\"" + idea + "\") bricht mit einer NullPointerException ab. get liefert null, wenn die Idee noch kein Schlüssel ist. "
                    + "Frag zuerst mit containsKey, ob die Idee schon in der Map steht.");
        }
    }

    /** Ruft votesFor auf und meldet eine Exception auf Deutsch. */
    private static int stimmen(Poll poll, String idea) {
        try {
            return poll.votesFor(idea);
        } catch (NullPointerException e) {
            return fail("votesFor(\"" + idea + "\") bricht mit einer NullPointerException ab. Für eine Idee ohne Stimme liefert get null, und null ist keine Zahl. "
                    + "Frag zuerst mit containsKey, ob die Idee in der Map steht, und gib sonst 0 zurück.");
        }
    }

    @Test
    @DisplayName("Eine Stimme für eine Idee")
    void eineStimme() {
        Poll poll = new Poll();
        stimme(poll, "Grillen");
        assertEquals(1, stimmen(poll, "Grillen"), "Nach einem vote(\"Grillen\") muss votesFor(\"Grillen\") 1 liefern. Legt vote die Idee mit put und dem Wert 1 an?");
    }

    @Test
    @DisplayName("Mehrere Stimmen für dieselbe Idee werden zusammengezählt")
    void mehrereStimmen() {
        Poll poll = new Poll();
        stimme(poll, "Kino");
        stimme(poll, "Kino");
        stimme(poll, "Kino");
        assertEquals(3, stimmen(poll, "Kino"), "Nach drei vote(\"Kino\") muss votesFor(\"Kino\") 3 liefern. "
                + "Steht die Idee schon in der Map, muss vote den alten Wert plus 1 eintragen, nicht wieder 1.");
    }

    @Test
    @DisplayName("Stimmen für verschiedene Ideen zählen getrennt")
    void getrennt() {
        Poll poll = new Poll();
        stimme(poll, "Kino");
        stimme(poll, "Grillen");
        stimme(poll, "Kino");
        stimme(poll, "Quiz");
        stimme(poll, "Kino");
        assertEquals(3, stimmen(poll, "Kino"), "Kino hat 3 Stimmen bekommen.");
        assertEquals(1, stimmen(poll, "Grillen"), "Grillen hat 1 Stimme bekommen.");
        assertEquals(1, stimmen(poll, "Quiz"), "Quiz hat 1 Stimme bekommen.");
    }

    @Test
    @DisplayName("Eine Idee ohne Stimme hat 0 Stimmen")
    void unbekannt() {
        Poll poll = new Poll();
        stimme(poll, "Grillen");
        stimme(poll, "Grillen");
        assertEquals(2, stimmen(poll, "Grillen"), "Grillen hat 2 Stimmen bekommen.");
        assertEquals(0, stimmen(poll, "Karaoke"), "Für Karaoke hat niemand gestimmt. votesFor(\"Karaoke\") muss 0 liefern.");
    }
}
