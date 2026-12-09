package de.phl.crashkurs.k15;

/**
 * Kapitel 15, Aufgabe 3: Abholcodes erzeugen und auf dem Bildschirm verdeckt anzeigen.
 */
public class PickupCode {

    /**
     * Erzeugt einen neuen Abholcode: eine Zufallszahl von 100000 bis 999999 (beide zählen mit), als Text.
     * Jeder Aufruf liefert in der Regel einen anderen Code.
     *
     * @return der Abholcode als Text mit genau sechs Ziffern, zum Beispiel "483920"
     */
    public static String create() {
        // TODO: Ersetz die Zeile darunter. Die Zeile mit "public static String create" bleibt unverändert.
        return "";
    }

    /**
     * Zeigt nur die letzten zwei Zeichen des Codes. Jedes Zeichen davor wird ein Sternchen.
     * Beispiele: masked("483920") liefert "****20", masked("7351") liefert "**51", masked("42") liefert "42".
     *
     * @param code der Code, mindestens zwei Zeichen lang
     * @return der verdeckte Code, genauso lang wie code
     */
    public static String masked(String code) {
        // TODO: Ersetz die Zeile darunter. Die Zeile mit "public static String masked" bleibt unverändert.
        return "";
    }
}
