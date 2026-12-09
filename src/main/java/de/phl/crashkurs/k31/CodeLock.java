package de.phl.crashkurs.k31;

/**
 * Kapitel 31, Aufgabe 1: das Zahlenschloss an der Tür des ersten Raums.
 * Im Raum liegen Hinweise als Text. Die Ziffern darin ergeben, der Reihe nach gelesen, den Code.
 * Das Attribut code, der Konstruktor und getCode sind fertig und bleiben unverändert.
 */
public class CodeLock {

    private final String code;

    /**
     * Legt ein Schloss mit seinem Code an.
     *
     * @param code die Ziffern, die das Schloss öffnen, zum Beispiel "7305"
     */
    public CodeLock(String code) {
        this.code = code;
    }

    /** @return der Code des Schlosses */
    public String getCode() {
        return code;
    }

    /**
     * Kapitel 31, Aufgabe 1: Holt alle Ziffern aus einem Hinweistext, in der Reihenfolge, in der sie im Text stehen.
     * Alle anderen Zeichen (Buchstaben, Leerzeichen, Satzzeichen) fallen weg.
     * Beispiel: Aus "Uhr 7, Tür 3, Kiste 0 und Bild 5" wird "7305", aus "Zimmer 12" wird "12".
     *
     * @param clue der Hinweistext, nicht null
     * @return die Ziffern als Text; "" (ein leerer Text), wenn im Hinweis keine Ziffer steht
     */
    public static String digitsOf(String clue) {
        // TODO: Ersetz die Zeile darunter. Die Zeile mit "public static String digitsOf" bleibt unverändert.
        return null;
    }

    /**
     * Kapitel 31, Aufgabe 1: Öffnet der Hinweis das Schloss?
     * Das ist so, wenn die Ziffern aus dem Hinweis genau den Code ergeben, in derselben Reihenfolge.
     * Fehlt der Hinweis (null) oder ist er ein leerer Text, öffnet sich das Schloss nie.
     *
     * @param clue der Hinweistext, auch null oder leer
     * @return true, wenn die Ziffern des Hinweises gleich dem Code sind, sonst false
     */
    public boolean opens(String clue) {
        // TODO: Ersetz die Zeile darunter. Die Zeile mit "public boolean opens" bleibt unverändert.
        return false;
    }
}
