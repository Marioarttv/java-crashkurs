package de.phl.crashkurs.k16;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Kapitel 16, Aufgabe 3: Wie viele Minuten dauert jede Aufgabe im Putzplan?
 * Das Attribut minutes und die Methoden add und getMinutes sind fertig und bleiben unverändert.
 * Die Zeile "import java.util.Iterator;" brauchst du für deinen Iterator. Bis dahin unterstreicht VS Code sie gelb.
 */
public class ChoreTimer {

    private List<Integer> minutes = new ArrayList<>();

    /**
     * Hängt die Dauer einer Aufgabe hinten an die Liste an.
     *
     * @param duration die Dauer in Minuten
     */
    public void add(int duration) {
        minutes.add(duration);
    }

    /**
     * Gibt die Liste der Dauern zurück.
     *
     * @return die Dauern in Minuten, in der Reihenfolge des Plans
     */
    public List<Integer> getMinutes() {
        return minutes;
    }

    /**
     * Kapitel 16, Aufgabe 3: Sortiert alle Aufgaben aus, die länger als limit Minuten dauern.
     * Eine Aufgabe mit genau limit Minuten bleibt. Die Reihenfolge der übrigen bleibt gleich.
     *
     * @param limit die höchste Dauer, die bleiben darf
     * @return die Summe der Minuten aller entfernten Aufgaben
     */
    public int removeLongerThan(int limit) {
        // TODO: Ersetz die Zeile darunter. Die Zeile mit "public int removeLongerThan" bleibt unverändert.
        return -1;
    }
}
