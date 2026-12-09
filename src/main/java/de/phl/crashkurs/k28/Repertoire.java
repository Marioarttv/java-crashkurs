package de.phl.crashkurs.k28;

import java.util.HashSet;
import java.util.Set;

/**
 * Kapitel 28, Aufgabe 2: das Repertoire eines Theaters, gebaut nach dem Klassendiagramm „Theater und Repertoire“.
 * Es sammelt Stücke (Play), die es auch ohne das Repertoire gibt (Aggregation), jedes Stück höchstens einmal ({unique}).
 * Ergänze das Attribut aus dem Diagramm. Klassenkopf und Methodenköpfe bleiben unverändert.
 */
public class Repertoire {

    // TODO: Kapitel 28, Aufgabe 2: Schreib hier das Attribut aus dem Diagramm hin.

    /**
     * Kapitel 28, Aufgabe 2: Nimmt ein Stück ins Repertoire auf.
     * Steht ein gleiches Stück (gleicher Titel) schon drin, ändert sich nichts.
     *
     * @param play das Stück
     * @return true, wenn das Stück neu dazukam; false, wenn ein gleiches schon drin war (wie add bei einer Menge)
     */
    public boolean add(Play play) {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
        return false;
    }

    /**
     * Kapitel 28, Aufgabe 2: Wie lange dauern alle Stücke des Repertoires zusammen?
     *
     * @return die Summe der Minuten aller Stücke; 0, wenn das Repertoire leer ist
     */
    public int totalMinutes() {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
        return 0;
    }
}
