package de.phl.crashkurs.k26;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

/**
 * Kapitel 26: die Reisekasse. Sie hält die Ausgaben in Euro und eine Grenze, ab der eine Ausgabe als groß gilt.
 * Beides kommt aus dem Konstruktor und ändert sich danach nicht. Alle Methoden lesen die Liste
 * und liefern einen neuen Wert oder eine neue Liste.
 * Aufgabe 2: convertAll. Aufgabe 3: countIf und countLarge. Alles andere ist fertig und bleibt unverändert.
 */
public class Wallet {

    private final List<Double> expenses;
    private final double largeLimit;

    public Wallet(List<Double> expenses, double largeLimit) {
        this.expenses = new ArrayList<>(expenses);
        this.largeLimit = largeLimit;
    }

    /** Die Ausgaben in Euro, in der Reihenfolge aus dem Konstruktor (als Kopie). */
    public List<Double> getExpenses() {
        return new ArrayList<>(expenses);
    }

    /** Ist dieser Betrag eine große Ausgabe, also größer als die Grenze? */
    public boolean isLarge(double amount) {
        return amount > largeLimit;
    }

    /**
     * Kapitel 26, Aufgabe 2: alle Ausgaben mit der Regel c umgerechnet, in einer neuen Liste.
     * Die Ausgaben selbst bleiben, wie sie sind. Benutze forEach mit einem Lambda.
     *
     * @param c die Umrechnungsregel
     * @return eine neue Liste mit den umgerechneten Beträgen, in derselben Reihenfolge
     */
    public List<Double> convertAll(Converter c) {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
        return new ArrayList<>();
    }

    /**
     * Kapitel 26, Aufgabe 3: wie viele Ausgaben die Regel erfüllen.
     *
     * @param rule die Regel: test(betrag) liefert true, wenn die Ausgabe zählt
     * @return die Zahl der Ausgaben, für die rule.test(…) true liefert
     */
    public int countIf(Predicate<Double> rule) {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
        return -1;
    }

    /**
     * Kapitel 26, Aufgabe 3: wie viele große Ausgaben es gibt. Ruft countIf mit der Methodenreferenz this::isLarge auf.
     *
     * @return die Zahl der Ausgaben, die größer als die Grenze sind
     */
    public int countLarge() {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
        return -1;
    }
}
