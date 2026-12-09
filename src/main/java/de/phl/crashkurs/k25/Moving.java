package de.phl.crashkurs.k25;

import java.util.List;
import java.util.NoSuchElementException;

/**
 * Kapitel 25, Aufgabe 2: Auswertungen für die Kisten eines Umzugs. Die Listen gehören dem Aufrufer
 * und kommen als Parameter herein. Die Methodenköpfe bleiben unverändert.
 */
public class Moving {

    /**
     * Kapitel 25, Aufgabe 2: Wie viele Kisten sind voll? Die Liste darf Kisten mit verschiedenen Typen enthalten.
     *
     * @param boxes die Kisten, zum Beispiel alle Kisten in einem Umzugswagen
     * @return die Zahl der Kisten, die nicht leer sind
     */
    public static int countFull(List<Box<?>> boxes) {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
        return 0;
    }

    /**
     * Kapitel 25, Aufgabe 2: Die erste volle Kiste der Liste. Die Kiste bleibt dabei voll (nicht auspacken).
     * Gibt es keine volle Kiste, wirf eine NoSuchElementException mit dem Text "Keine volle Kiste".
     *
     * @param boxes die Kisten, alle mit demselben Typ T
     * @param <T>   der Typ der Dinge in den Kisten
     * @return die erste Kiste, die nicht leer ist
     */
    public static <T> Box<T> firstFull(List<Box<T>> boxes) {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
        return null;
    }
}
