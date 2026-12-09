package de.phl.crashkurs.k28;

import java.util.ArrayList;
import java.util.List;

/**
 * Kapitel 28, Aufgabe 1: eine Reihe im Saal, gebaut nach dem Klassendiagramm „Saal, Reihe, Platz“.
 * Ergänze die Attribute aus dem Diagramm: die Konstante MAX_SEATS, die Nummer der Reihe und die Liste ihrer Plätze.
 * Klassenkopf, Konstruktorkopf und Methodenköpfe bleiben unverändert.
 */
public class Row {

    // TODO: Kapitel 28, Aufgabe 1: Schreib hier die drei Attribute aus dem Diagramm hin.

    /**
     * Kapitel 28, Aufgabe 1: Baut eine Reihe mit ihren Plätzen.
     * Zuerst prüfen: Liegt seatCount nicht zwischen 1 und MAX_SEATS, wirf eine IllegalArgumentException
     * mit dem Text "Eine Reihe hat 1 bis 30 Plätze". Sonst bekommt die Reihe ihre Nummer, und der Konstruktor
     * erzeugt die Plätze selbst: seatCount neue Seat-Objekte mit den Nummern 1, 2, 3 … in dieser Reihenfolge.
     *
     * @param number    die Nummer der Reihe
     * @param seatCount wie viele Plätze die Reihe hat, 1 bis MAX_SEATS
     * @throws IllegalArgumentException wenn seatCount kleiner als 1 oder größer als MAX_SEATS ist
     */
    public Row(int number, int seatCount) {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
    }

    /**
     * @return die Nummer der Reihe
     */
    public int getNumber() {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
        return 0;
    }

    /**
     * Liefert die Plätze der Reihe in ihrer Reihenfolge, als Kopie der Liste (Kapitel 21):
     * Wer die zurückgegebene Liste ändert, ändert die Reihe nicht.
     *
     * @return eine neue Liste mit den Plätzen der Reihe
     */
    public List<Seat> getSeats() {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
        return new ArrayList<>();
    }
}
