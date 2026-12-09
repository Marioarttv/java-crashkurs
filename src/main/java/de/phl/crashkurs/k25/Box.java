package de.phl.crashkurs.k25;

import java.util.NoSuchElementException;

/**
 * Kapitel 25: eine Umzugskiste, in die genau ein Ding passt.
 * T ist der Typparameter: Wer eine Kiste anlegt, sagt, was hineindarf, zum Beispiel Box<String>.
 * Aufgabe 1 sind die drei Methoden. Der Klassenkopf und das Attribut bleiben unverändert.
 *
 * @param <T> der Typ des Dings in der Kiste
 */
public class Box<T> {

    private T item;

    /**
     * Kapitel 25, Aufgabe 1: Ist die Kiste leer?
     *
     * @return true, wenn kein Ding in der Kiste liegt
     */
    public boolean isEmpty() {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
        return false;
    }

    /**
     * Kapitel 25, Aufgabe 1: Legt ein Ding in die Kiste.
     * Ist die Kiste schon voll, wirf eine IllegalStateException mit dem Text "Die Kiste ist schon voll".
     * Dann bleibt das alte Ding in der Kiste. thing ist nie null.
     *
     * @param thing das Ding, das hineinkommt
     */
    public void pack(T thing) {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
    }

    /**
     * Kapitel 25, Aufgabe 1: Nimmt das Ding aus der Kiste. Danach ist die Kiste leer.
     * Ist die Kiste leer, wirf eine NoSuchElementException mit dem Text "Die Kiste ist leer".
     *
     * @return das Ding, das in der Kiste lag
     */
    public T unpack() {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
        return null;
    }
}
