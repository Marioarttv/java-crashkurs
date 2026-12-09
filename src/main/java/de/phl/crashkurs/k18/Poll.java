package de.phl.crashkurs.k18;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/**
 * Kapitel 18: die Abstimmung im Sportverein über das Sommerfest.
 * Wer abstimmt, meldet sich zuerst mit seinem Namen an (register). Danach gibt er seine Stimme
 * für eine Idee ab (vote), zum Beispiel "Grillen" oder "Kino".
 * Aufgabe 1 ist register, Aufgabe 2 sind vote und votesFor, Aufgabe 3 ist ideasWithAtLeast.
 * Die Attribute und die Methode voterCount sind fertig und bleiben unverändert.
 */
public class Poll {

    private Set<String> voters = new HashSet<>();
    private Map<String, Integer> votesPerIdea = new HashMap<>();

    /**
     * Gibt zurück, wie viele Personen sich angemeldet haben.
     *
     * @return die Zahl der angemeldeten Personen
     */
    public int voterCount() {
        return voters.size();
    }

    /**
     * Kapitel 18, Aufgabe 1: Meldet eine Person zur Abstimmung an.
     * Jede Person darf sich nur einmal anmelden.
     *
     * @param name der Name der Person
     * @return true, wenn die Person neu angemeldet wurde; false, wenn sie schon angemeldet war
     */
    public boolean register(String name) {
        // TODO: Ersetz die Zeile mit return false durch deinen Code. Die Zeile mit dem Methodenkopf bleibt unverändert.
        return false;
    }

    /**
     * Kapitel 18, Aufgabe 2: Zählt eine Stimme für eine Idee.
     * Bekommt die Idee ihre erste Stimme, steht danach 1 bei ihr, sonst eine Stimme mehr als vorher.
     *
     * @param idea die Idee, zum Beispiel "Grillen"
     */
    public void vote(String idea) {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
    }

    /**
     * Kapitel 18, Aufgabe 2: Gibt zurück, wie viele Stimmen eine Idee hat.
     * Hat die Idee noch keine Stimme, ist das Ergebnis 0.
     *
     * @param idea die Idee
     * @return die Zahl der Stimmen für diese Idee
     */
    public int votesFor(String idea) {
        // TODO: Ersetz die Zeile mit return 0 durch deinen Code. Die Zeile mit dem Methodenkopf bleibt unverändert.
        return 0;
    }

    /**
     * Kapitel 18, Aufgabe 3: Gibt alle Ideen mit mindestens so vielen Stimmen zurück,
     * alphabetisch sortiert. Die Stimmen bleiben dabei unverändert.
     *
     * @param votes die kleinste Zahl von Stimmen, die noch zählt
     * @return die Ideen mit mindestens votes Stimmen, sortiert
     */
    public Set<String> ideasWithAtLeast(int votes) {
        // TODO: Ersetz die Zeile mit return null durch deinen Code. Die Zeile mit dem Methodenkopf bleibt unverändert.
        return null;
    }
}
