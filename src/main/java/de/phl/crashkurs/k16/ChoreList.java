package de.phl.crashkurs.k16;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Kapitel 16, Aufgaben 1 und 2: der Putzplan einer WG als Liste von Aufgaben.
 * Das Attribut chores und die Methoden add und getChores sind fertig und bleiben unverändert.
 * Die Zeile "import java.util.Iterator;" brauchst du in Aufgabe 2. Bis dahin unterstreicht VS Code sie gelb.
 */
public class ChoreList {

    private List<String> chores = new ArrayList<>();

    /**
     * Hängt eine Aufgabe hinten an den Plan an.
     *
     * @param chore die Aufgabe, zum Beispiel "Bad putzen"
     */
    public void add(String chore) {
        chores.add(chore);
    }

    /**
     * Gibt den Plan zurück.
     *
     * @return die Liste aller Aufgaben, in der Reihenfolge des Plans
     */
    public List<String> getChores() {
        return chores;
    }

    /**
     * Kapitel 16, Aufgabe 1: Stellt eine dringende Aufgabe an den Anfang des Plans.
     * Steht die Aufgabe schon im Plan, passiert nichts. So steht keine Aufgabe doppelt drin.
     *
     * @param chore die dringende Aufgabe
     */
    public void addUrgent(String chore) {
        // TODO: Schreib deinen Code hier. Die Zeile mit "public void addUrgent" bleibt unverändert.
    }

    /**
     * Kapitel 16, Aufgabe 1: Zwei Leute teilen sich den Plan abwechselnd.
     * Gibt eine neue Liste mit den Aufgaben auf den Plätzen first, first + 2, first + 4 und so weiter zurück.
     * forPerson(0) liefert also die Plätze 0, 2, 4 …, forPerson(1) die Plätze 1, 3, 5 …
     * Der Plan selbst bleibt unverändert.
     *
     * @param first der erste Platz, 0 oder 1
     * @return eine neue Liste mit jeder zweiten Aufgabe, ab Platz first
     */
    public List<String> forPerson(int first) {
        // TODO: Ersetz die Zeile darunter. Die Zeile mit "public List<String> forPerson" bleibt unverändert.
        return null;
    }

    /**
     * Kapitel 16, Aufgabe 2: Streicht alle erledigten Aufgaben aus dem Plan.
     * Steht eine erledigte Aufgabe mehrmals im Plan, fallen alle diese Einträge weg.
     * Die Reihenfolge der übrigen Aufgaben bleibt gleich.
     *
     * @param done die erledigten Aufgaben
     */
    public void removeDone(List<String> done) {
        // TODO: Schreib deinen Code hier. Die Zeile mit "public void removeDone" bleibt unverändert.
    }
}
