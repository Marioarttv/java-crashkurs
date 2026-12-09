package de.phl.crashkurs.k17;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Kapitel 17: der Verlauf für „Rückgängig“ am Kopierer.
 * current ist die Einstellung, die gerade gilt. Am Anfang ist das die Grundeinstellung "A4 schwarz-weiß".
 * Auf dem Stapel previous liegen die vorigen Einstellungen, die zuletzt abgelöste ganz oben.
 * Aufgabe 2 sind die Methoden change und undo. Die Attribute und getCurrent sind fertig und bleiben unverändert.
 */
public class UndoHistory {

    private String current = "A4 schwarz-weiß";
    private Deque<String> previous = new ArrayDeque<>();

    /**
     * Gibt die Einstellung zurück, die gerade gilt.
     *
     * @return die aktuelle Einstellung
     */
    public String getCurrent() {
        return current;
    }

    /**
     * Kapitel 17, Aufgabe 2: Stellt eine neue Einstellung ein.
     * Die bisherige Einstellung kommt oben auf den Stapel previous, danach gilt setting.
     *
     * @param setting die neue Einstellung, zum Beispiel "A3 farbig"
     */
    public void change(String setting) {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
    }

    /**
     * Kapitel 17, Aufgabe 2: Nimmt die letzte Änderung zurück.
     * Die oberste Einstellung vom Stapel previous gilt wieder und wird zurückgegeben.
     * Ist der Stapel leer, gilt schon die Grundeinstellung: Dann ändert sich nichts,
     * und die Methode gibt die aktuelle Einstellung zurück.
     *
     * @return die Einstellung, die danach gilt
     */
    public String undo() {
        // TODO: Ersetz die Zeile mit return null durch deinen Code. Die Zeile mit dem Methodenkopf bleibt unverändert.
        return null;
    }
}
