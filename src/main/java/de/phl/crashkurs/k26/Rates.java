package de.phl.crashkurs.k26;

/**
 * Kapitel 26: Umrechnungsregeln für die Reisekasse. Jede Methode gibt eine Regel als Lambda zurück.
 * Aufgabe 1: toFrancs und withFee. Die Konstante bleibt unverändert.
 */
public class Rates {

    /** So viele Schweizer Franken bekommst du für einen Euro. */
    public static final double FRANCS_PER_EURO = 0.94;

    /**
     * Kapitel 26, Aufgabe 1: eine Regel, die Euro in Schweizer Franken umrechnet (Betrag mal FRANCS_PER_EURO).
     *
     * @return die Regel als Lambda
     */
    public static Converter toFrancs() {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
        return null;
    }

    /**
     * Kapitel 26, Aufgabe 1: eine Regel, die eine Gebühr in Prozent auf den Betrag aufschlägt.
     * Bei 2 Prozent werden aus 100 Euro 102 Euro: Betrag mal (1 + percent / 100).
     *
     * @param percent die Gebühr in Prozent, zum Beispiel 2 oder 1.5
     * @return die Regel als Lambda
     */
    public static Converter withFee(double percent) {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
        return null;
    }
}
