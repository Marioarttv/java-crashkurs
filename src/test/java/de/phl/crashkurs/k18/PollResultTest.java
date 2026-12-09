package de.phl.crashkurs.k18;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

@DisplayName("Kapitel 18, Aufgabe 3: Poll.ideasWithAtLeast")
class PollResultTest {

    /** Baut eine Abstimmung: jede Idee so oft, wie die Zahl dahinter sagt. Dafür müssen vote und votesFor aus Aufgabe 2 stimmen. */
    private static Poll abstimmung(Object... ideeUndStimmen) {
        Poll poll = new Poll();
        for (int i = 0; i < ideeUndStimmen.length; i += 2) {
            String idee = (String) ideeUndStimmen[i];
            int n = (Integer) ideeUndStimmen[i + 1];
            for (int k = 0; k < n; k++) {
                try {
                    poll.vote(idee);
                } catch (RuntimeException e) {
                    fail("Löse zuerst Aufgabe 2: vote(\"" + idee + "\") bricht ab mit " + e);
                }
            }
        }
        for (int i = 0; i < ideeUndStimmen.length; i += 2) {
            String idee = (String) ideeUndStimmen[i];
            int n = (Integer) ideeUndStimmen[i + 1];
            int ist;
            try {
                ist = poll.votesFor(idee);
            } catch (RuntimeException e) {
                ist = -1;
            }
            if (ist != n) {
                fail("Löse zuerst Aufgabe 2: Nach " + n + " Stimmen für " + idee + " liefert votesFor " + ist + ". ideasWithAtLeast braucht ein vote, das richtig zählt.");
            }
        }
        return poll;
    }

    /** Ruft ideasWithAtLeast auf und gibt die Ideen in der Reihenfolge zurück, in der die Menge sie liefert. */
    private static List<String> ergebnis(Poll poll, int votes) {
        Set<String> result;
        try {
            result = poll.ideasWithAtLeast(votes);
        } catch (NullPointerException e) {
            return fail("ideasWithAtLeast bricht mit einer NullPointerException ab: " + e.getMessage());
        }
        if (result == null) {
            return fail("ideasWithAtLeast gibt null zurück. Leg ein neues TreeSet an, füll es und gib es zurück.");
        }
        return new ArrayList<>(result);
    }

    @Test
    @DisplayName("Alphabetisch sortiert, Grenze zählt mit")
    void sortiertMitGrenze() {
        Poll poll = abstimmung("Grillen", 4, "Kino", 2, "Flohmarkt", 3, "Karaoke", 2, "Quiz", 1);
        assertEquals(List.of("Flohmarkt", "Grillen", "Karaoke", "Kino"), ergebnis(poll, 2),
                "Mindestens 2 Stimmen haben Flohmarkt, Grillen, Karaoke und Kino, alphabetisch in dieser Reihenfolge. "
                        + "2 zählt mit (>=, nicht >). Stimmt nur die Reihenfolge nicht? Dann nimmst du ein HashSet statt eines TreeSet.");
    }

    @Test
    @DisplayName("Andere Ideen, andere Grenze: wieder alphabetisch")
    void sortiertZweiteProbe() {
        Poll poll = abstimmung("Quiz", 5, "Kino", 6, "Grillen", 5, "Flohmarkt", 1);
        assertEquals(List.of("Grillen", "Kino", "Quiz"), ergebnis(poll, 5),
                "Mindestens 5 Stimmen haben Grillen, Kino und Quiz, alphabetisch in dieser Reihenfolge. Nimmst du ein TreeSet, und zählt die Grenze 5 mit?");
    }

    @Test
    @DisplayName("Grenze genau getroffen: Die Idee ist dabei")
    void grenze() {
        Poll poll = abstimmung("Grillen", 3, "Kino", 4);
        assertEquals(List.of("Grillen", "Kino"), ergebnis(poll, 3),
                "Grillen hat genau 3 Stimmen. Bei ideasWithAtLeast(3) ist es dabei, denn „mindestens 3“ heißt >= 3.");
    }

    @Test
    @DisplayName("Keine Idee erreicht die Grenze: leere Menge")
    void leer() {
        Poll poll = abstimmung("Grillen", 3, "Kino", 1);
        assertEquals(List.of("Grillen"), ergebnis(poll, 2), "Bei ideasWithAtLeast(2) ist nur Grillen dabei.");
        assertEquals(List.of(), ergebnis(poll, 4), "Keine Idee hat 4 Stimmen. ideasWithAtLeast(4) muss eine leere Menge zurückgeben.");
    }

    @Test
    @DisplayName("Die Stimmen bleiben unverändert")
    void nichtsVeraendert() {
        Poll poll = abstimmung("Grillen", 3, "Kino", 1, "Quiz", 2);
        assertEquals(List.of("Grillen", "Quiz"), ergebnis(poll, 2), "Bei ideasWithAtLeast(2) sind Grillen und Quiz dabei.");
        assertEquals(1, poll.votesFor("Kino"), "ideasWithAtLeast darf nichts an den Stimmen ändern. Kino muss weiter 1 Stimme haben.");
        assertEquals(3, poll.votesFor("Grillen"), "ideasWithAtLeast darf nichts an den Stimmen ändern. Grillen muss weiter 3 Stimmen haben.");
    }
}
